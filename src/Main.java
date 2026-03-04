import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        int menu;

        ClasePadre transaccion = new Mama("pedro", "125613", 0.0 , 3000.0);

        do{

            System.out.println("---------menu--------");
            System.out.println("1. Consultar Saldo");
            System.out.println("2. Ingresar Saldo");
            System.out.println("3. Retirar");
            System.out.println("4. Abonar");
            System.out.println("5. Ahorar");
            System.out.println("6. Consultar si tienes ahorros");
            System.out.println("7. SALIR");

            menu = sc.nextInt();

            switch (menu) {
                case 1:
                    System.out.println("Tu saldo actual es: " + transaccion.consultarSaldo());
                    break;
                
                case 2: 
                    System.out.println("Coloca el monto que desaeas INGRESAR");
                    Double ingreso = sc.nextDouble();
                    transaccion.sumarIngreso(ingreso);
                    break;

                case 3:
                    System.out.println("Coloca el monto que deseas RETIRAR");
                    Double retirar = sc.nextDouble();
                    transaccion.restarRetirar(retirar);
                    break;

                case 4:
                    System.out.println("Cuanto deseas ABONAR");
                    Double paga = sc.nextDouble();
                    transaccion.reducirPagar(paga);
                    break;

                case 5:
                    System.out.println("Cuanto desea AHORAR");
                    Double ahorar = sc.nextDouble();
                    ((Mama) transaccion).sumarAhorros(ahorar);
                    break;

                case 6:
                    System.out.println("su cuenta de ahorros tiene un saldo por: " + ((Mama)transaccion).consultaAhorros() );
                    break; 
                default:
                    System.out.println("*****OPCION NO VALIDA*******");
                    break;
            }
                
            }while (menu != 8);
            
                
            sc.close();
        }


    }

