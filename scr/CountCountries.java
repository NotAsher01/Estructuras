import java.io.*;
import java.util.*;

public class CountCountries {
    public static void main(String[] args) throws IOException {
        System.out.println(countCountries().getOrDefault("Francia", 0));
    }
    public static Map<String, Integer> countCountries() throws IOException {
        BufferedReader reader = new BufferedReader(new FileReader("resources/Colfuturo-Seleccionados.csv"));
        String line;
        String[] datos;
        String pais;
        Map<String, Integer> paises= new HashMap<>();
        while ((line = reader.readLine())!=null) {
            //Trabajar con line
            datos=line.split(",");
            pais=datos[6];
            paises.put(pais,paises.getOrDefault(pais,0)+1);
        }
        reader.close();
        return paises;
    }
}
