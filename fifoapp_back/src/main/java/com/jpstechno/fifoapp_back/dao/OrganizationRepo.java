package com.jpstechno.fifoapp_back.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.jpstechno.fifoapp_back.modeles.Organizations;

@Repository
public interface OrganizationRepo extends JpaRepository<Organizations, Long> {

    Optional<Organizations> findOrganizationsByDenomination(String denomination);

    @Query("select orga.isOpen from Organizations orga where orga.id = :id ")
    boolean isOrganizationOpen(@Param("id") Long id);

    @Query("update Organizations orga set orga.isOpen = :statut where orga.id= :id")
    @Modifying
    Organizations ChangeOrganizationStatut(@Param("id") Long id, @Param("statut") boolean statut);

    List<Organizations> findOrganizationsByDenominationContaining(String denomination);

}
