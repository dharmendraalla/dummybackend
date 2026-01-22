package com.cts.claimwise.dto.response.policy;

import com.cts.claimwise.enums.PolicyType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PolicyResponse {
    private Long id;
    private String policyNumber;
    private String policyName;
    private PolicyType policyType;
    private BigDecimal coverageAmount;
    private BigDecimal premiumAmount;
    private String description;
    private String benefits;
    private String exclusions;
    private Integer minAge;
    private Integer maxAge;
    private Integer policyTerm;
    private Boolean isActive;
    private LocalDateTime createdAt;
    private List<RuleResponse> rules;
}
