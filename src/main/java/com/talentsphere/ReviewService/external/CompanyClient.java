package com.talentsphere.ReviewService.external;

import com.talentsphere.ReviewService.dto.CompanyDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name="COMPANY-SERVICE")
public interface CompanyClient {
    @GetMapping("/companies/{id}")
    CompanyDTO getCompany(@PathVariable Long id);
}
