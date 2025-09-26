package com.jpstechno.fifoapp_back.servicesimplementation;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jpstechno.fifoapp_back.dao.OrganizationRepo;
import com.jpstechno.fifoapp_back.modeles.Organizations;
import com.jpstechno.fifoapp_back.services.OrganizationsService;

@Service
public class OrganizationsImpl implements OrganizationsService {

    @Autowired
    private OrganizationRepo organizationRepo;

    @Override
    public Organizations createOrganization(Organizations organization) {
        return organizationRepo.save(organization);
    }

    @Override
    public Organizations updateOrganization(Long id, Organizations organization) {
        Organizations orga = organizationRepo.findById(id).orElse(null);
        if (orga == null) {
            throw new RuntimeException("L'organisation avec l'id " + id + " n'existe pas");
        }
        orga.setDenomination(organization.getDenomination());
        orga.setEmail(organization.getEmail());
        return organizationRepo.save(orga);
    }

    @Override
    public boolean isOrganizationOpen(Long id) {
        return organizationRepo.isOrganizationOpen(id);
    }

    @Override
    public Organizations getOrganizationById(Long id) {
        return organizationRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("L'organisation avec l'id " + id + " n'existe pas"));
    }

    @Override
    public List<Organizations> getOrganizationByDenomination(String denomination) {
        return organizationRepo.findOrganizationsByDenominationContaining(denomination);
    }

    @Override
    public Organizations changeOrganizationStatut(Long id, boolean statut) {

        throw new UnsupportedOperationException("Unimplemented method 'changeOrganizationStatut'");
    }

}
