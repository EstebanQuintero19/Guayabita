package com.esteban.guayabita.app;

import com.esteban.guayabita.dominio.Guayabita;

import javax.swing.ImageIcon;
import javax.swing.JOptionPane;

public class GuayabitaApp {

    public static void main(String[] args) {
        Guayabita jugar = new Guayabita();
        jugar.menu();
    }
}
