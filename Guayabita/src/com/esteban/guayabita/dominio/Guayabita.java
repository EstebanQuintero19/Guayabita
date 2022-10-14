package com.esteban.guayabita.dominio;

import java.util.ArrayList;

import javax.swing.ImageIcon;
import javax.swing.JOptionPane;

public class Guayabita {

    private int pote;
    private int dado;
    private int turno;
    private ArrayList<Jugador> jugadores;


    // clase jugador
    Jugador jugador1 = new Jugador();
    Jugador jugador2 = new Jugador();


    //Constructor
    public Guayabita(ArrayList<Jugador> jugadores) {

        this.pote = 0;
        this.dado = 0;
        this.turno = 0;
    }


    public void menu() { // menu inicial

        jugadores = new ArrayList<Jugador>();
        int opcion = 0;

        do {
            opcion = JOptionPane.showOptionDialog(null,
                    "Bienvenido al juego de la Guayabita" + "\n" + "¿Que deseas hacer?", "Guayabita",
                    JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE,
                    new ImageIcon(getClass().getResource("guayaba.png")), new String[]{"Jugar", "Ver Instruciones"},
                    null);

            if (opcion == 0) {

                jugador1.crearJugador();
                jugador1.crearPote();
                jugadores.add(jugador1);
                jugador2.crearJugador();
                jugador2.crearPote();
                jugadores.add(jugador2);
            } else if (opcion == 1) {

                JOptionPane.showMessageDialog(null,
                        """
                                ---------  Instruciones  ---------
                                 El juego de la guayabita
                                Sí el jugador saca 1 o 6 entonces pierde la posibilidad de apostar y por ende
                                \r
                                cede el turno al otro jugador.
                                \r
                                Sí por el contrario saca un número del 2 al 5 tiene la posibilidad de apostar por
                                el pote que hay en juego. Si elige que no quiere apostar cede su turno, pero sí
                                quiere hacerlo el juego le debe permitir ingresar el monto por el que desea
                                \r
                                apostar y luego tirar nuevamente el dado.\r
                                El jugador puede apostar por la totalidad del pote o por una parte (por ejemplo,
                                \r
                                si el pote es de $1200 el jugador puede apostar $1200 o un valor inferior). Se\r
                                debe controlar que el jugador si cuente con el valor de la apuesta que desea
                                \r
                                realizar.\r
                                Sí el jugador saca un número mayor al que sacó en la tirada anterior entonces
                                \r
                                se lleva el dinero del pote (la parte que apostó). Si por el contrario el jugador
                                \r
                                saca un número igual o inferior entonces tendrá que entregar lo que apostó al
                                \r
                                pote y así este irá aumentando.\r
                                Sí después de una jugada el pote queda en $0, el juego vuelve a comenzar con
                                \r
                                $200 (Ambos jugadores aportan de a $100).\r
                                Después de esto al otro jugador se le pregunta si desea lanzar el dado y
                                \r
                                comienza su flujo nuevamente.\r
                                El juego termina cuando uno de los dos jugadores no tenga dinero suficiente
                                \r
                                para iniciar una ronda.\r
                                """);
                menu();
            }
        } while (opcion == -1);

        juego();

    }

    //juego es llmado desde menu, Crea el pote inicial
    public void juego() {


        this.pote = 200;

        jugadores.get(0).setPoteJugador(jugadores.get(0).getPoteJugador() - 100);
        jugadores.get(1).setPoteJugador(jugadores.get(1).getPoteJugador() - 100);


        segundoLanzar(this.dado);
    }

