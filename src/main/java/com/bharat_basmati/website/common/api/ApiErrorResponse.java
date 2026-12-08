package com.bharat_basmati.website.common.api;

import java.time.Instant;
import java.util.Map;

public record ApiErrorResponse(
        Instant timestamp,
        String message,
        Map<String, String> fieldErrors
) {
}