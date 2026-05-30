package com.winter.minor.service;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.winter.minor.dto.MemberDto;
import com.winter.minor.dto.MemberForm;
import com.winter.minor.model.Member;
import com.winter.minor.repository.MemberRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class MemberService {

	private final MemberRepository memberRepository;
	private final PasswordEncoder passwordEncoder;

	@Transactional
	public MemberDto create(MemberForm memberForm) {
		Member member = Member.builder().name(memberForm.getName())
				.password(passwordEncoder.encode(memberForm.getPassword())).email(memberForm.getEmail()).build();
		memberRepository.save(member);
		return mapToMemberDto(member);
	}

	public MemberDto findById(Long id) {
		return memberRepository.findById(id).map(this::mapToMemberDto).orElseThrow();
	}

	public Optional<MemberDto> findByEmail(String email) {
		return memberRepository.findByEmail(email).map(this::mapToMemberDto);
	}

	public boolean isEmailAlreadyExist(String email) {
		return memberRepository.findByEmail(email).isPresent();
	}

	public Page<MemberDto> findAll(Pageable pageable) {
		return memberRepository.findAll(pageable).map(this::mapToMemberDto);
	}

	@Transactional
	public MemberDto patch(MemberForm memberForm) {
		Member member = memberRepository.findById(memberForm.getId()).orElseThrow();

		if (memberForm.getName() != null) {
			member.setName(memberForm.getName());
		}
		if (memberForm.getPassword() != null) {
			member.setPassword(passwordEncoder.encode(memberForm.getPassword()));
		}
		if (memberForm.getEmail() != null) {
			member.setEmail(memberForm.getEmail());
		}

		memberRepository.save(member);
		return mapToMemberDto(member);
	}

	public boolean checkPassword(Long id, String password) {
		Member member = memberRepository.findById(id).orElseThrow();
		return passwordEncoder.matches(password, member.getPassword());
	}

	@Transactional
	public void updatePassword(Long id, String password) {
		Member member = memberRepository.findById(id).orElseThrow();
		member.setPassword(passwordEncoder.encode(password));
		memberRepository.save(member);
	}

	@Transactional
	public void deleteById(Long id) {
		Member member = memberRepository.findById(id).orElseThrow();
		memberRepository.delete(member);
	}

	private MemberDto mapToMemberDto(Member member) {
		return MemberDto.builder().id(member.getId())
				.name(member.getName())
				.email(member.getEmail()).build();
	}
}