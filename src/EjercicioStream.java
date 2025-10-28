import java.util.List;
import java.util.Scanner;
import java.util.TreeMap;

public class EjercicioStream {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        System.out.println("Ingrese nombres");
        System.out.println("Escribir ORDENAR cuando lo requiera");

        TreeMap<String,String> personas = new TreeMap<>();

        while (true) {
            System.out.print("Nombre: ");
            String nombre = entrada.nextLine();


            if (nombre.equalsIgnoreCase("ORDENAR")) {
                break;
            }


            personas.put(nombre, "");
        }


        System.out.println("\nNombres ordenados alfabéticamente");
        for (String n : personas.keySet()) {
            System.out.println(n);



        }
        List<String> listaMayus = personas.stream().map(nombre-> personas.toUpperCase()).toList();
        System.out.println(listaMayus);

        entrada.close();

    }
}
