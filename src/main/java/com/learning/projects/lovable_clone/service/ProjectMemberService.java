package com.learning.projects.lovable_clone.service;

import com.learning.projects.lovable_clone.dto.member.InviteMemberRequest;
import com.learning.projects.lovable_clone.dto.member.MemberResponse;
import org.jspecify.annotations.Nullable;

public interface ProjectMemberService {
    MemberResponse getProjectMembers(Long projectId, Long userId);

    MemberResponse inviteMember(Long projectId, InviteMemberRequest request, Long userId);

    MemberResponse updateMemberRole(Long projectId, Long memberId, InviteMemberRequest request, Long userId);

    MemberResponse deleteProjectMember(Long projectId, Long memberId, Long userId);
}
