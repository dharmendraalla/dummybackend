package com.cts.claimwise.controller.policy;

import com.cts.claimwise.dto.request.policy.PolicyRequest;
import com.cts.claimwise.dto.request.policy.RuleRequest;
import com.cts.claimwise.dto.response.common.ApiResponse;
import com.cts.claimwise.dto.response.policy.PolicyResponse;
import com.cts.claimwise.dto.response.policy.RuleResponse;
import com.cts.claimwise.service.policy.PolicyService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/admin/policies")
@RequiredArgsConstructor
public class AdminPolicyController {
    
    private final PolicyService policyService;
    
    @PostMapping
    public ResponseEntity<ApiResponse<PolicyResponse>> createPolicy(@Valid @RequestBody PolicyRequest request) {
        PolicyResponse policy = policyService.createPolicy(request);
        return ResponseEntity.ok(ApiResponse.success(policy, "Policy created successfully"));
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<PolicyResponse>> updatePolicy(
            @PathVariable Long id,
            @Valid @RequestBody PolicyRequest request) {
        PolicyResponse policy = policyService.updatePolicy(id, request);
        return ResponseEntity.ok(ApiResponse.success(policy, "Policy updated successfully"));
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deletePolicy(@PathVariable Long id) {
        ApiResponse<Void> response = policyService.deletePolicy(id);
        return ResponseEntity.ok(response);
    }
    
    // Rule Management Endpoints
    
    @GetMapping("/rules")
    public ResponseEntity<ApiResponse<List<RuleResponse>>> getAllRules() {
        List<RuleResponse> rules = policyService.getAllRules();
        return ResponseEntity.ok(ApiResponse.success(rules, "Rules retrieved successfully"));
    }
    
    @GetMapping("/rules/{id}")
    public ResponseEntity<ApiResponse<RuleResponse>> getRuleById(@PathVariable Long id) {
        RuleResponse rule = policyService.getRuleById(id);
        return ResponseEntity.ok(ApiResponse.success(rule, "Rule retrieved successfully"));
    }
    
    @PostMapping("/rules")
    public ResponseEntity<ApiResponse<RuleResponse>> createRule(@Valid @RequestBody RuleRequest request) {
        RuleResponse rule = policyService.createRule(request);
        return ResponseEntity.ok(ApiResponse.success(rule, "Rule created successfully"));
    }
    
    @PutMapping("/rules/{id}")
    public ResponseEntity<ApiResponse<RuleResponse>> updateRule(
            @PathVariable Long id,
            @Valid @RequestBody RuleRequest request) {
        RuleResponse rule = policyService.updateRule(id, request);
        return ResponseEntity.ok(ApiResponse.success(rule, "Rule updated successfully"));
    }
    
    @DeleteMapping("/rules/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteRule(@PathVariable Long id) {
        ApiResponse<Void> response = policyService.deleteRule(id);
        return ResponseEntity.ok(response);
    }
}
