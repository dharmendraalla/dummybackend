package com.cts.claimwise.service.policy;

import com.cts.claimwise.dto.request.policy.PolicyRequest;
import com.cts.claimwise.dto.request.policy.RuleRequest;
import com.cts.claimwise.dto.response.common.ApiResponse;
import com.cts.claimwise.dto.response.policy.PolicyResponse;
import com.cts.claimwise.dto.response.policy.RuleResponse;
import com.cts.claimwise.entity.Policy;
import com.cts.claimwise.entity.PolicyRule;
import com.cts.claimwise.entity.Rule;
import com.cts.claimwise.repository.PolicyRepository;
import com.cts.claimwise.repository.RuleRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class PolicyServiceImpl implements PolicyService {
    
    private final PolicyRepository policyRepository;
    private final RuleRepository ruleRepository;
    
    @Override
    @Transactional(readOnly = true)
    public List<PolicyResponse> getAllPolicies() {
        return policyRepository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }
    
    @Override
    @Transactional(readOnly = true)
    public PolicyResponse getPolicyById(Long id) {
        Policy policy = policyRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Policy not found with id: " + id));
        return mapToResponse(policy);
    }
    
    @Override
    public PolicyResponse createPolicy(PolicyRequest request) {
        // Generate policy number
        String policyNumber = "POL-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        
        Policy policy = Policy.builder()
                .policyNumber(policyNumber)
                .policyName(request.getPolicyName())
                .policyType(request.getPolicyType())
                .coverageAmount(request.getCoverageAmount())
                .premiumAmount(request.getPremiumAmount())
                .description(request.getDescription())
                .benefits(request.getBenefits())
                .exclusions(request.getExclusions())
                .minAge(request.getMinAge())
                .maxAge(request.getMaxAge())
                .policyTerm(request.getPolicyTerm())
                .isActive(true)
                .build();
        
        // Add rules if provided
        if (request.getRuleIds() != null && !request.getRuleIds().isEmpty()) {
            List<Rule> rules = ruleRepository.findAllById(request.getRuleIds());
            for (Rule rule : rules) {
                PolicyRule policyRule = PolicyRule.builder()
                        .policy(policy)
                        .rule(rule)
                        .isActive(true)
                        .build();
                policy.getPolicyRules().add(policyRule);
            }
        }
        
        Policy savedPolicy = policyRepository.save(policy);
        log.info("Policy created: {} - {}", savedPolicy.getPolicyNumber(), savedPolicy.getPolicyName());
        
        return mapToResponse(savedPolicy);
    }
    
    @Override
    public PolicyResponse updatePolicy(Long id, PolicyRequest request) {
        Policy policy = policyRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Policy not found with id: " + id));
        
        policy.setPolicyName(request.getPolicyName());
        policy.setPolicyType(request.getPolicyType());
        policy.setCoverageAmount(request.getCoverageAmount());
        policy.setPremiumAmount(request.getPremiumAmount());
        policy.setDescription(request.getDescription());
        policy.setBenefits(request.getBenefits());
        policy.setExclusions(request.getExclusions());
        policy.setMinAge(request.getMinAge());
        policy.setMaxAge(request.getMaxAge());
        policy.setPolicyTerm(request.getPolicyTerm());
        
        // Update rules if provided
        if (request.getRuleIds() != null) {
            policy.getPolicyRules().clear();
            List<Rule> rules = ruleRepository.findAllById(request.getRuleIds());
            for (Rule rule : rules) {
                PolicyRule policyRule = PolicyRule.builder()
                        .policy(policy)
                        .rule(rule)
                        .isActive(true)
                        .build();
                policy.getPolicyRules().add(policyRule);
            }
        }
        
        Policy updatedPolicy = policyRepository.save(policy);
        log.info("Policy updated: {} - {}", updatedPolicy.getPolicyNumber(), updatedPolicy.getPolicyName());
        
        return mapToResponse(updatedPolicy);
    }
    
    @Override
    public ApiResponse<Void> deletePolicy(Long id) {
        Policy policy = policyRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Policy not found with id: " + id));
        
        policy.setIsActive(false);
        policyRepository.save(policy);
        
        log.info("Policy deactivated: {} - {}", policy.getPolicyNumber(), policy.getPolicyName());
        return ApiResponse.success(null, "Policy deleted successfully");
    }
    
    // Rule Management Methods
    
    @Override
    @Transactional(readOnly = true)
    public List<RuleResponse> getAllRules() {
        return ruleRepository.findAll().stream()
                .map(this::mapRuleToResponse)
                .collect(Collectors.toList());
    }
    
    @Override
    @Transactional(readOnly = true)
    public RuleResponse getRuleById(Long id) {
        Rule rule = ruleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Rule not found with id: " + id));
        return mapRuleToResponse(rule);
    }
    
    @Override
    public RuleResponse createRule(RuleRequest request) {
        if (ruleRepository.existsByRuleCode(request.getRuleCode())) {
            throw new RuntimeException("Rule code already exists: " + request.getRuleCode());
        }
        
        Rule rule = Rule.builder()
                .ruleCode(request.getRuleCode())
                .ruleName(request.getRuleName())
                .description(request.getDescription())
                .ruleType(request.getRuleType())
                .ruleCondition(request.getRuleCondition())
                .isActive(true)
                .build();
        
        Rule savedRule = ruleRepository.save(rule);
        log.info("Rule created: {} - {}", savedRule.getRuleCode(), savedRule.getRuleName());
        
        return mapRuleToResponse(savedRule);
    }
    
    @Override
    public RuleResponse updateRule(Long id, RuleRequest request) {
        Rule rule = ruleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Rule not found with id: " + id));
        
        rule.setRuleCode(request.getRuleCode());
        rule.setRuleName(request.getRuleName());
        rule.setDescription(request.getDescription());
        rule.setRuleType(request.getRuleType());
        rule.setRuleCondition(request.getRuleCondition());
        
        Rule updatedRule = ruleRepository.save(rule);
        log.info("Rule updated: {} - {}", updatedRule.getRuleCode(), updatedRule.getRuleName());
        
        return mapRuleToResponse(updatedRule);
    }
    
    @Override
    public ApiResponse<Void> deleteRule(Long id) {
        Rule rule = ruleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Rule not found with id: " + id));
        
        rule.setIsActive(false);
        ruleRepository.save(rule);
        
        log.info("Rule deactivated: {} - {}", rule.getRuleCode(), rule.getRuleName());
        return ApiResponse.success(null, "Rule deleted successfully");
    }
    
    // Helper Methods
    
    private PolicyResponse mapToResponse(Policy policy) {
        List<RuleResponse> ruleResponses = policy.getPolicyRules().stream()
                .map(pr -> mapRuleToResponse(pr.getRule()))
                .collect(Collectors.toList());
        
        return PolicyResponse.builder()
                .id(policy.getId())
                .policyNumber(policy.getPolicyNumber())
                .policyName(policy.getPolicyName())
                .policyType(policy.getPolicyType())
                .coverageAmount(policy.getCoverageAmount())
                .premiumAmount(policy.getPremiumAmount())
                .description(policy.getDescription())
                .benefits(policy.getBenefits())
                .exclusions(policy.getExclusions())
                .minAge(policy.getMinAge())
                .maxAge(policy.getMaxAge())
                .policyTerm(policy.getPolicyTerm())
                .isActive(policy.getIsActive())
                .createdAt(policy.getCreatedAt())
                .rules(ruleResponses)
                .build();
    }
    
    private RuleResponse mapRuleToResponse(Rule rule) {
        return RuleResponse.builder()
                .id(rule.getId())
                .ruleCode(rule.getRuleCode())
                .ruleName(rule.getRuleName())
                .description(rule.getDescription())
                .ruleType(rule.getRuleType())
                .ruleCondition(rule.getRuleCondition())
                .isActive(rule.getIsActive())
                .build();
    }
}
