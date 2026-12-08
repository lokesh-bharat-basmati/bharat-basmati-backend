-- Widen reference_code to hold the BBE- prefix plus a full UUID.
ALTER TABLE enquiries
    MODIFY COLUMN reference_code VARCHAR(40) NOT NULL;