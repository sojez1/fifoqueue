package com.jpstechno.fifoapp_back.modeles;

public class DoingBusiness implements Runnable {

    private Organizations organization;
    private WaitingList listeAttente;
    private boolean isOpen;

    public DoingBusiness(Organizations organization, WaitingList listeAttente, boolean isOpen) {
        this.organization = organization;
        this.listeAttente = listeAttente;
        this.isOpen = isOpen;
    }

    @Override
    public void run() {

    }

}
