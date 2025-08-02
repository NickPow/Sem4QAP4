package com.golfclub.service.impl;

import com.golfclub.entity.Member;
import com.golfclub.repository.MemberRepository;
import com.golfclub.service.MemberService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.time.LocalDate;
import java.util.List;

@Service
@Validated
public class MemberServiceImpl implements MemberService {

    private final MemberRepository memberRepository;

    // Manual constructor injection (fixes your error)
    public MemberServiceImpl(MemberRepository memberRepository) {
        this.memberRepository = memberRepository;
    }

    @Override
    public Member createMember(@Valid Member member) {
        return memberRepository.save(member);
    }

    @Override
    public List<Member> getAllMembers() {
        return memberRepository.findAll();
    }

    @Override
    public Member getMemberById(Long id) {
        return memberRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Member not found with ID: " + id));
    }

    @Override
    public List<Member> searchByName(String name) {
        return memberRepository.findByMemberNameContainingIgnoreCase(name);
    }

    @Override
    public List<Member> searchByPhone(String phone) {
        return memberRepository.findByMemberPhoneNumber(phone);
    }

    @Override
    public List<Member> searchByStartDate(LocalDate date) {
        return memberRepository.findByStartDateOfMembership(date);
    }

    @Override
    public List<Member> searchByDuration(int duration) {
        return memberRepository.findByDurationOfMembership(duration);
    }
}
