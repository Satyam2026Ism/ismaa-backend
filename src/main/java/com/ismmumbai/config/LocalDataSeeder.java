package com.ismmumbai.config;

import com.ismmumbai.entity.*;
import com.ismmumbai.repository.*;
import com.ismmumbai.service.MemberService;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Seeds full UTF-8 ISMAA Mumbai data (362 Life Members, 12 Management Committee members,
 * Guest House details, chapters, and banners) idempotently when tables are empty.
 */
@Component
@Profile("!test")
@RequiredArgsConstructor
public class LocalDataSeeder implements ApplicationRunner {

    private static final Pattern LM_NUM_PATTERN = Pattern.compile("LM\\s*/+\\s*(\\d+)", Pattern.CASE_INSENSITIVE);

    private final MemberService memberService;
    private final MemberRepository memberRepository;
    private final CommitteeMemberRepository committeeMemberRepository;
    private final CarouselImageRepository carouselImageRepository;
    private final EventRepository eventRepository;
    private final EventImageRepository eventImageRepository;
    private final GalleryImageRepository galleryImageRepository;
    private final ArchiveImageRepository archiveImageRepository;
    private final ChapterRepository chapterRepository;
    private final AboutSectionRepository aboutSectionRepository;
    private final HotelInfoRepository hotelInfoRepository;

