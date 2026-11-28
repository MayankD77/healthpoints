package com.sb.healthpoints.controller;

import com.sb.healthpoints.dto.MemberDTO;
import com.sb.healthpoints.dto.kafka.PointsDTO;
import com.sb.healthpoints.service.MemberService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/member")
public class MemberController {

    private final MemberService memberService;

    public MemberController(MemberService memberService) {
        this.memberService = memberService;
    }

    @PostMapping("/create")
    MemberDTO createMember(@RequestBody MemberDTO memberDTO) {
      return memberService.createMember(memberDTO);
    }

    @GetMapping("/{memberId}")
    MemberDTO findMemberById(@PathVariable Long memberId) {
      return memberService.findMemberById(memberId);
    }

    @PostMapping("/recordPoints")
    ResponseEntity<String> recordPoints(@RequestBody List<PointsDTO> pointsDTO) {

      memberService.recordPoints(pointsDTO);
      return ResponseEntity.ok("Recorded points");
    }
}
