package com.bharat_basmati.website.enquiry.repository;

import com.bharat_basmati.website.enquiry.model.Enquiry;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EnquiryRepository extends JpaRepository<Enquiry, Long> {
}