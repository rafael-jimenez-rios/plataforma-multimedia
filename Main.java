package org.example;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;

public class Main {
    static int menu = 0;
    static int spp = 0;
    static int sN = 0;
    static int sN2 = 0;
    static int spp2 = 0;
    static Serie contenido1 = null;
    static Pelicula contenido2 = null;
    static Potcast contenido3 = null;
    static ArrayList<Contenido> contenidos = new ArrayList<Contenido>();

    static void serie() throws IOException{
        contenido1 = new Serie("The boys", "Accion", 25.5, 5);
        contenidos.add(contenido1);

    }
    static void pelicula() throws IOException{
        contenido2 = new Pelicula("Spirit", "Accion", 1.8, "Kelly");
        contenidos.add(contenido2);
    }
    static void potcast() throws IOException{
        contenido3 = new Potcast("flaco y pelon", "comedia", 5.3, "Rafael Jimenez");
        contenidos.add(contenido3);
    }

    static void mostrarContenidoSerie() {
        if (contenido1 == null){
            System.out.println("Primero deves ingresar una serie");
        }else{
            System.out.println(contenido1);
        }
    }
    static void mostrarContenidoPelicula() {
        if (contenido2 == null){
            System.out.println("Primero deves ingresar una pelicula");
        }else{
            System.out.println(contenido2);
        }
    }
    static void mostrarContenidoPotcast() {
        if (contenido3 == null){
            System.out.println("Primero deves ingresar una potcast");
        }else{
            System.out.println(contenido3);
        }
    }

    static void reproducirContenidO() throws IOException{
        for(Contenido cont : contenidos){
            System.out.println(cont.getTitulo());
            cont.reproducirCont();
        }
    }
    static void menu() throws IOException {

        BufferedReader leer = new BufferedReader(new InputStreamReader(System.in));
        while (menu != 7){
            System.out.println("""
                    Elije la opcion que vas a relizar
                    1. Registrar película
                    2. Registrar serie
                    3. Registrar podcast
                    4. Mostrar todo el contenido registrado
                    5. Datos de la clase padre
                    6. Datos particulares
                    7.-cerrar 
                    """);
            menu = Integer.parseInt(leer.readLine());
            if (menu == 1){
                System.out.println("Pelicula registrada");
                pelicula();
            }
            else if(menu == 2){
                System.out.println("Serie Registrada");
                serie();
            } else if (menu == 3) {
                System.out.println("Potcast Registrado");
                potcast();
            }
            else if (menu == 4){
                while (spp != 4) {
                    System.out.println("Que contenido quieres motrar");
                    System.out.println("""
                            1.- Pelicula
                            2.- Serie
                            3.- Potcast
                            4.- Cerrar
                            """);
                    spp = Integer.parseInt(leer.readLine());

                    if (spp == 1) {
                        mostrarContenidoPelicula();
                        System.out.println("Quires saber la duracion de la pelicula?");
                        System.out.println("""
                                1.- Si
                                2.- No""");
                        sN = Integer.parseInt(leer.readLine());
                        while (sN != 2){
                            if(sN == 1){
                                System.out.println(contenido2.getDuracion()+ "horas");
                                break;
                            }else{
                                System.out.println("Elije una opcion valida");
                                break;
                            }
                        }
                    } else if (spp == 2) {
                        mostrarContenidoSerie();
                        System.out.println("Quires saber la duracion de la serie?");
                        System.out.println("""
                                1.- Si
                                2.- No""");
                        sN = Integer.parseInt(leer.readLine());

                        while (sN != 2){
                            if(sN == 1){
                                System.out.println(contenido1.getDuracion()+ " horas");
                                break;
                            }else{
                                System.out.println("Elije una opcion valida");
                                break;
                            }
                        }
                        System.out.println("Quieres saber cuantas temporadas tienen la seire?");
                        System.out.println("""
                                1.- Si
                                2.- No""");
                        sN2 = Integer.parseInt(leer.readLine());

                        while (sN!=2){
                            if (sN2 == 1){
                                System.out.println("Temporadas "+ contenido1.getNumTemporadas());
                                break;
                            }
                        }
                    } else if (spp == 3) {
                        mostrarContenidoPotcast();
                        System.out.println("Quires saber la duracion del potcast?");
                        System.out.println("""
                                1.- Si
                                2.- No""");
                        sN = Integer.parseInt(leer.readLine());

                        while (sN != 2){
                            if(sN == 1){
                                System.out.println(contenido1.getDuracion()+ " horas");
                                break;
                            }else{
                                System.out.println("Elije una opcion valida");
                                break;
                            }
                        }
                    }
                }
            } else if (menu==5) {

                System.out.println("Datos de la clase padre: "+ "titulo(s): " + contenido1.getTitulo()+ "\n" + contenido2.getTitulo()+"\n"+ contenido3.getTitulo());
                System.out.println(" "+ "Generos: " + contenido1.getGenero()+ "\n" + contenido2.getGenero()+"\n"+ contenido3.getGenero());
                System.out.println(" "+ "titulo(s): " + contenido1.getDuracion()+ "\n" + contenido2.getDuracion()+"\n"+ contenido3.getDuracion());

            } else if (menu== 6) {

                while (spp2 != 4){
                    System.out.println("""
                        De cual quieres ver los datos particulares.
                        1.- Pelicula
                        2.- Serie
                        3.- Podcast
                        4.- cerrar""");
                    spp2 = Integer.parseInt(leer.readLine());
                    if (spp2 == 1){
                        System.out.println("Director "+ contenido2.getDirector());
                        break;
                    } else if (spp2 == 2) {
                        System.out.println("Numero de temporadas: "+ contenido1.getNumTemporadas());
                        break;
                    } else if (spp2 == 3) {
                        System.out.println("Nombre del presentador "+ contenido3.getNombrePresentador());
                        break;
                    }
                }


            } else{
                System.out.println("Elije una opcion valida");
            }
        }
    }
    static void main() throws IOException {
    menu();
    }
}
