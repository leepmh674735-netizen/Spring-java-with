package com.winter.minor.securtity;

import java.util.List;

public interface AuthirityRepository extends JpaRepository<Authority, Long>{
  List<Authority> findByMember(Member member);
}
