public class Mama extends ClasePadre  {

    protected double ahorros = 30000;

    public Mama (String nombre, String numeroCuenta, Double totalCuenta, Double deudas){
        super(nombre,numeroCuenta,totalCuenta,deudas);
    
    }

    public Double consultaAhorros(){
        return ahorros;
    }

    public Double sumarAhorros(Double ahorar){
        ahorros += ahorar;
        return ahorros;
    }

    @Override
    public Double sumarIngreso(Double ingreso){
            totalCuenta += ingreso;
            return totalCuenta;
        }

    @Override
    public Double reducirPagar ( Double paga){
            deudas -= paga;
            return deudas;
    }
    @Override
    public Double restarRetirar( Double retirar){
            totalCuenta -= retirar;
            return totalCuenta;
        }
        



    
}