    @Override
    @Transactional
    public void run(ApplicationArguments args) throws IOException {
        // 1. Import 362 cleaned Life Members
        if (memberRepository.count() == 0) {
            ClassPathResource membersCsv = new ClassPathResource("seed/members_seed.csv");
            try (InputStream in = membersCsv.getInputStream()) {
                memberService.importFromStream(in);
            }
        }

        // 2. Link 12 Management Committee members from committee_seed.csv
        if (committeeMemberRepository.count() == 0 && memberRepository.count() > 0) {
            Map<String, Member> memberByLmNum = new HashMap<>();
            for (Member m : memberRepository.findAll()) {
                String lmNum = extractLmNum(m.getLmNo());
                if (lmNum != null && !memberByLmNum.containsKey(lmNum)) {
                    memberByLmNum.put(lmNum, m);
                }
            }

            ClassPathResource committeeCsv = new ClassPathResource("seed/committee_seed.csv");
            List<CommitteeMember> mcList = new ArrayList<>();
            try (BufferedReader reader = new BufferedReader(new InputStreamReader(committeeCsv.getInputStream(), StandardCharsets.UTF_8))) {
                reader.readLine(); // skip header
                String line;
                while ((line = reader.readLine()) != null) {
                    String[] parts = line.split(",", -1);
                    if (parts.length < 3) continue;
                    String lmNum = parts[0].trim();
                    String post = parts[1].trim();
                    int order = Integer.parseInt(parts[2].trim());
                    Member m = memberByLmNum.get(lmNum);
                    if (m != null) {
                        CommitteeMember cm = new CommitteeMember();
                        cm.setMember(m);
                        cm.setPost(post);
                        cm.setDisplayOrder(order);
                        mcList.add(cm);
                    }
                }
            }
            committeeMemberRepository.saveAll(mcList);
        }

        // 3. Hero Carousel
        if (carouselImageRepository.count() == 0) {
            CarouselImage slide1 = new CarouselImage();
            slide1.setImageUrl("/uploads/banners/ism_heritage_centenary_hero.jpg");
            slide1.setCaption("IIT (ISM) Dhanbad Alumni Association \u2014 Mumbai Chapter");
            slide1.setDisplayOrder(1);
            carouselImageRepository.save(slide1);
        }

        // 4. Events
        if (eventRepository.count() == 0) {
            Event ev = new Event();
            ev.setTitle("Annual Alumni Meet & Felicitation");
            ev.setDescription("The flagship annual gathering of IIT (ISM) Alumni Association, Mumbai Chapter \u2014 featuring networking sessions, felicitation of senior alumni, and cultural programmes.");
            ev.setEventDate(LocalDate.of(2025, 12, 15));
            ev.setDisplayOrder(1);
            Event savedEvent = eventRepository.save(ev);

            EventImage evImg = new EventImage();
            evImg.setEvent(savedEvent);
            evImg.setImageUrl("/uploads/banners/event_annual.jpg");
            evImg.setCaption("Annual Alumni Meet \u2014 Mumbai Chapter");
            eventImageRepository.save(evImg);
        }

        // 5. Gallery
        if (galleryImageRepository.count() == 0) {
            GalleryImage g1 = new GalleryImage();
            g1.setImageUrl("/uploads/banners/gallery_1.jpg");
            g1.setCaption("Heritage & Campus Spirit of IIT (ISM) Dhanbad");
            g1.setUploadedAt(LocalDateTime.now());

            GalleryImage g2 = new GalleryImage();
            g2.setImageUrl("/uploads/banners/gallery_2.jpg");
            g2.setCaption("ISMAA Mumbai Chapter Fellowship");
            g2.setUploadedAt(LocalDateTime.now());

            galleryImageRepository.saveAll(List.of(g1, g2));
        }

        // 6. Archives
        if (archiveImageRepository.count() == 0) {
            ArchiveImage a1 = new ArchiveImage();
            a1.setImageUrl("/uploads/banners/archive_1980.jpg");
            a1.setCaption("Batch of 1980 \u2014 Reunion");
            a1.setYear(1980);
            a1.setUploadedAt(LocalDateTime.now());

            ArchiveImage a2 = new ArchiveImage();
            a2.setImageUrl("/uploads/banners/archive_1990.jpg");
            a2.setCaption("Batch of 1990 \u2014 Silver Jubilee Meet");
            a2.setYear(1990);
            a2.setUploadedAt(LocalDateTime.now());

            archiveImageRepository.saveAll(List.of(a1, a2));
        }

        // 7. Chapters
        if (chapterRepository.count() == 0) {
            chapterRepository.saveAll(List.of(
                    chapter("Mumbai Chapter", "ISM House, Flat-103, Wing-A, Minerals Engineers Co-Op Hsg Soc Ltd, Plot-818-A, Thakur Village, Kandivali East, Mumbai - 400101", "https://ismaamumbai.org", "mumbai.ismaa@gmail.com", "+91 22 2884 6393", 1),
                    chapter("Delhi NCR Chapter", "New Delhi, NCR", "", "delhi@ismalumni.org", "", 2),
                    chapter("Kolkata Chapter", "Kolkata, West Bengal", "", "kolkata@ismalumni.org", "", 3),
                    chapter("Bengaluru Chapter", "Bengaluru, Karnataka", "", "bengaluru@ismalumni.org", "", 4)
            ));
        }

        // 8. About sections
        if (aboutSectionRepository.count() == 0) {
            AboutSection s1 = new AboutSection();
            s1.setSectionKey("main");
            s1.setContent("The IIT (ISM) Alumni Association, Mumbai Chapter (ISMAA Mumbai) is a registered body of alumni from the Indian School of Mines, Dhanbad \u2014 now IIT (ISM) Dhanbad \u2014 settled across Mumbai and western India. We serve as an active platform for professional networking, social fellowship, alumni welfare, and support to our alma mater.");

            AboutSection s2 = new AboutSection();
            s2.setSectionKey("history");
            s2.setContent("Founded in the 1970s, ISMAA Mumbai has been a cornerstone of the ISM alumni community on India's western coast. Over five decades, the chapter established ISM House at Thakur Village, Kandivali East, including a dedicated alumni Guest House and thriving multi-generational fellowship.");

            AboutSection s3 = new AboutSection();
            s3.setSectionKey("vision");
            s3.setContent("To foster lifelong bonds among IIT (ISM) alumni and their families, provide affordable hospitality at ISM House Mumbai, mentor young graduates, and contribute meaningfully to India's mining, petroleum, earth sciences, and technology sectors.");

            aboutSectionRepository.saveAll(List.of(s1, s2, s3));
        }

        // 9. ISMAA Guest House
        if (hotelInfoRepository.count() == 0) {
            HotelInfo gh = new HotelInfo();
            gh.setName("ISMAA Mumbai Guest House (ISM House)");
            gh.setDescription("ISMAA Mumbai Chapter operates a 4-room (all AC double-bedded) Guest House with an AC drawing room and 2 common washrooms at ISM House, Thakur Village, Kandivali East. Primarily meant for IIT (ISM) Dhanbad alumni, and also available to relatives, friends, and sponsored guests upon alumni request. Check-in: 12:00 Noon | Check-out: 10:00 AM.");
            gh.setAddress("Flat No-103, Wing-A, ISM House, Minerals Engineers Co-Op. Hsg. Soc. Ltd., Plot No: 818/A, Thakur Village, Kandivali (East), Mumbai - 400101");
            gh.setContact("+91 22 2884 6393 | Manager (Shyam Dutt R. Savant): +91 99872 72757 / +91 97024 79205");
            gh.setEmail("mumbai.ismaa@gmail.com");
            gh.setBookingLink("#guest-house-booking");
            gh.setAmenities("4 AC Double-Bedded Rooms, AC Drawing Room, 2 Common Washrooms, Microwave & Induction Heater, Electric Kettles & Crockery, Refrigerator & Washing Machine, Online Food Delivery Allowed");
            hotelInfoRepository.save(gh);
        }
    }

    private static String extractLmNum(String lmNo) {
        if (lmNo == null) return null;
        Matcher m = LM_NUM_PATTERN.matcher(lmNo);
        if (!m.find()) return null;
        String num = m.group(1).replaceFirst("^0+(?!$)", "");
        return num.isEmpty() ? "0" : num;
    }

    private static Chapter chapter(String name, String address, String website, String email, String contactNo, int order) {
        Chapter c = new Chapter();
        c.setName(name);
        c.setAddress(address);
        c.setWebsite(website.isEmpty() ? null : website);
        c.setEmail(email);
        c.setContactNo(contactNo.isEmpty() ? null : contactNo);
        c.setDisplayOrder(order);
        return c;
    }
}
