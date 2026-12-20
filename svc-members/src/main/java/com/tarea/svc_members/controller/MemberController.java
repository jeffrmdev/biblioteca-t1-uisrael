package com.tarea.svc_members.controller;

import com.tarea.svc_members.dto.MemberRequest;
import com.tarea.svc_members.model.Member;
import com.tarea.svc_members.service.MemberService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequiredArgsConstructor
public class MemberController {

    private final MemberService memberService;

    @PostMapping("/")
    public Map<String, Object> saveMember(@Valid @RequestBody MemberRequest dto) {
        return memberService.saveMember(dto);
    }

    @GetMapping("/")
    public List<Member> getAllMembers() {
        return memberService.getAllMembers();
    }

    @GetMapping("/{id}")
    public Map<String, Object> getMember(@PathVariable String id) {
        return memberService.getMember(id);
    }

    @GetMapping("/health")
    public Map<String, String> health() {
        return Map.of(
                "status", "running",
                "service", "svc-members");
    }
}
