package com.golfclub.repository;

import com.golfclub.entity.Member;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface MemberRepository extends JpaRepository<Member, Long> {
    List<Member> findByMemberNameContainingIgnoreCase(String memberName);
    List<Member> findByMemberPhoneNumber(String memberPhoneNumber);
    List<Member> findByDurationOfMembership(int durationOfMembership);
    List<Member> findByStartDateOfMembership(LocalDate date);
}
