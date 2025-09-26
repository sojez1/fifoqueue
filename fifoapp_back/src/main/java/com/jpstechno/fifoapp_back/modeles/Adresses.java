package com.jpstechno.fifoapp_back.modeles;

import jakarta.persistence.Inheritance;

@Inheritance(strategy = TABLE_PER_CLASS)

public abstract class Adresses {

    protected long id;

}
