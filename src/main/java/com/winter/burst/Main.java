package com.winter.burst;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class Main {
    public static void main(String[] args) throws SQLException, ClassNotFoundException {
        Main main = new Main();
        main.testJdbc();
    }

    void testJdbc() throws SQLException, ClassNotFoundException {
        // PostgreSQL 드라이버 로드 및 연결 (기본 포트 5432 가정)
        Class.forName("org.postgresql.Driver");
        Connection connection = DriverManager.getConnection("jdbc:postgresql://localhost:5432/mydb", "myuser", "mypass");
        
        // 테이블 초기화 및 생성
        dropTable(connection);
        createTable(connection);
        
        // 데이터 등록 (일반 insert)
        insertMember(connection, "윤서준", "SeojoonYun@hanbit.co.kr", 10);
        insertMember(connection, "윤광철", "KwangcheolYoo@hanbut.co.kr", 43);
        insertMember(connection, "공미영", "MinyeongKong@hanbit.co.kr", 23);
        
        // 데이터 등록 (생성된 PK 반환)
        Long id = insertMemberReturningGeneratedKey(connection, "김도윤", "DoyunKim@hanbit.co.kr", 10);
        
        // 단건 조회 후 수정
        Member member = selectMemberById(connection, id);
        if (member != null) {
            member.setAge(11);
            updateMember(connection, member);
        }
        
        // 특정 회원 삭제 (id 기준)
        if (member != null) {
            deleteMember(connection, member.getId());
        }
        
        // 전체 목록 출력
        selectAll(connection);
        
        // 연결 종료
        connection.close();
    }

    private void dropTable(Connection connection) throws SQLException {
        String dropTable = "DROP TABLE IF EXISTS member;";
        try (Statement statement = connection.createStatement()) {
            statement.execute(dropTable);
        }
    }

    private void createTable(Connection connection) throws SQLException {
        // PostgreSQL 환경에 맞게 BIGSERIAL(자동증가) 적용
        String createTable = """
                CREATE TABLE IF NOT EXISTS member (
                    id BIGSERIAL PRIMARY KEY,
                    name VARCHAR(128) NOT NULL,
                    email VARCHAR(256) NOT NULL UNIQUE,
                    age INTEGER
                );
                """;
        try (Statement statement = connection.createStatement()) {
            statement.execute(createTable);
        }
    }

    private int insertMember(Connection connection, String name, String email, Integer age) throws SQLException {
        String sql = "INSERT INTO member(name, email, age) VALUES (?, ?, ?)";
        try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setString(1, name);
            preparedStatement.setString(2, email);
            preparedStatement.setInt(3, age);
            return preparedStatement.executeUpdate();
        }
    }

    private Long insertMemberReturningGeneratedKey(Connection connection, String name, String email, Integer age) throws SQLException {
        String sql = "INSERT INTO member(name, email, age) VALUES (?, ?, ?)";
        try (PreparedStatement preparedStatement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            preparedStatement.setString(1, name);
            preparedStatement.setString(2, email);
            preparedStatement.setInt(3, age);

            int rowsInserted = preparedStatement.executeUpdate();
            if (rowsInserted > 0) {
                try (ResultSet rs = preparedStatement.getGeneratedKeys()) {
                    if (rs.next()) {
                        return rs.getLong(1);
                    } else {
                        throw new SQLException("생성된 키가 없습니다.");
                    }
                }
            } else {
                throw new SQLException("데이터를 삽입할 수 없습니다.");
            }
        }
    }

    private int updateMember(Connection connection, Member member) throws SQLException {
        String sql = "UPDATE member SET name = ?, email = ?, age = ? WHERE id = ?";
        try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setString(1, member.getName());
            preparedStatement.setString(2, member.getEmail());
            preparedStatement.setInt(3, member.getAge());
            preparedStatement.setLong(4, member.getId());
            return preparedStatement.executeUpdate();
        }
    }

    private int deleteMember(Connection connection, Long id) throws SQLException {
        String sql = "DELETE FROM member WHERE id = ?";
        try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setLong(1, id);
            return preparedStatement.executeUpdate();
        }
    }

    private void selectAll(Connection connection) throws SQLException {
        String sql = "SELECT * FROM member";
        try (Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(sql)) {
            while (resultSet.next()) {
                Member member = new Member(
                        resultSet.getLong("id"),
                        resultSet.getString("name"),
                        resultSet.getString("email"),
                        resultSet.getInt("age")
                );
                log.info("회원 조회 전체 출력 -> {}", member);
            }
        }
    }

    private Member selectMemberById(Connection connection, Long id) throws SQLException {
        String sql = "SELECT * FROM member WHERE id = ?";
        try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setLong(1, id);
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                if (resultSet.next()) {
                    return new Member(
                            resultSet.getLong("id"),
                            resultSet.getString("name"),
                            resultSet.getString("email"),
                            resultSet.getInt("age")
                    );
                }
                return null;
            }
        }
    }
}

// 빌드 에러를 방지하기 위해 같은 파일 혹은 패키지 내 필요한 Member 도메인 모델 정의
class Member {
    private Long id;
    private String name;
    private String email;
    private Integer age;

    public Member(Long id, String name, String email, Integer age) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.age = age;
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public Integer getAge() { return age; }

    public void setAge(Integer age) { this.age = age; }

    @Override
    public String toString() {
        return "Member(id=" + id + ", name=" + name + ", email=" + email + ", age=" + age + ")";
    }
}