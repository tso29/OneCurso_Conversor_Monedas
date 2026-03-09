import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {

        Scanner lectura = new Scanner(System.in);
        ConsultaAPI consulta = new ConsultaAPI();

        int opcion = 0;

        while (opcion != 7) {

            System.out.println("""
                    
                    ***********************************************
                    Sea bienvenido/a al Conversor de Moneda =]
                    
                    1) Dólar =>> Peso Argentino
                    2) Peso Argentino =>> Dólar
                    3) Dólar =>> Real Brasileño
                    4) Real Brasileño =>> Dólar
                    5) Dólar =>> Peso Colombiano
                    6) Peso colombiano =>> Dólar
                    7) Salir
                    Elija una opción válida:
                    ***********************************************
                    """);

            try {

                opcion = Integer.parseInt(lectura.nextLine());

                if (opcion == 7) {
                    System.out.println("Finalizando aplicación...");
                    break;
                }

                String monedaBase = "";
                String monedaDestino = "";

                switch (opcion) {

                    case 1 -> {
                        monedaBase = "USD";
                        monedaDestino = "ARS";
                    }

                    case 2 -> {
                        monedaBase = "ARS";
                        monedaDestino = "USD";
                    }

                    case 3 -> {
                        monedaBase = "USD";
                        monedaDestino = "BRL";
                    }

                    case 4 -> {
                        monedaBase = "BRL";
                        monedaDestino = "USD";
                    }

                    case 5 -> {
                        monedaBase = "USD";
                        monedaDestino = "COP";
                    }

                    case 6 -> {
                        monedaBase = "COP";
                        monedaDestino = "USD";
                    }

                    default -> {
                        System.out.println("Opción inválida.");
                        continue;
                    }
                }

                System.out.println("Ingrese el valor que desea convertir:");
                double cantidad = Double.parseDouble(lectura.nextLine());

                Moneda conversion = consulta.buscarConversion(monedaBase, monedaDestino);

                double resultado = Math.round((cantidad * conversion.conversion_rate()) * 100.0) / 100.0;

                System.out.println(cantidad + " " + monedaBase +
                        " equivale a " + resultado + " " + monedaDestino);

            } catch (NumberFormatException e) {
                System.out.println("Debe ingresar un número válido.");
            } catch (RuntimeException e) {
                System.out.println(e.getMessage());
            }
        }

        lectura.close();
    }
}