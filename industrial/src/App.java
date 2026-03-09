import java.util.Scanner;


public class App {

    static int stockPrima = 500;
    static int materialPrimaPorPieza = 25;
    static int maximaTurno = 20;
    static boolean ingreso=false;
    static int piezas = 0;

    static boolean operativo = true;
    static String reporteMaquina = "Sin Novedad";

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) throws Exception {
      login();
      if (ingreso){
        menu();
      }
    }

    public static void login() {
        final int codOperario = 4567;
        int turno = 0;
        int intentos = 3;

        do{
            System.out.print("\nIntroduzca el codigo del Operario: ");
            int codigo = sc.nextInt();

            System.out.print("Digite el numero de su turno: ");
            turno = sc.nextInt();
            intentos --;

            if(codigo==codOperario && turno >= 1 && turno <= 3){
               ingreso=true;
               intentos=0; 

            }else{
                
                if (intentos == 0){
                    System.out.println("\nAcceso Denegado, lo siento no puede ingresar cuenta bloqueda");
                }else{
                    System.out.println("\nAcceso Denegado, le quedan " + intentos + " intentos");
                }
            }

        }while(intentos>0);

    }

    public static void menu() {
        boolean cerrar = false;
        int totalPiezas = 0;
        
        do{
            System.out.println("\n==== MENU RINCIPAL ====\n");
            System.out.println("1. Producir piezas");
            System.out.println("2. Ver stock de materia prima");
            System.out.println("3. Reportar daño de máquina");
            System.out.println("4. Cerrar turno");

            System.out.print("\nEscoja una opcion: ");
            int opcion = sc.nextInt();
       
            switch (opcion) {
                case 1:
                    sc.nextLine();
                    System.out.println("\n== Producir Piezas ==");
                    System.out.print("\nEscriba la cantidad de piezas a fabricar: ");
                    
                    piezas = sc.nextInt();

                    totalPiezas += piezas;

                    int materialNecesarios = piezas * materialPrimaPorPieza;
                    
                    if(piezas > 0 && piezas <= 20 && materialNecesarios<=stockPrima && operativo){
                        stockPrima -= materialNecesarios;
                        System.out.println("\nProduccion Realizada con Exito");
                        System.out.println("Stock Restante: " + stockPrima +" Kg");
                    }else{
                        System.out.println("Materia prima insuficiente o produccion detenida");
                    }


                    break;
                case 2:
                    System.out.println("\n== Ver stock de materia prima ==");
                    System.out.println("Stock Restante: " + stockPrima+" Kg");
                    break;
                case 3:
                    sc.nextLine();
                    System.out.println("\n== Reportar daño de Maquina ==");
                    System.out.print("\nRegistre daño de la maquina: ");
                    reporteMaquina= sc.nextLine();
                    operativo = false;
                    System.out.println("\nMaquina en Mantenimiento...");
                    break;
                case 4:
                    System.out.println("\nTotal de piezas producidas: " + totalPiezas);
                    System.out.println("Materia Prima Restante: " + stockPrima +" Kg");
                    System.out.println("Estado de la maquina: " + reporteMaquina);              
                    System.out.println("\nTurno Finalizado.\n");
                    cerrar = true;
                    break;
                default:
                    System.out.println("\nDigite una opcion correcta.");
                    break;
            }                 
        }while(!cerrar);                
        
    }
}
