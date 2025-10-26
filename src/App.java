public class App {
    public static void main(String[] args) throws Exception {
        try {
            System.out.println("Este programa pinta una pirámide hecha a base de números.");
            System.out.print("Por favor, introduzca la altura de la pirámide: ");
            int altura = Integer.parseInt(System.console().readLine());

            for (int i = 1; i <= altura; i++) {

                for (int j = 1; j <= altura - i; j++) {
                    System.out.print(" ");
                }

                for (int k = 1; k <= i; k++) {
                    System.out.print(k);
                }

                for (int l = i - 1; l >= 1; l--) {
                    System.out.print(l);
                }

                System.out.println();
            }
        } catch (NumberFormatException e) {
            System.out.println("Número mal introducido.");
        } catch (Exception e) {
            System.out.println("Ha ocurrido un error inesperado.");
        }
    }
}