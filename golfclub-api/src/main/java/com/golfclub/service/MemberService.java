package com.golfclub.service;

import com.golfclub.entity.Member;

import java.time.LocalDate;
import java.util.List;

public interface MemberService {
    Member createMember(Member member);
    List<Member> getAllMembers();
    Member getMemberById(Long id);
    List<Member> searchByName(String name);
    List<Member> searchByPhone(String phone);
    List<Member> searchByStartDate(LocalDate date);
    List<Member> searchByDuration(int duration);
}
