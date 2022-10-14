package com.esteban.guayabita.app;

import com.esteban.guayabita.dominio.Guayabita;
import com.esteban.guayabita.dominio.Jugador;

import java.util.ArrayList;

public class GuayabitaApp {

    private static ArrayList<Jugador> jugadores;

    public static void main(String[] args) {
        Guayabita jugar = new Guayabita(jugadores);
        jugar.menu();
    }
}
