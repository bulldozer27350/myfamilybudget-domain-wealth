package com.moe.myfamilybudget.domain.wealth.core.persistence;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository autonome du domaine Patrimoine (DB-1050), sans lien avec {@code BudgetDataEntity}.
 * Additif : pas encore branche sur {@code PatrimoinePersistenceAdapter} (bascule en DB-1051).
 */
@Repository
public interface WealthRealEstateRepository extends JpaRepository<WealthRealEstateEntity, Long> {

    List<WealthRealEstateEntity> findAllByOrderByPositionAsc();

    List<WealthRealEstateEntity> findAllByWorkspaceIdOrderByPositionAsc(UUID workspaceId);

    void deleteAllByWorkspaceId(UUID workspaceId);
}
