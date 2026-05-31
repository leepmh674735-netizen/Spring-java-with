package com.winter.minor.securtity;

import java.util.Optional;

public interface MemberRepository extends JpaRepository<Member, Long>{
  Optional<Member> findByEmail(String email);
}
