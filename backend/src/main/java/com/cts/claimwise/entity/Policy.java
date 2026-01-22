package com.cts.claimwise.entity;

import com.cts.claimwise.enums.PolicyType;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "policies")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Policy extends BaseEntity {
    
    @Column(unique = true, nullable = false)
    private String policyNumber;
    
    @Column(nullable = false)
    private String policyName;
    
    @Enumerated(EnumType.STRING)
    private PolicyType policyType;
    
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal coverageAmount;
    
    @Column(precision = 10, scale = 2)
    private BigDecimal premiumAmount;
    
    @Column(length = 2000)
    private String description;
    
    @Column(columnDefinition = "TEXT")
    private String benefits;
    
    @Column(columnDefinition = "TEXT")
    private String exclusions;
    
    private Integer minAge;
    private Integer maxAge;
    private Integer policyTerm;
    
    @Builder.Default
    @Column(columnDefinition = "BOOLEAN DEFAULT TRUE")
    private Boolean isActive = true;
    
    @OneToMany(mappedBy = "policy", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    @Builder.Default
    private List<PolicyRule> policyRules = new ArrayList<>();
}
