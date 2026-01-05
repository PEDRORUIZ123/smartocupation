package com.mycompany.smartocupation;

import igu.Pantalla;
import igu.calendario;

public class SmartOcupation {

    public static void main(String[] args) {
        Pantalla panta = new Pantalla();
        panta.setVisible(true);
        panta.setLocationRelativeTo(null);
        calendario calendario = new calendario();
        calendario.setVisible(true);

    }
}
