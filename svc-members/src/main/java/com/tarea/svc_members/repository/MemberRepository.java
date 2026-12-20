package com.tarea.svc_members.repository;

import com.tarea.svc_members.model.Member;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MemberRepository extends JpaRepository<Member, String> {
}
