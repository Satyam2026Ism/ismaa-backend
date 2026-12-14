-- ============================================================
-- V1 : Initial schema
-- ============================================================

CREATE TABLE members (
    id                   BIGSERIAL PRIMARY KEY,
    sl_no                INT,
    name                 VARCHAR(255),
    lm_no                VARCHAR(100),
    batch                INT,
    discipline           VARCHAR(100),
    degree               VARCHAR(100),
    residential_address  TEXT,
    contact_nos          VARCHAR(255),
    email_ids            VARCHAR(255),
    spouse_name          VARCHAR(255),
    employment_status    VARCHAR(255),
    member_category      VARCHAR(50),        -- 'life' | 'annual' | 'non'
    passed_away          BOOLEAN NOT NULL DEFAULT FALSE,
    photo_url            TEXT,
    created_at           TIMESTAMP NOT NULL DEFAULT NOW()
);

CREATE TABLE committee_members (
    id             BIGSERIAL PRIMARY KEY,
    member_id      BIGINT REFERENCES members(id),
    post           VARCHAR(100),
    display_order  INT
);

CREATE TABLE events (
    id             BIGSERIAL PRIMARY KEY,
    title          VARCHAR(255),
    description    TEXT,
    event_date     DATE,
    display_order  INT
);

CREATE TABLE event_images (
    id         BIGSERIAL PRIMARY KEY,
    event_id   BIGINT REFERENCES events(id) ON DELETE CASCADE,
    image_url  TEXT,
    caption    VARCHAR(255)
);

CREATE TABLE gallery_images (
    id           BIGSERIAL PRIMARY KEY,
    image_url    TEXT,
    caption      VARCHAR(255),
    uploaded_at  TIMESTAMP NOT NULL DEFAULT NOW()
);

CREATE TABLE archive_images (
    id           BIGSERIAL PRIMARY KEY,
    image_url    TEXT,
    caption      VARCHAR(255),
    year         INT,
    uploaded_at  TIMESTAMP NOT NULL DEFAULT NOW()
);

CREATE TABLE carousel_images (
    id             BIGSERIAL PRIMARY KEY,
    image_url      TEXT,
    caption        VARCHAR(255),
    display_order  INT
);

CREATE TABLE chapters (
    id             BIGSERIAL PRIMARY KEY,
    name           VARCHAR(255),
    address        TEXT,
    website        VARCHAR(255),
    email          VARCHAR(255),
    contact_no     VARCHAR(100),
    photo_url      TEXT,
    display_order  INT
);

CREATE TABLE about_sections (
    id           BIGSERIAL PRIMARY KEY,
    section_key  VARCHAR(100) UNIQUE,
    content      TEXT
);

CREATE TABLE hotel_info (
    id            BIGSERIAL PRIMARY KEY,
    name          VARCHAR(255),
    description   TEXT,
    address       TEXT,
    contact       VARCHAR(255),
    email         VARCHAR(255),
    booking_link  VARCHAR(255),
    amenities     TEXT
);

CREATE TABLE guest_house_bookings (
    id                BIGSERIAL PRIMARY KEY,
    reference_code    VARCHAR(50) UNIQUE,
    member_name       VARCHAR(255) NOT NULL,
    lm_no             VARCHAR(100),
    batch             VARCHAR(20),
    discipline        VARCHAR(120),
    email             VARCHAR(255) NOT NULL,
    mobile            VARCHAR(50) NOT NULL,
    persons_count     INT,
    category          VARCHAR(50),
    is_sponsored      BOOLEAN NOT NULL DEFAULT FALSE,
    guest_name        VARCHAR(255),
    guest_mobile      VARCHAR(50),
    total_guests      INT,
    booking_type      VARCHAR(30),
    rooms_count       INT,
    arrival_date      DATE,
    departure_date    DATE,
    total_days        INT,
    estimated_amount  INT,
    status            VARCHAR(40) NOT NULL DEFAULT 'PENDING',
    admin_notes       TEXT,
    created_at        TIMESTAMP NOT NULL DEFAULT NOW()
);
