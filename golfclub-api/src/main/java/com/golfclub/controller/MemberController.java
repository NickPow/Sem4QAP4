package com.golfclub.controller;

import com.golfclub.entity.Member;
import com.golfclub.service.MemberService;
import jakarta.validation.Valid;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/members")
public class MemberController {

    private final MemberService memberService;

    public MemberController(MemberService memberService) {
        this.memberService = memberService;
    }

    @PostMapping
    public ResponseEntity<Member> createMember(@Valid @RequestBody Member member) {
        return ResponseEntity.ok(memberService.createMember(member));
    }

    @GetMapping
    public ResponseEntity<List<Member>> getAllMembers() {
        return ResponseEntity.ok(memberService.getAllMembers());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Member> getMemberById(@PathVariable Long id) {
        return ResponseEntity.ok(memberService.getMemberById(id));
    }

    @GetMapping("/search/name")
    public ResponseEntity<List<Member>> searchByName(@RequestParam String name) {
        return ResponseEntity.ok(memberService.searchByName(name));
    }

    @GetMapping("/search/phone")
    public ResponseEntity<List<Member>> searchByPhone(@RequestParam String phone) {
        return ResponseEntity.ok(memberService.searchByPhone(phone));
    }

    @GetMapping("/search/start-date")
    public ResponseEntity<List<Member>> searchByStartDate(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return ResponseEntity.ok(memberService.searchByStartDate(date));
    }

    @GetMapping("/search/duration")
    public ResponseEntity<List<Member>> searchByDuration(@RequestParam int duration) {
        return ResponseEntity.ok(memberService.searchByDuration(duration));
    }
}
