package com.sb.healthpoints.service;

import com.sb.healthpoints.dto.MemberDTO;
import com.sb.healthpoints.dto.kafka.PointsDTO;
import com.sb.healthpoints.mapper.MapStruct;
import com.sb.healthpoints.model.Member;
import com.sb.healthpoints.repository.MemberRepository;
import com.sb.healthpoints.service.kafka.KafkaProducerService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MemberServiceImpl implements MemberService {

    private final MemberRepository memberRepository;
    private final KafkaProducerService kafkaService;
    private final MapStruct mapper;

    public MemberServiceImpl(MemberRepository memberRepository, KafkaProducerService kafkaService, MapStruct mapper) {
        this.memberRepository = memberRepository;
        this.kafkaService = kafkaService;
        this.mapper = mapper;
    }

    @Override
    public MemberDTO createMember(MemberDTO memberDTO) {
        Member member = memberRepository.save(mapper.mapToEntity(memberDTO));
        return mapper.mapToDTO(member);
    }

    @Override
    public MemberDTO findMemberById(Long memberId) {
        if(memberRepository.findById(memberId).isPresent()) {
           Member member = memberRepository.findById(memberId).get();
           return mapper.mapToDTO(member);
        }
        else  {
            return null;
        }
    }

    @Override
    public void recordPoints(List<PointsDTO> pointsDTO) {

     for(PointsDTO points : pointsDTO) {
         kafkaService.sendMessage(points);
     }
    }
}
