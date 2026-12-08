package com.bharat_basmati.website.enquiry.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;

import java.time.Instant;

@Entity
@Table(
        name = "enquiry_status_history",
        indexes = @Index(name = "idx_enquiry_status_history_enquiry_changed_at", columnList = "enquiry_id, changed_at")
)
public class EnquiryStatusHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "enquiry_id", nullable = false)
    private Enquiry enquiry;

    @Enumerated(EnumType.STRING)
    @Column(name = "previous_status", length = 32)
    private EnquiryStatus previousStatus;

    @Enumerated(EnumType.STRING)
    @Column(name = "new_status", nullable = false, length = 32)
    private EnquiryStatus newStatus;

    @Enumerated(EnumType.STRING)
    @Column(name = "actor_type", nullable = false, length = 24)
    private EnquiryActorType actorType;

    @Column(name = "changed_by_user_id")
    private Long changedByUserId;

    @Column(name = "change_note", length = 500)
    private String changeNote;

    @Column(name = "changed_at", nullable = false, updatable = false, columnDefinition = "DATETIME(3)")
    private Instant changedAt;

    protected EnquiryStatusHistory() {
    }

    public EnquiryStatusHistory(
            EnquiryStatus previousStatus,
            EnquiryStatus newStatus,
            EnquiryActorType actorType,
            Long changedByUserId,
            String changeNote
    ) {
        this.previousStatus = previousStatus;
        this.newStatus = newStatus;
        this.actorType = actorType;
        this.changedByUserId = changedByUserId;
        this.changeNote = changeNote;
    }

    void setEnquiry(Enquiry enquiry) {
        this.enquiry = enquiry;
    }

    @PrePersist
    protected void onCreate() {
        if (changedAt == null) {
            changedAt = Instant.now();
        }
    }
}