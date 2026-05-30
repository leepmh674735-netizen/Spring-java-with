package com.winter.minor.repository;

import java.lang.reflect.Member;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.winter.minor.model.Authority;

public interface AuthorityRepository extends JpaRepository<Authority, Long> {
	List<Authority> findByMember(Member member);
}
