package com.winter.minor.repository;

import java.lang.reflect.Member;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

public interface MemberResitory extends JpaRepository<Member, Long> {
	Optional<Member> findByEmail(String email);
}
