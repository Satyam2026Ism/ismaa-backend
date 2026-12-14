-- ============================================================
-- Seed data for LOCAL H2 profile
-- (H2-compatible version of V2__seed_data.sql)
-- ============================================================

-- Members ----------------------------------------------------------
INSERT INTO members
    (sl_no, name, lm_no, batch, discipline, degree,
     residential_address, contact_nos, email_ids,
     spouse_name, employment_status, member_category, passed_away, created_at)
VALUES
(1, 'Rajesh Kumar',  'LM-001', 1985, 'Mining Engineering',   'B.Tech',
 'Flat 4B, Sea View Apartments, Worli, Mumbai – 400018',
 '+91-98765-43210', 'rajesh.kumar@example.com',
 'Sunita Kumar', 'Employed – Senior Mining Engineer, Coal India Ltd.',
 'life', FALSE, CURRENT_TIMESTAMP),

(2, 'Priya Sharma',  'LM-002', 1990, 'Petroleum Engineering', 'B.Tech',
 '12, Greenfield Colony, Sector 9, Dwarka, New Delhi – 110075',
 '+91-98765-43211', 'priya.sharma@example.com',
 NULL, 'Employed – Project Manager, ONGC',
 'annual', FALSE, CURRENT_TIMESTAMP),

(3, 'Anil Verma',    'LM-003', 1978, 'Applied Geology',       'B.Tech',
 '7, Prabhat Road, Pune – 411004',
 '+91-98765-43212', 'anil.verma@example.com',
 'Meena Verma', 'Retired – Former Director, GSI',
 'life', TRUE, CURRENT_TIMESTAMP);

-- Committee members ------------------------------------------------
INSERT INTO committee_members (member_id, post, display_order)
VALUES (1, 'President', 1);

-- Carousel images --------------------------------------------------
INSERT INTO carousel_images (image_url, caption, display_order)
VALUES
('https://placehold.co/1280x480?text=ISM+Mumbai+Alumni+Association',
 'Welcome to ISM Mumbai Alumni Association', 1),
('https://placehold.co/1280x480?text=Annual+Alumni+Meet+2024',
 'Annual Alumni Meet 2024', 2);

-- Events + event images --------------------------------------------
INSERT INTO events (title, description, event_date, display_order)
VALUES ('Annual Alumni Meet 2024',
        'The flagship annual gathering of ISM Mumbai alumni — featuring networking sessions, felicitation of distinguished alumni, and cultural programmes.',
        '2024-12-15', 1);

INSERT INTO event_images (event_id, image_url, caption)
VALUES (1,
        'https://placehold.co/800x600?text=Annual+Meet+2024',
        'Annual Meet 2024 – Group Photo');

-- Gallery images ---------------------------------------------------
INSERT INTO gallery_images (image_url, caption, uploaded_at)
VALUES
('https://placehold.co/800x600?text=Gallery+Campus+Life', 'Campus Life at IIT (ISM) Dhanbad', CURRENT_TIMESTAMP),
('https://placehold.co/800x600?text=Gallery+Alumni+Gathering', 'Alumni Gathering – Mumbai Chapter', CURRENT_TIMESTAMP);

-- Archive images ---------------------------------------------------
INSERT INTO archive_images (image_url, caption, "year", uploaded_at)
VALUES
('https://placehold.co/800x600?text=Batch+1980', 'Batch of 1980 – Reunion', 1980, CURRENT_TIMESTAMP),
('https://placehold.co/800x600?text=Batch+1990', 'Batch of 1990 – Silver Jubilee Meet', 1990, CURRENT_TIMESTAMP);

-- Chapters ---------------------------------------------------------
INSERT INTO chapters (name, address, website, email, contact_no, photo_url, display_order)
VALUES
('Delhi Chapter',
 'New Delhi, NCR – 110001',
 'https://placeholder.com/delhi',
 'delhi@ismmumbai.org',
 '+91-98000-00001',
 NULL, 1),

('Mumbai Chapter',
 'Mumbai, Maharashtra – 400001',
 'https://placeholder.com/mumbai',
 'mumbai@ismmumbai.org',
 '+91-98000-00002',
 NULL, 2),

('Kolkata Chapter',
 'Kolkata, West Bengal – 700001',
 'https://placeholder.com/kolkata',
 'kolkata@ismmumbai.org',
 '+91-98000-00003',
 NULL, 3),

('Bengaluru Chapter',
 'Bengaluru, Karnataka – 560001',
 'https://placeholder.com/bengaluru',
 'bengaluru@ismmumbai.org',
 '+91-98000-00004',
 NULL, 4);

-- About sections ---------------------------------------------------
INSERT INTO about_sections (section_key, content)
VALUES
('main',
 'The ISM Mumbai Alumni Association (ISMAA Mumbai) is a registered body of alumni from the Indian School of Mines, Dhanbad — now IIT (ISM) Dhanbad — who are settled in Mumbai and the surrounding region. We serve as a vibrant platform for professional networking, social bonding, and collective contribution to the alma mater.'),

('history',
 'Founded in the early 1970s, ISMAA Mumbai has been a cornerstone of the ISM alumni network on the western coast of India. Over five decades, the chapter has grown from a small gathering of engineers to a thriving community spanning all disciplines and batches.'),

('vision',
 'To foster lasting bonds among ISM alumni, actively support current students through mentorship and scholarships, and contribute meaningfully to the growth of the mining, petroleum, and allied industries in India.');

-- Hotel info -------------------------------------------------------
INSERT INTO hotel_info (name, description, address, contact, email, booking_link, amenities)
VALUES (
    'Hotel ISM Residency',
    'A partner hotel offering exclusive discounted rates for ISM alumni and their families visiting Mumbai for events and reunions.',
    'Plot 12, MIDC Road, Andheri East, Mumbai – 400069',
    '+91-22-1234-5678',
    'reservations@ismresidency.com',
    'https://placeholder.com/book-ism-residency',
    'Complimentary WiFi, Breakfast Included, Airport Shuttle, Conference Room, Swimming Pool'
);