    //Primer lanzamiento
    public int lanzar() {
        int apuesta = 0;


        int opcion = 0;

        //Sgun el tuerno
        if (this.turno % 2 == 0) {

            opcion = JOptionPane.showConfirmDialog(null,
                    jugadores.get(this.turno % 2).getNameJugador() + ", el pote actual es de " + this.pote
                            + " ¿Deseas lanzar el apuesta? ",
                    "Lanzamiento", JOptionPane.YES_NO_OPTION, JOptionPane.YES_NO_OPTION,
                    new ImageIcon(getClass().getResource("guayaba.png")));
            {
//Valida la opcion elgida por el jugador
                if (opcion == 0) {

                    //random para el dado
                    this.dado = (int) (Math.random() * 6) + 1;
//Validador de dados
                    if (this.dado == 1) {


                        JOptionPane.showConfirmDialog(null,
                                jugadores.get(0).getNameJugador()
                                        + " Con este dado no se puede apostar...\nPasa el turno",
                                "Lanzamiento", JOptionPane.DEFAULT_OPTION, JOptionPane.NO_OPTION,
                                new ImageIcon(getClass().getResource("uno.png")));
                        this.turno++;


                    } else if (this.dado == 2) {
                        apuesta = JOptionPane.showConfirmDialog(null,
                                jugadores.get(0).getNameJugador() + " Este es tu dado\n"
                                        + "¿Deseas hacer una apuesta?",
                                "Lanzamiento", JOptionPane.YES_NO_OPTION, JOptionPane.YES_NO_OPTION,
                                new ImageIcon(getClass().getResource("dos.png")));
                    } else if (this.dado == 3) {
                        apuesta = JOptionPane.showConfirmDialog(null,
                                jugadores.get(0).getNameJugador() + ". Este es tu dado\n"
                                        + "¿Deseas hacer una apuesta?",
                                "Lanzamiento", JOptionPane.YES_NO_OPTION, JOptionPane.YES_NO_OPTION,
                                new ImageIcon(getClass().getResource("tres.png")));
                    } else if (this.dado == 4) {
                        apuesta = JOptionPane.showConfirmDialog(null,
                                jugadores.get(0).getNameJugador() + ". Este es tu dado\n"
                                        + "¿Deseas hacer una apuesta?",
                                "Lanzamiento", JOptionPane.YES_NO_OPTION, JOptionPane.YES_NO_OPTION,
                                new ImageIcon(getClass().getResource("cuatro.png")));

                    } else if (this.dado == 5) {
                        apuesta = JOptionPane.showConfirmDialog(null,
                                jugadores.get(0).getNameJugador() + ". Este es tu dado\n"
                                        + "¿Deseas hacer una apuesta?",
                                "Lanzamiento", JOptionPane.YES_NO_OPTION, JOptionPane.YES_NO_OPTION,
                                new ImageIcon(getClass().getResource("cinco.png")));
                    } else if (this.dado == 6) {
                        JOptionPane.showConfirmDialog(null,
                                jugadores.get(0).getNameJugador()
                                        + ". Con este dado no puedes apostar...\nPasa el turno",
                                "Lanzamiento", JOptionPane.DEFAULT_OPTION, JOptionPane.NO_OPTION,
                                new ImageIcon(getClass().getResource("seis.png")));
                        this.turno++;


                    }

                } else
                    System.exit(1);
            }
        }
//valida el turno
        if (this.turno % 2 == 1) {

            opcion = JOptionPane.showConfirmDialog(null,
                    jugadores.get(this.turno % 2).getNameJugador() + ", el pote actual es de " + this.pote
                            + " ¿Deseas lanzar el apuesta ",
                    "Lanzamiento", JOptionPane.YES_NO_OPTION, JOptionPane.YES_NO_OPTION,
                    new ImageIcon(getClass().getResource("dado.png")));
            {
                if (opcion == 0) {

                    //random para sacar el dado
                    this.dado = (int) (Math.random() * 6) + 1;

                    //validad el dado
                    if (this.dado == 1) {
                        JOptionPane.showConfirmDialog(null,
                                jugadores.get(1).getNameJugador()
                                        + ". Con este dado no puedes apostar...\nPasa el turno",
                                "Lanzamiento", JOptionPane.DEFAULT_OPTION, JOptionPane.NO_OPTION,
                                new ImageIcon(getClass().getResource("uno.png")));
                        this.turno++;


                    } else if (this.dado == 2) {
                        apuesta = JOptionPane.showConfirmDialog(null,
                                jugadores.get(1).getNameJugador() + ". Este es tu dado\n\n"
                                        + "¿Deseas hacer una apuesta?",
                                "Lanzamiento", JOptionPane.YES_NO_OPTION, JOptionPane.YES_NO_OPTION,
                                new ImageIcon(getClass().getResource("dos.png")));
                    } else if (this.dado == 3) {
                        apuesta = JOptionPane.showConfirmDialog(null,
                                jugadores.get(1).getNameJugador() + ". Este es tu dado\n\n"
                                        + "¿Deseas hacer una apuesta?",
                                "Lanzamiento", JOptionPane.YES_NO_OPTION, JOptionPane.YES_NO_OPTION,
                                new ImageIcon(getClass().getResource("tres.png")));
                    } else if (this.dado == 4) {
                        apuesta = JOptionPane.showConfirmDialog(null,
                                jugadores.get(1).getNameJugador() + ". Este es tu dado\n\n"
                                        + "¿Deseas hacer una apuesta?",
                                "Lanzamiento", JOptionPane.YES_NO_OPTION, JOptionPane.YES_NO_OPTION,
                                new ImageIcon(getClass().getResource("cuatro.png")));
                    } else if (this.dado == 5) {
                        apuesta = JOptionPane.showConfirmDialog(null,
                                jugadores.get(1).getNameJugador() + ". Este es tu dado\n\n"
                                        + "¿Deseas hacer una apuesta?",
                                "Lanzamiento", JOptionPane.YES_NO_OPTION, JOptionPane.YES_NO_OPTION,
                                new ImageIcon(getClass().getResource("cinco.png")));
                    } else if (this.dado == 6) {


                        JOptionPane.showConfirmDialog(null,
                                jugadores.get(0).getNameJugador()
                                        + ". Con este dado no puedes apostar...\nPasa el turno",
                                "Lanzamiento", JOptionPane.DEFAULT_OPTION, JOptionPane.NO_OPTION,
                                new ImageIcon(getClass().getResource("seis.png")));
                        this.turno++;


                    }

                }
                //cierra la ventana si no quiere apostar

                else
                    System.exit(1);
            }


        }
        return apuesta;

    }

