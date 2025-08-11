public class Escaleranumerica {

        public static void main(String[] args) {
            int niveles = 5; // Número fijo de niveles (puedes cambiarlo)

            System.out.println("¡Generando una escalera numérica de " + niveles + " niveles!");
            System.out.println("\nEscalera ascendente:");
            imprimirEscaleraAscendente(niveles);

            System.out.println("\nEscalera descendente (usando recursividad):");
            imprimirEscaleraDescendenteRecursiva(niveles - 1); // Punto extra
        }

        // Escalera ascendente
        public static void imprimirEscaleraAscendente(int niveles) {
            for (int i = 1; i <= niveles; i++) {
                imprimirLinea(i);
            }
        }

        // Escalera descendente (recursiva)
        public static void imprimirEscaleraDescendenteRecursiva(int nivel) {
            if (nivel == 0) return;
            imprimirLinea(nivel);
            imprimirEscaleraDescendenteRecursiva(nivel - 1);
        }

        // Imprimir números del 1 hasta nivel
        public static void imprimirLinea(int nivel) {
            for (int i = 1; i <= nivel; i++) {
                System.out.print(i + " ");
            }
            System.out.println();
        }

        // Sobrecarga: Imprimir símbolos (no usado en este ejemplo, pero disponible)
        public static void imprimirLinea(int nivel, char simbolo) {
            for (int i = 1; i <= nivel; i++) {
                System.out.print(simbolo + " ");
            }
            System.out.println();
        }
    }


