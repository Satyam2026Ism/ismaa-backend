-- ============================================================
-- V2 : Seed data (PostgreSQL / Flyway production baseline)
-- ============================================================

-- Carousel images --------------------------------------------------
INSERT INTO carousel_images (image_url, caption, display_order)
VALUES
('/uploads/banners/ism_heritage_centenary_hero.jpg',
 'IIT (ISM) Dhanbad Alumni Association — Mumbai Chapter', 1);

-- Events + event images --------------------------------------------
INSERT INTO events (title, description, event_date, display_order)
VALUES ('Annual Alumni Meet & Felicitation',
        'The flagship annual gathering of IIT (ISM) Alumni Association, Mumbai Chapter — featuring networking sessions, felicitation of senior alumni, and cultural programmes.',
        '2025-12-15', 1);

INSERT INTO event_images (event_id, image_url, caption)
VALUES (1,
        '/uploads/banners/event_annual.jpg',
        'Annual Alumni Meet — Mumbai Chapter');

-- Gallery images ---------------------------------------------------
INSERT INTO gallery_images (image_url, caption)
VALUES
('/uploads/banners/gallery_1.jpg', 'Heritage & Campus Spirit of IIT (ISM) Dhanbad'),
('/uploads/banners/gallery_2.jpg', 'ISMAA Mumbai Chapter Fellowship');

-- Archive images ---------------------------------------------------
INSERT INTO archive_images (image_url, caption, year)
VALUES
('/uploads/banners/archive_1980.jpg', 'Batch of 1980 — Reunion', 1980),
('/uploads/banners/archive_1990.jpg', 'Batch of 1990 — Silver Jubilee Meet', 1990);

-- Chapters ---------------------------------------------------------
INSERT INTO chapters (name, address, website, email, contact_no, photo_url, display_order)
VALUES
('Mumbai Chapter',
 'ISM House, Flat-103, Wing-A, Minerals Engineers Co-Op Hsg Soc Ltd, Plot-818-A, Thakur Village, Kandivali East, Mumbai - 400101',
 'https://ismaamumbai.org',
 'mumbai.ismaa@gmail.com',
 '+91 22 2884 6393',
 NULL, 1),
('Delhi NCR Chapter',
 'New Delhi, NCR',
 NULL,
 'delhi@ismalumni.org',
 NULL,
 NULL, 2),
('Kolkata Chapter',
 'Kolkata, West Bengal',
 NULL,
 'kolkata@ismalumni.org',
 NULL,
 NULL, 3),
('Bengaluru Chapter',
 'Bengaluru, Karnataka',
 NULL,
 'bengaluru@ismalumni.org',
 NULL,
 NULL, 4);

-- About sections ---------------------------------------------------
INSERT INTO about_sections (section_key, content)
VALUES
('main',
 'The IIT (ISM) Alumni Association, Mumbai Chapter (ISMAA Mumbai) is a registered body of alumni from the Indian School of Mines, Dhanbad — now IIT (ISM) Dhanbad — settled across Mumbai and western India. We serve as an active platform for professional networking, social fellowship, alumni welfare, and support to our alma mater.'),
('history',
 'Founded in the 1970s, ISMAA Mumbai has been a cornerstone of the ISM alumni community on India''s western coast. Over five decades, the chapter established ISM House at Thakur Village, Kandivali East, including a dedicated alumni Guest House and thriving multi-generational fellowship.'),
('vision',
 'To foster lifelong bonds among IIT (ISM) alumni and their families, provide affordable hospitality at ISM House Mumbai, mentor young graduates, and contribute meaningfully to India''s mining, petroleum, earth sciences, and technology sectors.');

-- Guest House info -------------------------------------------------
INSERT INTO hotel_info (name, description, address, contact, email, booking_link, amenities)
VALUES (
    'ISMAA Mumbai Guest House (ISM House)',
    'ISMAA Mumbai Chapter operates a 4-room (all AC double-bedded) Guest House with an AC drawing room and 2 common washrooms at ISM House, Thakur Village, Kandivali East. Primarily meant for IIT (ISM) Dhanbad alumni, and also available to relatives, friends, and sponsored guests upon alumni request. Check-in: 12:00 Noon | Check-out: 10:00 AM.',
    'Flat No-103, Wing-A, ISM House, Minerals Engineers Co-Op. Hsg. Soc. Ltd., Plot No: 818/A, Thakur Village, Kandivali (East), Mumbai - 400101',
    '+91 22 2884 6393 | Manager (Shyam Dutt R. Savant): +91 99872 72757 / +91 97024 79205',
    'mumbai.ismaa@gmail.com',
    '#guest-house-booking',
    '4 AC Double-Bedded Rooms, AC Drawing Room, 2 Common Washrooms, Microwave & Induction Heater, Electric Kettles & Crockery, Refrigerator & Washing Machine, Online Food Delivery Allowed'
);
