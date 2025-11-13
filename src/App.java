public class App {

    public static final String CLEAN_SCREEN = "\033[H\033[2J";

    public static void main(String[] args) throws Exception {
        int alto = Integer.parseInt(System.console().readLine("Introduce el alto del cuadrado: "));
        int ancho = Integer.parseInt(System.console().readLine("Introduce el ancho del cuadrado: "));
        int y = alto / 2;
        int x = ancho / 2;
        boolean auto = false;
        int velocidad;
        int direccion;

        while (true) {
            for (int i = 1; i <= alto; i++) {
                for (int j = 1; j <= ancho; j++) {
                    if (i == 1 || j == 1 || i == alto || j == ancho) {
                        System.out.print("*");
                    } else if (i == y && j == x) {
                        System.out.print("O");
                    } else {
                        System.out.print(" ");
                    }
                }
                System.out.println();
            }

            if (!auto) {
                System.out.print("""
                        W. Arriba
                        A. Izquierda
                        S. Abajo
                        D. Derecha
                        X. Automático
                        """);
                String opcion = "" + System.console().readLine().toUpperCase().charAt(0);
                switch (opcion) {
                    case "W" -> y = Math.max(2, Math.min(alto + 1, y - 1));
                    case "A" -> x = Math.max(2, Math.min(ancho - 1, x - 1));
                    case "S" -> y = Math.max(2, Math.min(alto - 1, y + 1));
                    case "D" -> x = Math.max(2, Math.min(ancho - 1, x + 1));
                    case "X" -> auto = true;
                }
            } else {
                do {
                    velocidad = (int) (Math.random() * 2 + 1);
                    direccion = (int) (Math.random() * 3 - 1);
                } while (velocidad == 0 || direccion == 0);

                x = Math.max(2, Math.min(ancho - 1, x + velocidad));
                y = Math.max(2, Math.min(alto - 1, y + velocidad));

                if (x >= ancho && direccion == 1 || x <= 1 && direccion == -1) {
                    x *= -1;
                }
                if (y >= alto && direccion == 1 || alto <= 1 && direccion == -1) {
                    y *= -1;
                }
            }

            Thread.sleep(200);
            System.out.print(CLEAN_SCREEN);
        }

    }
}
