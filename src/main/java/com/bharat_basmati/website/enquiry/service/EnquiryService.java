package com.bharat_basmati.website.enquiry.service;

import com.bharat_basmati.website.enquiry.dto.CreateEnquiryRequest;
import com.bharat_basmati.website.enquiry.dto.EnquirySubmissionResponse;
import com.bharat_basmati.website.enquiry.model.Enquiry;
import com.bharat_basmati.website.enquiry.model.EnquiryActorType;
import com.bharat_basmati.website.enquiry.model.EnquiryStatus;
import com.bharat_basmati.website.enquiry.model.EnquiryStatusHistory;
import com.bharat_basmati.website.enquiry.repository.EnquiryRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class EnquiryService {

    private final EnquiryRepository enquiryRepository;

    public EnquiryService(EnquiryRepository enquiryRepository) {
        this.enquiryRepository = enquiryRepository;
    }

    @Transactional
    public EnquirySubmissionResponse submit(CreateEnquiryRequest request) {
        CreateEnquiryRequest normalized = request.normalized();

        Enquiry enquiry = new Enquiry();
        enquiry.setName(normalized.name());
        enquiry.setEmail(normalized.email());
        enquiry.setPhone(normalized.phone());
        enquiry.setPreferredContactMethod(normalized.preferredContactMethod());
        enquiry.setEnquiryType(normalized.enquiryType());
        enquiry.setSubject(normalized.subject());
        enquiry.setMessage(normalized.message());
        enquiry.setStatus(EnquiryStatus.NEW);
        enquiry.addStatusHistory(new EnquiryStatusHistory(
                null,
                EnquiryStatus.NEW,
                EnquiryActorType.PUBLIC_CUSTOMER,
                null,
                "Enquiry submitted through the website"
        ));

        Enquiry saved = enquiryRepository.save(enquiry);
        return new EnquirySubmissionResponse(
                saved.getReferenceCode(),
                saved.getStatus(),
                saved.getCreatedAt(),
                "Thank you. Your enquiry has been received."
        );
    }
}