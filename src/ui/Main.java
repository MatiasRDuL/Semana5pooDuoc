package ui;

import data.GestorDatos;
import model.CentroCultivos;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

/** Clase principal donde se instancian los objetos y se maneja menu de filtros
 * @author Matias Rosales
 * @version 1.0 */

public class Main {
    public static void main(String[] args) {

        //Variable y scanner
        Scanner opcionMenu = new Scanner(System.in);
        int opcion = -1;

        /** Inicializacion y lista de centros de cultivo desde el archivo datos.txt */

        //Inicializacion y lista de centros de cultivo
        GestorDatos gestor = new GestorDatos();

        gestor.leerArchivo();

        ArrayList<CentroCultivos> listaCentros = gestor.getListaCentros();

        System.out.println("||================== Centros de cultivos ==================||");
        System.out.println();
        for (CentroCultivos cc : listaCentros) {
            System.out.println(cc.toString());
        }

        /** Inicializacion y lista de centros aplicando filtro basico */

        //Inicializacion y lista de centros que superen un tonelaje determinado
        ArrayList<CentroCultivos> centroToneSuperior = new  ArrayList<>();

        for  (CentroCultivos cc : listaCentros) {
            if (cc.getTonelajeExportado() > 100000) {
                centroToneSuperior.add(cc);
            }
        }

        System.out.println();
        System.out.println("Los centros que exportaron mas de 100 mil toneladas este semestre fueron: \n");
        for (CentroCultivos cc : centroToneSuperior) {
            System.out.println(cc.toString());
        }

        /** Menu en loop para aplicar filtros sobre cada atributo del objeto CentroCultivos */

        do {
            //Menu de busqueda por parametro especifico
            System.out.println("\nPor favor seleccione el parametro por el cual desea filtrar\n");
            System.out.println("1. Nombre de Centro");
            System.out.println("2. Region");
            System.out.println("3. Comuna");
            System.out.println("4. Tonelaje");
            System.out.println("5. Salir del menu");
            try {
                opcion = opcionMenu.nextInt();
                opcionMenu.nextLine();

                switch (opcion) {
                    case 1:
                        System.out.println("Por favor ingrese nombre del centro a ubicar");
                        String nombreBuscar = opcionMenu.nextLine();
                        GestorDatos.filtroNombres(listaCentros,nombreBuscar);
                        break;
                    case 2:
                        System.out.println("Por favor ingrese region del centro a ubicar");
                        String regionBuscar = opcionMenu.nextLine();
                        GestorDatos.filtroRegion(listaCentros,regionBuscar);
                        break;
                    case 3:
                        System.out.println("Por favor ingrese comuna del centro a ubicar");
                        String comunaBuscar = opcionMenu.nextLine();
                        GestorDatos.filtroComuna(listaCentros,comunaBuscar);
                        break;
                    case 4:
                        System.out.println("Por favor ingrese un monto");
                        int tonelajeBuscar = opcionMenu.nextInt();
                        GestorDatos.filtroTonelaje(listaCentros,tonelajeBuscar);
                        break;
                    case 5:
                        System.out.println("Gracias por utilizar este programa");
                        break;
                    default:
                        System.out.println("Opcion no valida. Por favor ingrese una opcion de la lista");
                        System.out.println();
                }
            } catch (InputMismatchException e) {
                System.out.println("Por favor solo ingrese valores numericos");
                opcionMenu.nextLine();
            }
        } while (opcion != 5);
        opcionMenu.close();
    }
}