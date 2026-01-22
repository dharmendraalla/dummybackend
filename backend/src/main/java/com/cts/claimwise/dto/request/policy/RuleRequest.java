package com.cts.claimwise.dto.request.policy;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class RuleRequest {
    
    @NotBlank(message = "Rule code is required")
    private String ruleCode;
    
    @NotBlank(message = "Rule name is required")
    private String ruleName;
    
    private String description;
    private String ruleType;
    private String ruleCondition;
}
