package com.sb.healthpoints.service;

import com.sb.healthpoints.dto.MemberDTO;
import com.sb.healthpoints.dto.kafka.PointsDTO;

import java.util.List;

public interface MemberService {

    //Implicitly public abstract methods
    MemberDTO createMember(MemberDTO member);

    MemberDTO findMemberById(Long memberId);

    void recordPoints(List<PointsDTO> pointsDTO);
}
