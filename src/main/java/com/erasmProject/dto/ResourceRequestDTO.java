package com.erasmProject.dto;

import java.util.List;

import com.erasmProject.enums.RequestStatus;

public class ResourceRequestDTO {

    private Integer requestId;
    private ProjectDTO project;
    private List<SkillDTO> requiredSkills;
    private Integer requiredCount;
    private RequestStatus status;

    public ResourceRequestDTO() {
    }

    public Integer getRequestId() {
        return requestId;
    }

    public void setRequestId(Integer requestId) {
        this.requestId = requestId;
    }

    public ProjectDTO getProject() {
        return project;
    }

    public void setProject(ProjectDTO project) {
        this.project = project;
    }

   

    public List<SkillDTO> getRequiredSkills() {
		return requiredSkills;
	}

	public void setRequiredSkills(List<SkillDTO> requiredSkills) {
		this.requiredSkills = requiredSkills;
	}

	public Integer getRequiredCount() {
        return requiredCount;
    }

    public void setRequiredCount(Integer requiredCount) {
        this.requiredCount = requiredCount;
    }

	public RequestStatus getStatus() {
		return status;
	}

	public void setStatus(RequestStatus status) {
		this.status = status;
	}

    
}