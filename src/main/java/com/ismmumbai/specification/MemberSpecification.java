package com.ismmumbai.specification;

import com.ismmumbai.entity.Member;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.util.StringUtils;

public class MemberSpecification {

    private MemberSpecification() {}

    /**
     * Builds a Specification filtering by active/deceased status and optional search/filters.
     */
    public static Specification<Member> withFilters(
            String search,
            Integer batch,
            String discipline,
            String degree,
            String category,
            String employmentStatus,
            Boolean passedAway
    ) {
        return passedAwayFilter(passedAway)
                .and(likeSearch(search))
                .and(exactBatch(batch))
                .and(likeDiscipline(discipline))
                .and(likeDegree(degree))
                .and(exactCategory(category))
                .and(likeEmploymentStatus(employmentStatus));
    }

    private static Specification<Member> passedAwayFilter(Boolean passedAway) {
        if (Boolean.TRUE.equals(passedAway)) {
            return (root, query, cb) -> cb.isTrue(root.get("passedAway"));
        }
        return (root, query, cb) -> cb.isFalse(root.get("passedAway"));
    }

    private static Specification<Member> likeSearch(String search) {
        if (!StringUtils.hasText(search)) return alwaysTrue();
        String pattern = "%" + search.trim().toLowerCase() + "%";
        return (root, query, cb) -> cb.or(
                cb.like(cb.lower(cb.coalesce(root.get("name"), "")), pattern),
                cb.like(cb.lower(cb.coalesce(root.get("lmNo"), "")), pattern),
                cb.like(cb.lower(cb.coalesce(root.get("emailIds"), "")), pattern),
                cb.like(cb.lower(cb.coalesce(root.get("residentialAddress"), "")), pattern),
                cb.like(cb.lower(cb.coalesce(root.get("employmentStatus"), "")), pattern)
        );
    }

    private static Specification<Member> exactBatch(Integer batch) {
        if (batch == null) return alwaysTrue();
        return (root, query, cb) -> cb.equal(root.get("batch"), batch);
    }

    private static Specification<Member> likeDiscipline(String discipline) {
        if (!StringUtils.hasText(discipline)) return alwaysTrue();
        return (root, query, cb) ->
                cb.like(cb.lower(root.get("discipline")), "%" + discipline.trim().toLowerCase() + "%");
    }

    private static Specification<Member> likeDegree(String degree) {
        if (!StringUtils.hasText(degree)) return alwaysTrue();
        return (root, query, cb) ->
                cb.like(cb.lower(root.get("degree")), "%" + degree.trim().toLowerCase() + "%");
    }

    private static Specification<Member> exactCategory(String category) {
        if (!StringUtils.hasText(category)) return alwaysTrue();
        return (root, query, cb) -> cb.equal(root.get("memberCategory"), category.trim().toLowerCase());
    }

    private static Specification<Member> likeEmploymentStatus(String employmentStatus) {
        if (!StringUtils.hasText(employmentStatus)) return alwaysTrue();
        return (root, query, cb) ->
                cb.like(cb.lower(root.get("employmentStatus")), "%" + employmentStatus.trim().toLowerCase() + "%");
    }

    private static Specification<Member> alwaysTrue() {
        return (root, query, cb) -> cb.conjunction();
    }
}
