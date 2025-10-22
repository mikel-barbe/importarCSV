package utils;

import java.io.*;
import java.util.ArrayList;

public class importarCSV {


    public void importarCsv(String path){
        File file = new File(path);
        BufferedReader br = null;
        ArrayList<Usuario> listado = new ArrayList<>();

        try {
            br = new BufferedReader(new FileReader(file));
            String linea = br.readLine();
            while((linea = br.readLine()) != null){
                String[] datos = linea.split(",");
                Usuario usuario = new Usuario(Integer.parseInt(datos[0]),datos[1],datos[2]);
                listado.add(usuario);
            }
            mostrarUsuario(listado);
        } catch (FileNotFoundException e) {
            System.out.println("Fichero no encontrado");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }finally{
            try {
                br.close();
            } catch (IOException e) {
                System.out.println("No se ha cerrado el archivo correctamente");
            }
        }
    }



    private void mostrarUsuario(ArrayList<Usuario> lista){
        for(Usuario ele: lista){
            System.out.println(ele);
        }

    }
}