    //lanzamiento por segunda vez
    public int segundoLanzar(int azar) {

        int restar = 0;

        //mientras el pote sea >0 y los jugadores tengan dinero
        while (this.pote > 0 && (jugadores.get(this.turno % 2).getPoteJugador() >= 0)) {

            restar = apuesta();
            azar = this.dado;

            //dado del segundo lanzamiento
            this.dado = (int) (Math.random() * 6) + 1;
//compara el dado anterior con el nuevo
            if (this.dado < azar && restar != 0) {

                if (this.dado == 1) {

                    JOptionPane.showConfirmDialog(null,
                            jugadores.get(this.turno % 2).getNameJugador()
                                    + ". El dado que has sacado es menor o igua al anterior...\n Has perdido ",
                            "Perder", JOptionPane.DEFAULT_OPTION, JOptionPane.OK_OPTION,
                            new ImageIcon(getClass().getResource("uno.png")));

                } else if (this.dado == 2) {

                    JOptionPane.showConfirmDialog(null,
                            jugadores.get(this.turno % 2).getNameJugador()
                                    + ". El dado que has sacado es menor o igual anterior...\n Has perdido ",
                            "Perder", JOptionPane.DEFAULT_OPTION, JOptionPane.OK_OPTION,
                            new ImageIcon(getClass().getResource("dos.png")));

                } else if (this.dado == 3) {

                    JOptionPane.showConfirmDialog(null,
                            jugadores.get(this.turno % 2).getNameJugador()
                                    + ". El dado que has sacado es menor o igual anterior...\n Has perdido ",
                            "Perder", JOptionPane.DEFAULT_OPTION, JOptionPane.OK_OPTION,
                            new ImageIcon(getClass().getResource("tres.png")));

                } else if (this.dado == 4) {

                    JOptionPane.showConfirmDialog(null,
                            jugadores.get(this.turno % 2).getNameJugador()
                                    + ". El dado que has sacado es menor o igual anterior...\n Has perdido ",
                            "Perder", JOptionPane.DEFAULT_OPTION, JOptionPane.OK_OPTION,
                            new ImageIcon(getClass().getResource("cuatro.png")));

                } else if (this.dado == 5) {

                    JOptionPane.showConfirmDialog(null,
                            jugadores.get(this.turno % 2).getNameJugador()
                                    + ". El dado que has sacado es menor o igua al anterior...\n Has perdido ",
                            "Perder", JOptionPane.DEFAULT_OPTION, JOptionPane.OK_OPTION,
                            new ImageIcon(getClass().getResource("cinco.png")));

                }
                Restar(restar);

            } else if (this.dado > azar && restar != 0) {

                if (this.dado == 3) {

                    JOptionPane.showConfirmDialog(null,
                            jugadores.get(this.turno % 2).getNameJugador()
                                    + ". El dado que has sacado es mayor al anterior...\n Has ganado ",
                            "Ganar", JOptionPane.DEFAULT_OPTION, JOptionPane.OK_OPTION,
                            new ImageIcon(getClass().getResource("tres.png")));

                } else if (this.dado == 4) {

                    JOptionPane.showConfirmDialog(null,
                            jugadores.get(this.turno % 2).getNameJugador()
                                    + ". El dado que has sacado es mayor al anterior...\n Has ganado ",
                            "Ganar", JOptionPane.DEFAULT_OPTION, JOptionPane.OK_OPTION,
                            new ImageIcon(getClass().getResource("cuatro.png")));

                } else if (this.dado == 5) {

                    JOptionPane.showConfirmDialog(null,
                            jugadores.get(this.turno % 2).getNameJugador()
                                    + ". El dado que has sacado es mayor al anterior...\n Has ganado ",
                            "Ganar", JOptionPane.DEFAULT_OPTION, JOptionPane.OK_OPTION,
                            new ImageIcon(getClass().getResource("cinco.png")));

                } else if (this.dado == 6) {

                    JOptionPane.showConfirmDialog(null,
                            jugadores.get(this.turno % 2).getNameJugador()
                                    + ". El dado que has sacado es mayor al anterior...\n Has ganado",
                            "Ganar", JOptionPane.DEFAULT_OPTION, JOptionPane.OK_OPTION,
                            new ImageIcon(getClass().getResource("seis.png")));

                }
                Sumar(restar);

            }

            if (jugadores.get(this.turno % 2).getPoteJugador() == 0) {
                break;
            }

        }
        if (this.pote == 0) {
            juego();
        }

        return azar;

    }

