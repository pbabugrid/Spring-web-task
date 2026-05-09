package com.forge.workforce_service.entity;

import com.forge.workforce_service.enumeration.ContractType;
import com.forge.workforce_service.enumeration.EmployeeLevel;
import com.forge.workforce_service.enumeration.*;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(
        name = "internal_employees",
        indexes = {
                @Index(name = "idx_employee_email", columnList = "email"),
                @Index(name = "idx_employee_employee_id", columnList = "employee_id"),
                @Index(name = "idx_employee_manager_id", columnList = "manager_id")
        }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class InternalEmployee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "user_id", unique = true, nullable = false)
    private Integer userId;

    @Column(name = "employee_id", unique = true, nullable = false, length = 50)
    private String employeeId;

    @Column(nullable = false)
    private String name;

    @Column(unique = true, nullable = false)
    private String email;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EmployeeLevel level;

    @Column(columnDefinition = "TEXT")
    private String skills;

    @Column(name = "skills_vector", columnDefinition = "vector(1536)")
    private float[] skillsVector;

    @Column(name = "current_project")
    private String currentProject;

    @Column(name = "availability_date")
    private LocalDate availabilityDate;

    private String location;

    @Enumerated(EnumType.STRING)
    @Column(name = "contract_type")
    private ContractType contractType;

    @Column(name = "utilisation_pct")
    private Integer utilisationPct;

    @Column(name = "manager_id")
    private UUID managerId;

    @Column(name = "last_embedded_at")
    private LocalDateTime lastEmbeddedAt;

    @Enumerated(EnumType.STRING)
    @Column(name = "hris_sync_status")
    private HrisSyncStatus hrisSyncStatus;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @Column(name = "is_deleted")
    private Boolean isDeleted = false;

    @Column(name = "deleted_at")
    private LocalDateTime deletedAt;

}