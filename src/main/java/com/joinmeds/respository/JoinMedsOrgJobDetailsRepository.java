package com.joinmeds.respository;

import com.joinmeds.model.JoinMedsOrgJobDetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface JoinMedsOrgJobDetailsRepository extends JpaRepository<JoinMedsOrgJobDetails, UUID> {
    List<JoinMedsOrgJobDetails> findByUserId(UUID userId);
    List<JoinMedsOrgJobDetails> findByHiringFor(String hiringFor);
    List<JoinMedsOrgJobDetails> findByHiringForContainingIgnoreCase(String keyword);
    List<JoinMedsOrgJobDetails> findByOrgId(UUID orgId);

    @Query("""
        SELECT j FROM JoinMedsOrgJobDetails j
        ORDER BY j.createdAt DESC NULLS LAST
    """)
    List<JoinMedsOrgJobDetails> findAllLatestFirst();

}
