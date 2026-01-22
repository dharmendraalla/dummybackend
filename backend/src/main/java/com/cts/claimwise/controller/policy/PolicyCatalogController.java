package com.cts.claimwise.controller.policy;

import com.cts.claimwise.dto.response.common.ApiResponse;
import com.cts.claimwise.dto.response.policy.PolicyResponse;
import com.cts.claimwise.service.policy.PolicyService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/policies")
@RequiredArgsConstructor
public class PolicyCatalogController {
    
    private final PolicyService policyService;
    
    @GetMapping
    public ResponseEntity<ApiResponse<List<PolicyResponse>>> getAllPolicies() {
        List<PolicyResponse> policies = policyService.getAllPolicies();
        return ResponseEntity.ok(ApiResponse.success(policies, "Policies retrieved successfully"));
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<PolicyResponse>> getPolicyById(@PathVariable Long id) {
        PolicyResponse policy = policyService.getPolicyById(id);
        return ResponseEntity.ok(ApiResponse.success(policy, "Policy retrieved successfully"));
    }
}
