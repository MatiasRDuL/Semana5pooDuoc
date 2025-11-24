package data;

import model.CentroCultivos;

import java.io.InputStreamReader;
import java.util.ArrayList;

import java.io.BufferedReader;
import java.io.IOException;

/** Clase que gestiona datos y aloja metodos de filtro */

public class GestorDatos {

    /** Declaracion de lista de centros de cultivo sobre la que se registraran la informacion de "datos.txt" */

    private ArrayList<CentroCultivos> listaCentros;

    public GestorDatos() {
        listaCentros = new ArrayList<>();
    }

    /** Metodo para leer archivo de .txt desde carpeta resources */

    public void leerArchivo(){

        try (BufferedReader br = new BufferedReader(new InputStreamReader(getClass().getClassLoader().getResourceAsStream("datos.txt")))) {
            String linea;
            if (br != null) {
                br.readLine();
                while ((linea = br.readLine()) != null){
                    String[] partes = linea.split(";");

                    String nombreCentro = partes[0];
                    String region = partes[1];
                    String comuna = partes[2];
                    int tonelajeExportado = Integer.parseInt(partes[3]);

                    listaCentros.add(new CentroCultivos(nombreCentro, region, comuna, tonelajeExportado));
                }
            } else  {
                System.out.println("No se encontro el archivo");
            }


        } catch (IOException e){
            System.out.println("Error al leer archivo");
        }
    }

    /** Get de lista de centros de cultivo */

    public ArrayList<CentroCultivos> getListaCentros() {
        return listaCentros;
    }

    /** Metodo de filtro por nombre de centros de cultivo */

    public static void filtroNombres(ArrayList<CentroCultivos> listaCentros, String nombreBuscar) {
        System.out.println("Resultados de la busqueda:");
        System.out.println("Nombre a buscar: " + nombreBuscar);
        boolean valorEncontrado = false;
        for  (CentroCultivos centrosPorNombre : listaCentros) {
            if (centrosPorNombre.getNombreCentro().toLowerCase().contains(nombreBuscar.toLowerCase())) {
                System.out.println(centrosPorNombre);
                valorEncontrado = true;
            }
        } if (!valorEncontrado) {
            System.out.println("No existe el nombre en la lista");
        }
    }

    /** Metodo de filtro por region de centros de cultivo */

    public static void filtroRegion(ArrayList<CentroCultivos> listaCentros, String regionBuscar) {
        System.out.println("Resultados de la busqueda:");
        System.out.println("Region a buscar: " + regionBuscar);
        boolean valorEncontrado = false;
        for (CentroCultivos centrosPorRegion : listaCentros) {
            if (centrosPorRegion.getRegion().toLowerCase().contains(regionBuscar.toLowerCase())) {
                System.out.println(centrosPorRegion);
                valorEncontrado = true;
            }
        } if (!valorEncontrado) {
            System.out.println("No existe registro de la region en la lista");
        }
    }

    /** Metodo de filtro por comuna de centros de cultivo */

    public static void filtroComuna(ArrayList<CentroCultivos> listaCentros, String comunaBuscar) {
        System.out.println("Resultados de la busqueda:");
        System.out.println("Comuna a buscar: " + comunaBuscar);
        boolean valorEncontrado = false;
        for (CentroCultivos centrosPorComuna : listaCentros) {
            if (centrosPorComuna.getComuna().toLowerCase().contains(comunaBuscar.toLowerCase())) {
                System.out.println(centrosPorComuna);
                valorEncontrado = true;
            }
        }  if (!valorEncontrado) {
            System.out.println("No existe registro de la comuna en la lista");
        }
    }

    /** Metodo de filtro por tonelaje exportado
     * @return centros de cultivo que superen el monto ingresado */

    public static void filtroTonelaje(ArrayList<CentroCultivos> listaCentros, int tonelajeBuscar) {
        System.out.println("Los centros que superan el monto ingresado son:");
        System.out.println("Cifra a comparar: " + tonelajeBuscar);
        boolean valorEncontrado = false;
        for (CentroCultivos centrosPorTonelaje : listaCentros) {
            if (centrosPorTonelaje.getTonelajeExportado() >= tonelajeBuscar) {
                System.out.println(centrosPorTonelaje);
                valorEncontrado = true;
            }
        } if (!valorEncontrado) {
            System.out.println("No existe registro de tonelaje superior al buscado");
        }
    }
}
