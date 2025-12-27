package com.examly.springapp.controller;

import com.examly.springapp.model.Member;
import com.examly.springapp.repository.MemberRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/members")
public class MemberController {

    @Autowired
    private MemberRepo memberRepo;

    @PostMapping
    public ResponseEntity<Member> addMember(@RequestBody Member member) {
        Member saved = memberRepo.save(member);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Member>> getAllMembers() {
        List<Member> members = memberRepo.findAll();
        return ResponseEntity.ok(members);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Member> getMemberById(@PathVariable Long id) {
        return memberRepo.findById(id)
                .map(member -> ResponseEntity.ok(member))
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Member> updateMember(@PathVariable Long id, @RequestBody Member member) {
        return memberRepo.findById(id)
                .map(existing -> {
                    existing.setName(member.getName());
                    existing.setPhone(member.getPhone());
                    existing.setEmail(member.getEmail());
                    Member updated = memberRepo.save(existing);
                    return ResponseEntity.ok(updated);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/phone/{phone}")
    public ResponseEntity<?> getMembersByPhone(@PathVariable String phone) {
        List<Member> members = memberRepo.findByPhone(phone);
        if (members.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT).body("No member found with phone: " + phone);
        }
        return ResponseEntity.ok(members);
    }

    @GetMapping("/email/{email}")
    public ResponseEntity<List<Member>> getMemberByEmail(@PathVariable String email) {
        List<Member> members = memberRepo.findByEmail(email);
        return ResponseEntity.ok(members);
    }
}