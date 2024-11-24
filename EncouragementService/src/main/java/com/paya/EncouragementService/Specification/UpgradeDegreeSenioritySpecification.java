package com.paya.EncouragementService.Specification;



import com.paya.EncouragementService.entity.UpgradeDegreeSeniority;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import org.springframework.data.jpa.domain.Specification;


public class UpgradeDegreeSenioritySpecification {

    public static Specification<UpgradeDegreeSeniority> hasId(String id) {
        return (Root<UpgradeDegreeSeniority> root, CriteriaQuery<?> query, CriteriaBuilder builder) ->
                id == null ? builder.conjunction() : builder.equal(root.get("id"), id);
    }

    public static Specification<UpgradeDegreeSeniority> hasFromDegree(Integer fromDegree) {
        return (Root<UpgradeDegreeSeniority> root, CriteriaQuery<?> query, CriteriaBuilder builder) ->
                fromDegree == null ? builder.conjunction() : builder.equal(root.get("fromDegree"), fromDegree);
    }

    public static Specification<UpgradeDegreeSeniority> hasToDegree(Integer toDegree) {
        return (Root<UpgradeDegreeSeniority> root, CriteriaQuery<?> query, CriteriaBuilder builder) ->
                toDegree == null ? builder.conjunction() : builder.equal(root.get("toDegree"), toDegree);
    }

    public static Specification<UpgradeDegreeSeniority> isActive(Boolean isActive) {
        return (Root<UpgradeDegreeSeniority> root, CriteriaQuery<?> query, CriteriaBuilder builder) ->
                isActive == null ? builder.conjunction() : builder.equal(root.get("isActive"), isActive);
    }

    public static Specification<UpgradeDegreeSeniority> hasMaxAmount(Integer maxAmount) {
        return (Root<UpgradeDegreeSeniority> root, CriteriaQuery<?> query, CriteriaBuilder builder) ->
                maxAmount == null ? builder.conjunction() : builder.equal(root.get("maxAmount"), maxAmount);
    }
}
