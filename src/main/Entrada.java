package main;

import utils.escribirCSV;
import utils.importarCSV;

public class Entrada {
    public static void main(String[] args) {
        importarCSV importarcsv = new importarCSV();
        escribirCSV escribirCsv = new escribirCSV();

        importarcsv.importarCsv("C:/Proyectos_GitHub/importarCSV_Java/src/resources/datosClientes.csv");
        escribirCsv.escribirCsv("C:/Proyectos_GitHub/importarCSV_Java/src/resources/clientesEscritos.csv");
    }
}
