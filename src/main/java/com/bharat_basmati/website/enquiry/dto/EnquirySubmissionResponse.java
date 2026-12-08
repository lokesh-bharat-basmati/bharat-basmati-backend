package com.bharat_basmati.website.enquiry.dto;

import com.bharat_basmati.website.enquiry.model.EnquiryStatus;

import java.time.Instant;

public record EnquirySubmissionResponse(
        String referenceCode,
        EnquiryStatus status,
        Instant submittedAt,
        String message
) {
}