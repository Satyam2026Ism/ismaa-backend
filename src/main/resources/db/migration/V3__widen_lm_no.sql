-- Widen lm_no from VARCHAR(100) to VARCHAR(255) to match JPA defaults
-- and accommodate detailed Life Membership annotations (up to 118+ chars in CSV).
ALTER TABLE members
    ALTER COLUMN lm_no TYPE VARCHAR(255);

ALTER TABLE guest_house_bookings
    ALTER COLUMN lm_no TYPE VARCHAR(255);
