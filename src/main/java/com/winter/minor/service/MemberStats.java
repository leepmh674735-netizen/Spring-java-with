package com.winter.minor.service;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class MemberStats {
	private String name;
	private String email;
	private Long count;

}
