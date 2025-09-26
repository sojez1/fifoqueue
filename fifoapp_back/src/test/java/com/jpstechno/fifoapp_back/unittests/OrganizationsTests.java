package com.jpstechno.fifoapp_back.unittests;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.annotation.Rollback;
import org.springframework.test.context.ActiveProfiles;

import com.jpstechno.fifoapp_back.dao.OrganizationRepo;
import com.jpstechno.fifoapp_back.modeles.Organizations;

@DataJpaTest
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
@DisplayName("Tests unitaires pour les organisations")
@ActiveProfiles("test")
public class OrganizationsTests {

    @Autowired
    private OrganizationRepo organisationRepo;

    @Test
    @DisplayName("Test de creation d'une organisation")
    @Order(1)
    @Rollback(false)
    public void testCreateOrganization() {
        Organizations organisation = new Organizations();
        organisation.setDenomination("les delices du sud ");
        organisation.setEmail("supergout@email.me");
        organisation.setOpen(false);
        organisation.setTelephone("+1 514 500 700");
        Organizations result = organisationRepo.save(organisation);
        Assertions.assertNotNull(result);
        Assertions.assertEquals(1, result.getId());

    }

    @Test
    @DisplayName("Test de mise a jour d'une organisation")
    @Order(2)
    @Rollback(false)
    public void testUpdateOrganization() {
        Organizations orga = organisationRepo.findById(1L).orElse(null);
        orga.setDenomination("les delices du nord");
        orga.setEmail("newEmail@email.me");
        orga.setDenomination("La nouvelle restauration");
        Organizations result = organisationRepo.save(orga);
        Assertions.assertNotNull(result);
        Assertions.assertEquals("newEmail@email.me", result.getEmail());
        Assertions.assertEquals("La nouvelle restauration", result.getDenomination());
    }

    @Test
    @DisplayName("Test de suppression d'une organisation")
    @Order(3)
    @Rollback(false)
    public void deleteOrganizationTest() {
        Organizations orgaToDelete = organisationRepo.findById(1L).orElse(null);
        Assertions.assertNotNull(orgaToDelete);
        organisationRepo.delete(orgaToDelete);
        Organizations orgaDeleted = organisationRepo.findById(1L).orElse(null);
        Assertions.assertNull(orgaDeleted);

    }

}
