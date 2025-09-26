/*
 * Proyecto: Implementación de Pila (Stack) con Listas Enlazadas
 * Creado por: Miguel Macias
 * Fecha de Creación: 25 de julio de 2025
 * Descripción: Clase principal que demuestra la implementación de una estructura de datos de Pila utilizando memoria dinámica (listas enlazadas).
 */
package pkg23630159_06;

import java.util.*;

public class Main {

    static Scanner l = new Scanner(System.in);
    static Scanner s = new Scanner(System.in);
    static Herramienta Pila = new Herramienta();
    static Herramienta Cima = new Herramienta();

    static int TamPila = 10, Contador = 0;

    public static boolean PilaVacia() {
        return Pila == null;

    }

    public static boolean PilaLlena() {
        return Contador == 10;
    }

    public static Herramienta Anterior() {
        Herramienta aux = Pila;
        Herramienta ant = Pila;
        while (aux.getSiguiente() != null) {
            ant = aux;
            aux = aux.getSiguiente();
        }
        return ant;

    }

    public static void Meter(Herramienta x) {
        if (PilaVacia()) {
            Pila = x;
            Cima = x;
        } else {
            Cima.setSiguiente(x);
            Cima = x;
        }

    }

    public static void Vaciar_Pila() {
        if (PilaVacia()) {
            System.out.println("Pila Vacia");
        } else {
            Herramienta Aux = new Herramienta();
            Aux = Pila;
            System.out.println("codigo \tNombre \tExistencia \tPrecio \tEspec \tSiguiente ");

            while (Aux != null) {
                System.out.print(Aux.getCodigo() + "\t");
                System.out.print(Aux.getNombre() + "\t");
                System.out.print(Aux.getExistencia() + "\t");
                System.out.print(Aux.getPrecio() + "\t");
                System.out.print(Aux.getEspecificacion() + "\t");
                if (Aux.getSiguiente() == null) {
                    System.out.println(Aux.getSiguiente());
                } else {
                    System.out.println(Aux.getSiguiente().getNombre());
                }
                Aux = Aux.getSiguiente();
            }
            System.out.println("Cima = " + Cima.getNombre());
        }
    }

    public static void Sacar() {
        if (PilaVacia()) {
            System.out.println("Pila Vacia");
        } else {
            System.out.println("codigo \tNombre \tExistencia \tPrecio \tEspecificaciones ");
            System.out.print(Cima.getCodigo() + "\t");
            System.out.print(Cima.getNombre() + "\t");
            System.out.print(Cima.getExistencia() + "\t");
            System.out.print(Cima.getPrecio() + "\t");
            System.out.println(Cima.getEspecificacion() + "\t");
            if (Pila == Cima) {
                Pila = null;
                Cima = null;
            } else {
                Cima = Anterior();
                Cima.setSiguiente(null);
            }
        }
    }

    public static void main(String[] args) {
        Cima = null;
        Pila = null; //Inicaliza pila
        int op = 0;
        while (op != 4) {

            System.out.println(" **** M  E  N  U ****  ");
            System.out.println("1. Meter (Push)");
            System.out.println("2. Sacar(Pop)");
            System.out.println("3. Vaciar pila");
            System.out.println("4. Terminar");
            op = l.nextInt();

            switch (op) {
                case 1:
                    System.out.println("Meter(Push) ");
                    if (PilaLlena()) {
                        System.out.println("Pila llena");
                    } else {
                        Herramienta x = new Herramienta();
                        System.out.println("Codigo");
                        x.setCodigo(l.nextInt());
                        System.out.println("Nombre");
                        x.setNombre(s.nextLine());
                        System.out.println("Cantidad");
                        x.setExistencia(l.nextInt());
                        System.out.println("Precio");
                        x.setPrecio(l.nextFloat());
                        System.out.println("Especificacion");
                        x.setEspecificacion(s.nextLine());
                        Meter(x);
                    }

                    break;
                case 2:
                    System.out.println("Sacar(pop)");
                    Sacar();

                    break;
                case 3:
                    System.out.println("Vaciar Pila");
                    Vaciar_Pila();

                    break;
                case 4:
                    System.out.println("Terminar");

                    break;
            }
        }
    }

}
