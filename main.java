public class Main {
    public static void main(String[] args) {
        System.out.println("=== CASO 1: Exp. Matemática Válida ===");
        String caso1 = "int res = (5 + [3 * {2 + 1}]);";
        VerificadorSintaxis.analizarTexto(caso1);

        System.out.println("\n=== CASO 2: Exp. Matemática con Error de Jerarquía ===");
        String caso2 = "int res = (5 + [3 * {2 + 1})];";
        VerificadorSintaxis.analizarTexto(caso2);

        System.out.println("\n=== CASO 3: HTML Válido ===");
        String caso3 = "<html>\n  <body>\n    <h1>Titulo</h1>\n  </body>\n</html>";
        VerificadorSintaxis.analizarTexto(caso3);

        System.out.println("\n=== CASO 4: HTML con Cierre Huérfano ===");
        String caso4 = "<div>\n  <p>Texto sin cerrar\n</div>";
        VerificadorSintaxis.analizarTexto(caso4);
    }
}