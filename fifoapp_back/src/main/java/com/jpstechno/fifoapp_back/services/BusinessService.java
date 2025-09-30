package com.jpstechno.fifoapp_back.services;

public interface BusinessService {

    void startBusiness(long organizationId, long listeAttenteId);

    void stopBusiness(long organizationId);

    void addClientToWaitingList(long listeAttenteId, long clientId);

    void removeClientFromWaitingList(long listeAttenteId, long clientId);

    void CallNextClient();
}
