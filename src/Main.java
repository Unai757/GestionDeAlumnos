import java.io.*;
import java.util.*;


public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Map<String, List<Double>> Alumnos = new HashMap<>();

        List<Map.Entry<String, Double>> listaRanking;


        double notamaxima;
        double media = 0;
        try (BufferedReader reader = new BufferedReader(new FileReader("alumnos.txt"))) {
            String linea;


            //Se muestran aqui las notas de los alumnos

            //Dividimos las líneas en un array con;
            while ((linea = reader.readLine()) != null) {
                String[] lineas = linea.split(";");
                System.out.println(linea);

                //Los nombres siendo el primer espacion del array y las notas el siguiente
                String nombres = lineas[0];
                String nota = lineas[1];
                //Convertimos la nota en un double en vez de un String
                double notaActual = Double.parseDouble(nota);
                //Aqui si existe ya el alumno le añadimos la nueva nota
                if (Alumnos.containsKey(nombres)) {
                    Alumnos.get(nombres).add(notaActual);
                    //Si no creamos un arraylist para añadir la nota y ponemos el alumno con su nombres y su nota
                } else {
                    List<Double> notas = new ArrayList<>();
                    notas.add(notaActual);
                    Alumnos.put(nombres, notas);

                }

            }
//Creamos este mapa para guardar el nombre y notas medias
            Map<String, Double> notasFinales = new HashMap<>();

            //Recorremos este mapa para hacer la suma de notas para luego calcular la media

            for (var entrada : Alumnos.entrySet()) {
                String nombre = entrada.getKey();
                List<Double> notas = entrada.getValue();
                double suma = 0;
                for (Double Nota : notas) {
                    suma += Nota;
                }
//Calculamos la media
                media = suma / notas.size();
                notasFinales.put(nombre, media);

            }
//Aquí ponemos los alumnos con nota aprobada
            System.out.println("Alumnos con la nota aprobada");
            for (var entrada : notasFinales.entrySet()) {
                Double NotaActual = entrada.getValue();
                if (NotaActual >= 5) {
                    System.out.println(NotaActual);
                }
            }
            // Creamos una lista con el hashmap
            listaRanking = new ArrayList<>(notasFinales.entrySet());
            //Ordenamos este arraylist en orden reverso y comparando por el valor para que el primero sea el mas alto
            System.out.println("Lista ordenada de la nota mas alta a la nota mas pequeña");
            listaRanking.sort(Collections.reverseOrder(Map.Entry.comparingByValue()));
            for (var entrada : listaRanking) {
                System.out.println(entrada.getKey() + " -> " + entrada.getValue());
            }

            //Creamos la variable notamaxima

            //Ponemos que la nota maxima sea de la lista el primero y que consiga el valor
            notamaxima = listaRanking.getFirst().getValue();
            System.out.println("La nota maxima es " + notamaxima);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
//Pedimos el nombre del archivo donde guardamos el dato
        System.out.println("¿Como quieres llamar al archivo donde guardar los datos?");
        String archivo = sc.nextLine();
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(archivo))) {
            writer.write("Lista de alumnos con sus notas");
            writer.newLine();
            for (var entrada : Alumnos.entrySet()) {
                writer.write(entrada.getKey() + " -> " + entrada.getValue());
                writer.newLine();
            }
            //Ponemos la lista de los alumnos con sus notas medias
            writer.write("Alumnos con sus notas medias");
            writer.newLine();
            for (var entrada : listaRanking) {
                writer.write(entrada.getKey() + " -> " + entrada.getValue());
                writer.newLine();
            }
            //Ponemos la lista de los alumnos con la nota aprobada
            writer.write("Alumnos con la nota aprobada");
            for (var entrada : listaRanking) {
                Double NotaActual = entrada.getValue();
                if (NotaActual >= 5) {
                    writer.newLine();
                    writer.write(entrada.getKey() + " -> " + NotaActual);

                }


            }
            //Mostramos la nota maxima
            writer.newLine();
            writer.write("La nota maxima es " + notamaxima);


        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}

