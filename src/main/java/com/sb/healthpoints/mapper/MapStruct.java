package com.sb.healthpoints.mapper;

import com.sb.healthpoints.dto.MemberDTO;
import com.sb.healthpoints.model.Member;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface MapStruct {

    MemberDTO mapToDTO(Member member);
    Member mapToEntity(MemberDTO memberDTO);
}
