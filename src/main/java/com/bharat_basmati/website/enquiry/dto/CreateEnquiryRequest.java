package com.bharat_basmati.website.enquiry.dto;

import com.bharat_basmati.website.enquiry.model.PreferredContactMethod;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.util.Locale;

public record CreateEnquiryRequest(
        @NotBlank(message = "Name is required")
        @Size(max = 120, message = "Name must be 120 characters or fewer")
        String name,

        @Email(message = "Email must be a valid email address")
        @Size(max = 254, message = "Email must be 254 characters or fewer")
        String email,

        @Size(max = 30, message = "Phone must be 30 characters or fewer")
        String phone,

        PreferredContactMethod preferredContactMethod,

        @Size(max = 60, message = "Enquiry type must be 60 characters or fewer")
        String enquiryType,

        @NotBlank(message = "Subject is required")
        @Size(max = 160, message = "Subject must be 160 characters or fewer")
        String subject,

        @NotBlank(message = "Message is required")
        @Size(max = 5000, message = "Message must be 5000 characters or fewer")
        String message
) {
    @AssertTrue(message = "Provide at least one of email or phone")
    @JsonIgnore
    public boolean isContactDetailsProvided() {
        return hasText(email) || hasText(phone);
    }

    @AssertTrue(message = "Preferred contact method must have a matching email or phone")
    @JsonIgnore
    public boolean isPreferredContactDetailPresent() {
        if (preferredContactMethod == null) {
            return true;
        }
        return switch (preferredContactMethod) {
            case EMAIL -> hasText(email);
            case PHONE, WHATSAPP -> hasText(phone);
        };
    }

    public CreateEnquiryRequest normalized() {
        return new CreateEnquiryRequest(
                name.trim(),
                normalizeEmail(email),
                normalize(phone),
                preferredContactMethod,
                normalize(enquiryType),
                subject.trim(),
                message.trim()
        );
    }

    private static String normalizeEmail(String value) {
        String normalized = normalize(value);
        return normalized == null ? null : normalized.toLowerCase(Locale.ROOT);
    }

    private static String normalize(String value) {
        if (value == null || value.isBlank()) {
            return null;
        }
        return value.trim();
    }

    private static boolean hasText(String value) {
        return value != null && !value.isBlank();
    }
}