    public int apuesta() {

        String converPote = "";
        int restar = 0;
        int valor = 0;
        int apuesta = 0;
        apuesta = lanzar();

        if ((apuesta == 0) && this.dado > 1 && this.dado < 6) {
            do {

                converPote = (String) JOptionPane.showInputDialog(null,
                        "Ingresa lo que deseas apostar,  " + jugadores.get(this.turno % 2).getNameJugador(), "Apuesta",
                        JOptionPane.WARNING_MESSAGE, new ImageIcon(getClass().getResource("dinero.png")), null, null);

                if (Jugador.EsNumero(converPote)) {

                    restar = Integer.parseInt(converPote);
                    valor = jugadores.get(this.turno % 2).getPoteJugador() - restar;

                }

            } while (valor < 0 || (this.pote - restar) < 0);
        }
        if (apuesta == 1) {

            this.turno++;
        }

        return restar;

    }

    public void Restar(int restar) {
        this.pote = (restar) + this.pote;

        restar = jugadores.get(this.turno % 2).getPoteJugador() - restar;
        jugadores.get(this.turno % 2).setPoteJugador(restar);
        JOptionPane.showConfirmDialog(null,
                jugadores.get(this.turno % 2).getNameJugador() + ". Tu dinero actual es "
                        + jugadores.get(this.turno % 2).getPoteJugador(),
                "Ganacias", JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE,
                new ImageIcon(getClass().getResource("dinero.png")));
        this.turno++;
    }

    public void Sumar(int sumar) {
        this.pote = this.pote - sumar;

        sumar = jugadores.get(this.turno % 2).getPoteJugador() + sumar;
        jugadores.get(this.turno % 2).setPoteJugador(sumar);

        JOptionPane.showConfirmDialog(null,
                jugadores.get(this.turno % 2).getNameJugador() + ". Tu dinero actual  es  "
                        + jugadores.get(this.turno % 2).getPoteJugador(),
                "Ganacias", JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE,
                new ImageIcon(getClass().getResource("dinero.png")));
        this.turno++;

    }
}
