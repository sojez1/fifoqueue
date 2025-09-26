package com.jpstechno.fifoapp_back.services;

import java.util.List;

import com.jpstechno.fifoapp_back.modeles.Organizations;

public interface OrganizationsService {

    Organizations createOrganization(Organizations organization);

    Organizations updateOrganization(Long id, Organizations organization);

    Organizations changeOrganizationStatut(Long id, boolean statut);

    boolean isOrganizationOpen(Long id);

    Organizations getOrganizationById(Long id);

    List<Organizations> getOrganizationByDenomination(String denomination);
}
