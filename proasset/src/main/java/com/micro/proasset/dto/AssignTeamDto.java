package com.micro.proasset.dto;

import java.util.List;

import lombok.Data;

@Data
public class AssignTeamDto {
	
	private Integer projectId;
	List<TeamMemberDto> team;

}
