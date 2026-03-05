import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        int menu;

        ClasePadre transaccion = new Mama("pedro", "125613", 50000.0 , 3000.0);
        ClasePadre transaccion2 = new Papa("carlos", "1241212", 30000.0, 4000.0  );
        ClasePadre transaccion3 = new Hijo("Sebas", "1465165", 90000.0, 20000.0);
        do{

            System.out.println("---------menu para Mama--------");
            System.out.println("1. Consultar Saldo");
            System.out.println("2. Ingresar Saldo");
            System.out.println("3. Retirar");
            System.out.println("4. Abonar");
            System.out.println("5. Ahorar");
            System.out.println("6. Consultar si tienes ahorros");
            System.out.println("7. Prestar dinero");
            System.out.println("8. Mostrar informacion de Todos");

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
                    
                case 7:
                    do{
                        System.out.println("****AQUIEN DESEA PRESTARLE");
                        System.out.println("1. Mama presta a Papa");
                        System.out.println("2. mama presta a Hijo");
                        System.out.println("3. Papa presta a Mama");
                        System.out.println("4. Papa presta a Hijo");
                        System.out.println("5. Hijo presta a Mama");
                        System.out.println("6. Hijo presta a Papa");
                        System.out.println("7. SALIR");

                        menu = sc.nextInt();
                        switch (menu) {
                            case 1:
                                do{
                                    System.out.println("Dedonde quiere prestarle");
                                    System.out.println("1. ahorros");
                                    System.out.println("2. Total Cuenta");
                                    System.out.println("3. Para volver");

                                    menu = sc.nextInt();
                                    switch (menu) {
                                        case 1:
                                            System.out.println("cuanto desea prestar");
                                            Double monto = sc.nextDouble();
                                            ((Mama) transaccion).prestarAhorros(transaccion2, monto);
                                            break;

                                        case 2: 
                                            System.out.println("¿Cuanto desea prestar?");
                                            Double monto2 = sc.nextDouble();
                                            ((Mama)transaccion).prestarTotalCuenta(transaccion2, monto2);
                                            break;
                                    
                                        default:
                                            System.out.println("---------------------------------");
                                            break;
                                    }
                                }while (menu !=3);
                                break;

                                case 2:
                                do{
                                    System.out.println("Dedonde quiere prestarle");
                                    System.out.println("1. ahorros");
                                    System.out.println("2. Total Cuenta");
                                    System.out.println("3. Para volver");

                                    menu = sc.nextInt();
                                    switch (menu) {
                                        case 1:
                                            System.out.println("cuanto desea prestar");
                                            Double monto = sc.nextDouble();
                                            ((Mama) transaccion).prestarAhorros(transaccion3, monto);
                                            break;

                                        case 2: 
                                            System.out.println("¿Cuanto desea prestar?");
                                            Double monto2 = sc.nextDouble();
                                            ((Mama)transaccion).prestarTotalCuenta(transaccion3, monto2);
                                            break;
                                    
                                        default:
                                            System.out.println("---------------------------------");
                                            break;
                                    }
                                }while (menu !=3);
                                break;

                            case 3:
                                do{
                                    System.out.println("Dedonde quiere prestarle");
                                    System.out.println("1. ahorros");
                                    System.out.println("2. Total Cuenta");
                                    System.out.println("3. Para volver");

                                    menu = sc.nextInt();
                                    switch (menu) {
                                        case 1:
                                            System.out.println("cuanto desea prestar");
                                            Double monto = sc.nextDouble();
                                            ((Papa) transaccion2).prestarAhorros(transaccion, monto);
                                            break;

                                        case 2: 
                                            System.out.println("¿Cuanto desea prestar?");
                                            Double monto2 = sc.nextDouble();
                                            ((Papa)transaccion2).prestarTotalCuenta(transaccion, monto2);
                                            break;
                                    
                                        default:
                                            System.out.println("----------------------------------------");
                                            break;
                                    }
                                }while (menu !=3);

                                break;

                                case 4:
                                do{
                                    System.out.println("Dedonde quiere prestarle");
                                    System.out.println("1. ahorros");
                                    System.out.println("2. Total Cuenta");
                                    System.out.println("3. Para volver");

                                    menu = sc.nextInt();
                                    switch (menu) {
                                        case 1:
                                            System.out.println("cuanto desea prestar");
                                            Double monto = sc.nextDouble();
                                            ((Papa) transaccion).prestarAhorros(transaccion3, monto);
                                            break;

                                        case 2: 
                                            System.out.println("¿Cuanto desea prestar?");
                                            Double monto2 = sc.nextDouble();
                                            ((Papa)transaccion).prestarTotalCuenta(transaccion3, monto2);
                                            break;
                                    
                                        default:
                                            System.out.println("---------------------------------");
                                            break;
                                    }
                                }while (menu !=3);
                                break;

                                case 5:
                                do{
                                    System.out.println("Dedonde quiere prestarle");
                                    System.out.println("1. ahorros");
                                    System.out.println("2. Total Cuenta");
                                    System.out.println("3. Para volver");

                                    menu = sc.nextInt();
                                    switch (menu) {
                                        case 1:
                                            System.out.println("cuanto desea prestar");
                                            Double monto = sc.nextDouble();
                                            ((Hijo) transaccion3).prestarAhorros(transaccion, monto);
                                            break;

                                        case 2: 
                                            System.out.println("¿Cuanto desea prestar?");
                                            Double monto2 = sc.nextDouble();
                                            ((Hijo)transaccion3).prestarTotalCuenta(transaccion, monto2);
                                            break;
                                    
                                        default:
                                            System.out.println("---------------------------------");
                                            break;
                                    }
                                }while (menu !=3);
                                break;

                                case 6:
                                do{
                                    System.out.println("Dedonde quiere prestarle");
                                    System.out.println("1. ahorros");
                                    System.out.println("2. Total Cuenta");
                                    System.out.println("3. Para volver");

                                    menu = sc.nextInt();
                                    switch (menu) {
                                        case 1:
                                            System.out.println("cuanto desea prestar");
                                            Double monto = sc.nextDouble();
                                            ((Hijo) transaccion).prestarAhorros(transaccion2, monto);
                                            break;

                                        case 2: 
                                            System.out.println("¿Cuanto desea prestar?");
                                            Double monto2 = sc.nextDouble();
                                            ((Hijo)transaccion).prestarTotalCuenta(transaccion2, monto2);
                                            break;
                                    
                                        default:
                                            System.out.println("---------------------------------");
                                            break;
                                    }
                                }while (menu !=7);
                                break;



                            
                        }
                    }while (menu !=7); 


                    case 8:
                        System.out.println("---- Mama ----");
                        transaccion.mostrarInfo();

                        System.out.println("---- Papa ----");
                        transaccion2.mostrarInfo();

                        System.out.println("---- Hijo ----");
                        transaccion3.mostrarInfo();
                        break;

                default:
                    System.out.println("-------------------------");
                    break;
            }

                
            }while (menu != 8);
            
                
            sc.close();
        }
    }

