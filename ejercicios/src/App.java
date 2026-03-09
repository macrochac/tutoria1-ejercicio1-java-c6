import java.util.Scanner;

public class App{
    
    static Scanner sc = new Scanner(System.in);
    
    static String usuario="admin";
    static String clave="1234";

    public static void main(String[] args) throws Exception {
       //login();
       //cajero();
       ventas();
    }

    public static void login() {
                    
        int intentos = 3;
        do {

            System.out.print("\nNombre de usuario: ");
            String nomUsuario = sc.nextLine();

            System.out.print("Contraseña: ");
            String password = sc.nextLine();

            intentos --;

            if(nomUsuario.equals(usuario) && password.equals(clave)){
                System.out.println("\nAcceso Permitido\n");
                intentos = 0;
            }else{
                if(intentos==0){
                    System.out.println("\nAcceso Bloqueado");
                }else{
                    System.out.println("\nEl usuario o contraseña son incorrectos tiene "+intentos+" oportunidades restantes antes que su usuario sea bloqueado");
                }
            }

        } while(intentos>0);
 
    }

    public static void cajero() {
        int cajero = 500000;
        boolean salir = false;
        int retiros =0;
        int valorRetirado=0;

        do{
            System.out.println("\n== MENU PRINCIPAL ==\n");
            System.out.println("1. Consultar Saldo.");
            System.out.println("2. Retirar Dinero");
            System.out.println("3. Salir\n");
            System.out.print("Escoja una opcion: ");

            int op = sc.nextInt();

            switch (op) {
                case 1:
                    System.out.println("\n== Consultar Saldo ==");
                    System.out.println("\nSaldo disponible: " + cajero);
                    break;
                case 2:
                    System.out.println("\n== Retirar Dinero ==");
                    System.out.print("\nIngrese Monto a Retirar: ");
                    sc.nextLine();
                    int montoRetirar = sc.nextInt();
                    if(montoRetirar>0 && montoRetirar<=cajero){
                        cajero -= montoRetirar;
                        valorRetirado += montoRetirar;
                        System.out.println("\nRetiro Exitoso. Saldo Restante: " + cajero);
                        retiros++;
                    }else{
                        System.out.println("\nRetiro no valido Saldo disponible: " + cajero);
                    }
                    break;
                case 3:
                    System.out.println("\nRealizo " + retiros + " retiros");
                    System.out.println("Retiro: " + valorRetirado);
                    System.out.println("Saldo disponible: " + cajero);
                    System.out.println("Cerrando Usuario...");
                    salir=true;
                    break;
                default:
                    System.out.println("\nEscriba una opcion correcta");
                    break;
            }

        } while(!salir);
    }

    public static void ventas() {
        
        boolean salir = false;
        int totalVendido = 0;
        int ventas = 0;

        do{
            System.out.println("\n== MENU PRINCIPAL ==\n");
            System.out.println("1. Registrar Venta.");
            System.out.println("2. Ver Total Vendido");
            System.out.println("3. Salir\n");
            System.out.print("Escoja una opcion: ");

            int op = sc.nextInt();

            switch (op) {
                case 1:
                    System.out.println("\n== Registrar Venta ==");
                    System.out.print("\nValor de la Venta: ");
                    int valorVenta = sc.nextInt();
                    if(valorVenta>0){
                        totalVendido += valorVenta;
                        ventas++;
                        System.out.println("Venta Registrada.");
                    }else{
                        System.out.println("\nValor de la venta es Incorrecto");    
                    }
                    break;
                case 2:
                    System.out.println("\n== Ver Total Vendido ==");
                    System.out.println("\nVenta Total Registrada "+ totalVendido);    
                    break;
                case 3:
                    System.out.println("\nRealizo " + ventas + " Ventas");
                    System.out.println("Total de ventas vendidas es: " + totalVendido);
                    System.out.println("Cerrando ventas...");
                    salir=true;
                    break;
                default:
                    System.out.println("\nEscriba una opcion correcta");
                    break;
            }

        } while(!salir);
        
    }

}
