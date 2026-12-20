package com.tarea.svc_members.service;

import com.tarea.svc_members.dto.MemberRequest;
import com.tarea.svc_members.model.Member;
import com.tarea.svc_members.repository.MemberRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.TimeUnit;

@Service
public class MemberService {
    @Autowired
    private MemberRepository memberRepository;

    @Autowired
    private StringRedisTemplate redis;

    @Autowired
    private ObjectMapper objectMapper;

    public Map<String, Object> saveMember(MemberRequest dto) {
        Member member = new Member();

        //Asignar variables
        member.setId(dto.getId());
        member.setName(dto.getName());
        member.setEmail(dto.getEmail());
        member.setMemberType(dto.getMemberType());
        member.setDateRegister(dto.getDateRegister());
        member.setActiveLoansCount(dto.getActiveLoansCount());

        Member memberSaved = memberRepository.save(member);

        redis.delete("member:" + memberSaved.getId());
        return Map.of(
                "message", "Member saved successfully.",
                "id", memberSaved.getId());
    }

    public Map<String, Object> getMember(String id) {
        String cacheKey = "member:" + id;
        String cached = redis.opsForValue().get(cacheKey);

        if (cached != null) {
            try {
                Member data = objectMapper.readValue(cached, Member.class);
                return Map.of(
                        "source", "redis",
                        "data", data
                );
            } catch (Exception e) {
                redis.delete(cacheKey);
            }
        }

        Optional<Member> response = memberRepository.findById(id);

        if (response.isEmpty()) {
            return Map.of(
                    "error", "member not found",
                    "id", id
            );
        }

        Member data = response.get();

        try {
            redis.opsForValue().set(cacheKey, objectMapper.writeValueAsString(data), 120, TimeUnit.SECONDS);
        } catch (Exception e) {}

        return Map.of(
                "source", "database",
                "data", data
        );
    }

    public List<Member> getAllMembers() {
        return memberRepository.findAll();
    }
}
