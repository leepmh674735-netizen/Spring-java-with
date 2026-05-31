package com.winter.minor.repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.winter.minor.model.Member;

import jakarta.transaction.Transactional;

public interface MemberRepository extends JpaRepository<Member, Long> {
 
    List<Member> findAllByName(String name);
    List<Member> findByName(String name);
    List<Member> findByNameIs(String name);
    List<Member> findByNameEquals(String name);
    
    List<Member> getNameByName(String name);
    List<Member> queryByName(String name);
    List<Member> readByName(String name);
    List<Member> searchByName(String name);
    
    List<Member> findByNameAndEmail(String name, String email);
    
    List<Member> findByNameStartingWith(String name);
    List<Member> findByNameEndingWith(String name);
    List<Member> findByNameContaining(String name);
    List<Member> findByNameLike(String name);
    
    List<Member> findByAgeIsNull();
    List<Member> findByAgeIsNotNull();
    
    List<Member> findByAge(Integer age);
    List<Member> findByAgeGreaterThan(Integer age);
    List<Member> findByAgeAfter(Integer age);
    List<Member> findByAgeLessThanEqual(Integer age);
    List<Member> findByAgeBetween(Integer min, Integer max);
    
    List<Member> findByNameAndEmailOrAgeGreaterThan(String name, String email, Integer age);
    List<Member> queryByNameAndEmailOrAgeGreaterThan(String name, String email, Integer age);
    List<Member> searchByNameAndEmailOrAgeGreaterThan(String name, String email, Integer age);
    
    List<Member> findByOrderByNameAsc();
    List<Member> findByOrderByNameDesc();
    
    List<Member> findByNameContainingOrderByNameAsc(String name);
    
    Member findFirstByOrderByAgeAsc();
    Member findByOrderByAgeAsc();
    
    List<Member> findFirst2ByOrderByAgeAsc();
    List<Member> findTop2ByOrderByAgeAsc();
    
    List<Member> findByNameContaining(String name, Sort sort);
    Page<Member> findByNameContaining(String name, Pageable pageable);
    
    @Transactional
    int deleteByEmail(String email);
    
    @Transactional
    int deleteByName(String name);
    
    @Query("SELECT m FROM Member m WHERE m.name = :name")
    List<Member> findMember(@Param("name") String name);
    
    @Query("SELECT m FROM Member m WHERE m.name = :name AND m.email = :email")
    List<Member> findMember(@Param("name") String name, @Param("email") String email);
    
    @Query("""
           SELECT m.name, m.email, COUNT(a.id) as cnt
           FROM Member m LEFT JOIN m.articles a
           GROUP BY m.name, m.email ORDER BY cnt DESC
           """)
    List<Object[]> getMemberStatsObject();
          
    @Query("""
           SELECT new com.winter.minor.model.MemberStats(m.name, m.email, COUNT(a.id))
           FROM Member m LEFT JOIN m.articles a
           GROUP BY m.name, m.email ORDER BY COUNT(a.id) DESC
           """)
    List<MemberStats> getMemberStats();
          
    @Modifying
    @Transactional
    @Query("UPDATE Member m SET m.age = :age")
    int setMemberAge(@Param("age") Integer age);
          
    @Query(value = """
           SELECT m.name, m.email, count(a.id) AS count
           FROM member m LEFT JOIN article a ON m.id = a.member_id
           GROUP BY m.id, m.name, m.email ORDER BY count DESC
           """, nativeQuery = true)
    List<Object[]> getMemberStatsNativeObjects();
          
    @Query(value = """
           SELECT m.email, count(a.id) As count
           FROM member m LEFT JOIN article a ON m.id = a.member_id
           GROUP BY m.id, m.email ORDER BY count DESC
           """, nativeQuery = true)
    List<MemberStatsNative> getMemberStatsNative();
}