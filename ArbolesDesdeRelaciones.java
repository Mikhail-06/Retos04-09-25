import java.util.*;

public class ArbolesDesdeRelaciones {

    static HashMap<String, ArrayList<String>> hijosDe = new HashMap<String, ArrayList<String>>();
    static HashMap<String, String> padreDe = new HashMap<String, String>();
    static HashSet<String> todos = new HashSet<String>();

    public static void main(String[] args) {
        agregarRelacion("A", "B");
        agregarRelacion("A", "C");
        agregarRelacion("B", "D");
        agregarRelacion("C", "E");

        String error = validar();
        if (error != null) {
            System.out.println("Hay un problema: " + error);
            return;
        }

        ArrayList<String> raices = buscarRaices();
        if (raices.isEmpty()) {
            System.out.println("No hay raíces.");
            return;
        }

        System.out.println("Árbol(es) válido(s):");
        for (String r : raices) {
            imprimirArbol(r);
            System.out.println("------------------------");
        }
    }

    static void agregarRelacion(String padre, String hijo) {
        todos.add(padre);
        todos.add(hijo);

        ArrayList<String> lista = hijosDe.get(padre);
        if (lista == null) {
            lista = new ArrayList<String>();
            hijosDe.put(padre, lista);
        }
        lista.add(hijo);

        if (!padreDe.containsKey(hijo)) {
            padreDe.put(hijo, padre);
        } else {
            padreDe.put(hijo, padreDe.get(hijo));
        }
    }

    static String validar() {
        HashMap<String, Integer> conteoPadres = new HashMap<String, Integer>();
        for (Map.Entry<String, ArrayList<String>> e : hijosDe.entrySet()) {
            String p = e.getKey();
            ArrayList<String> hs = e.getValue();
            for (String h : hs) {
                int c = conteoPadres.getOrDefault(h, 0);
                conteoPadres.put(h, c + 1);
            }
        }
        for (Map.Entry<String, Integer> e : conteoPadres.entrySet()) {
            if (e.getValue() > 1) {
                return "El nodo '" + e.getKey() + "' tiene más de un padre.";
            }
        }

        HashSet<String> visitado = new HashSet<String>();
        HashSet<String> enStack = new HashSet<String>();

        for (String nodo : todos) {
            if (!visitado.contains(nodo)) {
                boolean hayCiclo = dfsCiclo(nodo, visitado, enStack);
                if (hayCiclo) {
                    return "Se detectó un ciclo que involucra al nodo '" + nodo + "'.";
                }
            }
        }

        return null;
    }

    static boolean dfsCiclo(String actual, HashSet<String> visitado, HashSet<String> enStack) {
        visitado.add(actual);
        enStack.add(actual);

        ArrayList<String> hs = hijosDe.get(actual);
        if (hs != null) {
            for (String h : hs) {
                if (!visitado.contains(h)) {
                    if (dfsCiclo(h, visitado, enStack)) return true;
                } else if (enStack.contains(h)) {
                    return true;
                }
            }
        }

        enStack.remove(actual);
        return false;
    }

    static ArrayList<String> buscarRaices() {
        ArrayList<String> raices = new ArrayList<String>();
        for (String n : todos) {
            boolean esHijoDeAlguien = false;
            for (Map.Entry<String, ArrayList<String>> e : hijosDe.entrySet()) {
                ArrayList<String> hs = e.getValue();
                if (hs != null) {
                    for (String h : hs) {
                        if (h.equals(n)) {
                            esHijoDeAlguien = true;
                            break;
                        }
                    }
                }
                if (esHijoDeAlguien) break;
            }
            if (!esHijoDeAlguien) {
                raices.add(n);
            }
        }
        return raices;
    }

    static void imprimirArbol(String raiz) {
        imprimirNodo(raiz, 0, new HashSet<String>());
    }

    static void imprimirNodo(String nodo, int nivel, HashSet<String> vistos) {
        if (vistos.contains(nodo)) {
            System.out.println(repetir("  ", nivel) + nodo + " (repetido?)");
            return;
        }
        vistos.add(nodo);

        System.out.println(repetir("  ", nivel) + nodo);

        ArrayList<String> hs = hijosDe.get(nodo);
        if (hs != null) {
            Collections.sort(hs);
            for (String h : hs) {
                imprimirNodo(h, nivel + 1, vistos);
            }
        }
    }

    static String repetir(String s, int veces) {
        String r = "";
        for (int i = 0; i < veces; i++) {
            r += s;
        }
        return r;
    }
}
