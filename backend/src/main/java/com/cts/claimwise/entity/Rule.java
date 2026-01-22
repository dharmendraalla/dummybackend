package com.cts.claimwise.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "policy_rules")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Rule extends BaseEntity {
    
    @Column(unique = true, nullable = false)
    private String ruleCode;
    
    @Column(nullable = false)
    private String ruleName;
    
    @Column(columnDefinition = "TEXT")
    private String description;
    
    private String ruleType;
    
    @Column(columnDefinition = "TEXT")
    private String ruleCondition;
    
    @Builder.Default
    @Column(columnDefinition = "BOOLEAN DEFAULT TRUE")
    private Boolean isActive = true;
}
