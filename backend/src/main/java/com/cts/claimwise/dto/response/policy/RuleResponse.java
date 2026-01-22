package com.cts.claimwise.dto.response.policy;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RuleResponse {
    private Long id;
    private String ruleCode;
    private String ruleName;
    private String description;
    private String ruleType;
    private String ruleCondition;
    private Boolean isActive;
}
