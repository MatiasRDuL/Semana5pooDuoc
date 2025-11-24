package model;

/** Clase que representa centros de cultivo. Incluye Nombre del centro, region, comuna y tonelaje exportado */

public class CentroCultivos {

    // Variables declaradas como private
    private String nombreCentro;
    private String region;
    private String comuna;
    private int tonelajeExportado;

    /** Constructor de CentroCultivo
     * @param nombreCentro nombre del centro de cultivo
     * @param region region en que se encuentra el centro
     * @param comuna comuna en que se encuentra el centro
     * @param tonelajeExportado tonelaje exportado el ultimo semestre
     * */

    //Constructor de objetos CentroCultivos
    public CentroCultivos(String nombreCentro, String region, String comuna, int tonelajeExportado) {
        this.nombreCentro = nombreCentro;
        this.region = region;
        this.comuna = comuna;
        this.tonelajeExportado = tonelajeExportado;
    }

    /** Getters de los atributos necesarios en metodos de filtro
     * @see data.GestorDatos */

    // Setters
    public String getNombreCentro() {
        return nombreCentro;
    }

    public String getRegion() {
        return region;
    }

    public String getComuna() {
        return comuna;
    }

    public int getTonelajeExportado() {
        return tonelajeExportado;
    }

    /** Metodo toString
     * @return Datos de los centros de cultivo de manera personalizada */

    //Metodo toString
    public String toString() {
        return "Nombre del centro: " + nombreCentro + " ||" + "Region: " + region + " ||" + "Comuna: " + comuna + " ||" + "Tonelaje exportado este semestre: " + tonelajeExportado + " ||";
    }
}
