package com.cts.claimwise.service.policy;

import com.cts.claimwise.dto.request.policy.PolicyRequest;
import com.cts.claimwise.dto.request.policy.RuleRequest;
import com.cts.claimwise.dto.response.common.ApiResponse;
import com.cts.claimwise.dto.response.policy.PolicyResponse;
import com.cts.claimwise.dto.response.policy.RuleResponse;

import java.util.List;

public interface PolicyService {
    List<PolicyResponse> getAllPolicies();
    PolicyResponse getPolicyById(Long id);
    PolicyResponse createPolicy(PolicyRequest request);
    PolicyResponse updatePolicy(Long id, PolicyRequest request);
    ApiResponse<Void> deletePolicy(Long id);
    
    // Rule management
    List<RuleResponse> getAllRules();
    RuleResponse getRuleById(Long id);
    RuleResponse createRule(RuleRequest request);
    RuleResponse updateRule(Long id, RuleRequest request);
    ApiResponse<Void> deleteRule(Long id);
}
