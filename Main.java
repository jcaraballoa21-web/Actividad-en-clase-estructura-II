import java.util.*;

class Arista {
    String origen, destino;
    int peso;

    Arista(String o, String d, int p) {
        origen = o;
        destino = d;
        peso = p;
    }
}

public class Main {

    // Buscar índice del país
    static int buscar(String[] paises, String nombre) {
        for (int i = 0; i < paises.length; i++) {
            if (paises[i].equals(nombre)) return i;
        }
        return -1;
    }

    // Find
    static int find(int[] padre, int i) {
        if (padre[i] == i) return i;
        return padre[i] = find(padre, padre[i]);
    }

    // Union
    static void union(int[] padre, int a, int b) {
        padre[find(padre, a)] = find(padre, b);
    }

    public static void main(String[] args) {

        String[] paises = {"Colombia", "Peru", "Brasil", "Venezuela"};

        ArrayList<Arista> aristas = new ArrayList<>();

        aristas.add(new Arista("Colombia","Peru",4));
        aristas.add(new Arista("Colombia","Brasil",6));
        aristas.add(new Arista("Colombia","Venezuela",5));
        aristas.add(new Arista("Peru","Brasil",15));
        aristas.add(new Arista("Brasil","Venezuela",10));

        // Ordenar por peso
        aristas.sort(Comparator.comparingInt(a -> a.peso));

        int[] padre = new int[paises.length];
        for (int i = 0; i < paises.length; i++) padre[i] = i;

        System.out.println("Kruskal:");

        for (Arista a : aristas) {

            int x = buscar(paises, a.origen);
            int y = buscar(paises, a.destino);

            if (find(padre, x) != find(padre, y)) {
                System.out.println(a.origen + " - " + a.destino + " : " + a.peso);
                union(padre, x, y);
            }
        }
    }
}