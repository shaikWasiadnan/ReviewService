package com.talentsphere.ReviewService.dto;

import lombok.Data;

@Data
public class CompanyDTO {
    public Long companyId;
    public String companyName;
    public String description;
    public String companyAddress;
    public Double rating;
}
