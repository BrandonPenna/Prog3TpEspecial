package tpgrupal.utils;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.util.ArrayList;
import tpgrupal.Camion;
import tpgrupal.Paquete;
public class CSVReader {
    
    public ArrayList<Paquete> readPaquetes(String path) {

        ArrayList<String[]> lines = this.readContent(path);
        ArrayList<Paquete> paquetes = new ArrayList<>();

        // Empiezo en 1 porque la línea 0 contiene la cantidad total
        for (int i = 1; i < lines.size(); i++) {

            String[] line = lines.get(i);

            String id = line[0].trim();
            String codigo = line[1].trim();
            int peso = Integer.parseInt(line[2].trim());

            // en el csv viene 1 o 0
            boolean tieneAlimentos = line[3].trim().equals("1");

            int nivelUrgencia = Integer.parseInt(line[4].trim());

            paquetes.add(
                new Paquete(id, codigo, peso,
                tieneAlimentos, nivelUrgencia)
            );
        }

        return paquetes;
    }

    public ArrayList<Camion> readCamiones(String path) {

        ArrayList<String[]> lines = this.readContent(path);
        ArrayList<Camion> camiones = new ArrayList<>();

        // Empiezo en 1 porque la línea 0 contiene la cantidad total
        for (int i = 1; i < lines.size(); i++) {

            String[] line = lines.get(i);

            String id = line[0].trim();
            String patente = line[1].trim();

            // en el csv viene 1 o 0
            boolean refrigerado = line[2].trim().equals("1");

            int capacidad = Integer.parseInt(line[3].trim());

            camiones.add(
                new Camion(id, patente,
                          refrigerado, capacidad)
            );
        }

        return camiones;
    }

    private ArrayList<String[]> readContent(String path) {

        ArrayList<String[]> lines = new ArrayList<>();

        File file = new File(path);

        try (
            FileReader fileReader = new FileReader(file);
            BufferedReader bufferedReader =
                    new BufferedReader(fileReader)
        ) {

            String line;

            while ((line = bufferedReader.readLine()) != null) {
                line = line.trim();
                lines.add(line.split(";"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return lines;
    }
}
