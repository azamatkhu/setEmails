import java.util.*;

public class setEmails {
    public static void main(String[] args) {
        // Declaramos variables Scanner, Hashset y un boolean para bucle
        Scanner sc = new Scanner(System.in);
        Set<String> emails = new HashSet<>();
        boolean programa = true;

        // Mostramos menu graficamente para el usuario
        while (programa) {
            System.out.println("----------------------------------");
            System.out.println("1. Registrar un email nuevo");
            System.out.println("2. Mostrar todos los emails registrados");
            System.out.println("3. Comprobar si un email está registrado");
            System.out.println("0. Salir");
            System.out.println("---- Elige una opcion -------------");

            int opcion = sc.nextInt();
            sc.nextLine();

            // Manejo del menu, utilizando switch y cases
            switch (opcion) {
                // case 1: sirve para poner un nuevo email.
                case 1:
                    System.out.println("Escribe el email: ");
                    String email = sc.nextLine();

                    // si hashset ya contiene un email, ponemos que el email ya existe
                    // y sino, lo añadimos
                    if (emails.contains(email)) {
                        System.out.println("El email ya existe");
                    } else {
                        emails.add(email);
                    }
                    break;
                // case 2: sirve para mostrar todos los emails registrados
                case 2:
                    System.out.println("La lista de todos emails registrados ");

                    for (String e: emails) {
                        System.out.println("- " + e);
                    }
                    break;
                // case 2: sirve para comprobar email
                case 3:
                    System.out.println("Que email quieres comprobar? ");
                    String emailComprobar = sc.nextLine();

                    // si hashset contiene email que quieremos comprobar, salga que email esta registrado
                    // sino, salga que email no esta registado.
                    if (emails.contains(emailComprobar)) {
                        System.out.println("Sí, " + emailComprobar + " esta registrado!");
                    } else {
                        System.out.println("No, " + emailComprobar + " no esta registrado!");
                    }
                    break;
                // case 0: sirve para salir de bucle
                case 0:
                    System.out.println("Saliendo...");
                    programa = false;
                    break;
                // default: para manejar las opciones no validas.
                default:
                    System.out.println("La opcion no es valida!");
                    break;
            }
        }
    }
}