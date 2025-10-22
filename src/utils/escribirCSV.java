package utils;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class escribirCSV {



    public void escribirCsv(String path){
        File file = new File(path);
        BufferedWriter bw = null;
        Usuario usuario1 = new Usuario(1,"Mikel","mikel@gmail.com");
        Usuario usuario2 = new Usuario(2,"Juan","juan@gmail.com");
        Usuario usuario3 = new Usuario(3,"Fermin","fermin@gmail.com");

        ArrayList<Usuario> listado = new ArrayList<>();
        listado.add(usuario1);
        listado.add(usuario2);
        listado.add(usuario3);

        try {
            bw = new BufferedWriter(new FileWriter(file));
            bw.write("id,nombre,email");
            bw.newLine();

            for(Usuario ele: listado){
                bw.write(ele.toCsv());
                bw.newLine();
            }

            System.out.println("Archivo CSV creado correctamente");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }finally{
            try {
                bw.close();
            } catch (IOException e) {
                System.out.println("No se ha cerrado el archivo correctamente");
            }
        }
    }
}
