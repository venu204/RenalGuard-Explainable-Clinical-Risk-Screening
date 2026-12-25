package com.venugopala.renalguard.domain;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "audit_events", indexes = @Index(name = "idx_audit_occurred_at", columnList = "occurredAt"))
public class AuditEvent {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, length = 190)
    private String actorEmail;
    @Column(nullable = false, length = 60)
    private String action;
    @Column(nullable = false, length = 120)
    private String target;
    @Column(length = 500)
    private String details;
    @Column(name = "occurred_at", nullable = false)
    private LocalDateTime occurredAt = LocalDateTime.now();

    protected AuditEvent() { }
    public AuditEvent(String actorEmail, String action, String target, String details) {
        this.actorEmail = actorEmail; this.action = action; this.target = target; this.details = details;
    }
    public Long getId() { return id; }
    public String getActorEmail() { return actorEmail; }
    public String getAction() { return action; }
    public String getTarget() { return target; }
    public String getDetails() { return details; }
    public LocalDateTime getOccurredAt() { return occurredAt; }
}
