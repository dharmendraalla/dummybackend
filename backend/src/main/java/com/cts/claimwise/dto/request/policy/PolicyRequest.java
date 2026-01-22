package com.cts.claimwise.dto.request.policy;

import com.cts.claimwise.enums.PolicyType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
public class PolicyRequest {
    
    @NotBlank(message = "Policy name is required")
    private String policyName;
    
    @NotNull(message = "Policy type is required")
    private PolicyType policyType;
    
    @NotNull(message = "Coverage amount is required")
    private BigDecimal coverageAmount;
    
    private BigDecimal premiumAmount;
    private String description;
    private String benefits;
    private String exclusions;
    private Integer minAge;
    private Integer maxAge;
    private Integer policyTerm;
    
    private List<Long> ruleIds;
}
