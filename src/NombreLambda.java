import java.util.ArrayList;
import java.util.List;

public class NombreLambda {
    public static void main(String[] args) {
        List<String> nombres = new ArrayList();
        nombres.add("Victor");
        nombres.add("Juan");
        nombres.add("Maria");
        nombres.add("Bety");
        nombres.add("Carolina");
        nombres.add("Mar");
        List<String> listaconM = nombres.stream().filter(name-> name.startsWith("M")).toList();
        System.out.println(listaconM);

        List<String> listaMayus = nombres.stream().map(nombre-> nombre.toUpperCase()).toList();
        System.out.println(listaMayus);

        List<Integer> numero = new ArrayList<>();
        numero.add(1);
        numero.add(2);
        numero.add(3);
        numero.add(4);
        numero.add(5);

        List<Integer> dobles = numero.stream().map(num-> num*2).toList();
        System.out.println(dobles);

        Integer s2 = numero.stream().mapToInt(Integer::intValue).sum();
        System.out.println(s2);

    }
}
