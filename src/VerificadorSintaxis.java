import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class VerificadorSintaxis {

    public static void analizar(String codigo) {
        Pila pila = new Pila();
        String[] lineas = codigo.split("\n");
        boolean hayError = false;

        // Expresión regular para capturar paréntesis, corchetes, llaves o etiquetas HTML de apertura/cierre
        Pattern pattern = Pattern.compile("(\\(\vert{}\\)|\\[\vert{}\\]|\\{|\\}|</?[a-zA-Z0-9]+>)");

        for (int i = 0; i < lineas.length; i++) {
            String lineaTexto = lineas[i];
            Matcher matcher = pattern.matcher(lineaTexto);

            while (matcher.find()) {
                String token = matcher.group();
                int columna = matcher.start() + 1;
                int linea = i + 1;

                if (esApertura(token)) {
                    pila.push(token, linea, columna);
                } else if (esCierre(token)) {
                    if (pila.isEmpty()) {
                        System.out.printf("❌ Error de sintaxis: Símbolo de cierre '%s' inesperado en línea %d, columna %d.\n", token, linea, columna);
                        hayError = true;
                        break;
                    }

                    try {
                        Nodo tope = pila.peek();
                        if (coinciden(tope.getSimbolo(), token)) {
                            pila.pop();
                        } else {
                            System.out.printf("❌ Error de sintaxis: Discrepancia entre '%s' (línea %d, col %d) y '%s' en línea %d, columna %d.\n",
                                    tope.getSimbolo(), tope.getLinea(), tope.getColumna(), token, linea, columna);
                            hayError = true;
                            break;
                        }
                    } catch (ExceptionPilaVacia e) {
                        System.out.println(e.getMessage());
                    }
                }
            }
            if (hayError) break;
        }

        if (!hayError) {
            if (!pila.isEmpty()) {
                try {
                    Nodo huérfano = pila.peek();
                    System.out.printf(" Error de sintaxis: El símbolo de apertura '%s' en línea %d, columna %d no fue cerrado.\n",
                            huérfano.getSimbolo(), huérfano.getLinea(), huérfano.getColumna());
                } catch (ExceptionPilaVacia e) {
                    System.out.println(e.getMessage());
                }
            } else {
                System.out.println(" ¡El texto / código está correctamente balanceado!");
            }
        }
    }

    private static boolean esApertura(String token) {
        return token.equals("(") || token.equals("[") || token.equals("{") || (token.startsWith("<") && !token.startsWith("</"));
    }

    private static boolean esCierre(String token) {
        return token.equals(")") || token.equals("]") || token.equals("}") || token.startsWith("</");
    }

    private static boolean coinciden(String apertura, String cierre) {
        if (apertura.equals("(") && cierre.equals(")")) return true;
        if (apertura.equals("[") && cierre.equals("]")) return true;
        if (apertura.equals("{") && cierre.equals("}")) return true;
        if (apertura.startsWith("<") && !apertura.startsWith("</") && cierre.startsWith("</")) {
            String tagApertura = apertura.substring(1, apertura.length() - 1);
            String tagCierre = cierre.substring(2, cierre.length() - 1);
            return tagApertura.equals(tagCierre);
        }
        return false;
    }

    public static void main(String[] args) {
        System.out.println("--- PRUEBA 1: Expresión Válida ---");
        String textoValido = "<div>\n  int x = (5 + [2 * 3]);\n</div>";
        analizar(textoValido);

        System.out.println("\n--- PRUEBA 2: Error de Cierre Huérfano ---");
        String textoInvalido1 = "int x = (5 + 2));";
        analizar(textoInvalido1);

        System.out.println("\n--- PRUEBA 3: Error de Etiqueta HTML no Coincidente ---");
        String textoInvalido2 = "<div>\n  <p>Texto aquí</div>\n</p>";
        analizar(textoInvalido2);
    }
}