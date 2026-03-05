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
    public Double reducirPagar(Double paga ){
        if( deudas >= paga){
            deudas -= paga;
            return deudas;
        }else{
            System.out.println("estas pagando mas de lo que debes \n su deuda es:" + deudas);
            return deudas;
        }
    }
    @Override
    public Double restarRetirar( Double retirar){
            totalCuenta -= retirar;
            return totalCuenta;
        }
        

    public void prestarAhorros(ClasePadre resceptora, Double monto){
    if(ahorros>= monto){
        ahorros-= monto;
        resceptora.recibirDinero(monto);
    }else{
        System.out.println("NO HAY DINERO SUFICIENTE");
    }
}

public Double getAhorros(){
    return ahorros;
}


public void prestarTotalCuenta(ClasePadre receptora, Double monto){
    if(totalCuenta >= monto){
        totalCuenta -= monto;
    }else{ 
        System.out.println("SALDO INSUFICIENTE");
    }
}

public Double getTotalCuenta(){
    return totalCuenta;
}

public Double consultarDeudas(Double consulta){
        return deudas;
    }

@Override
public void mostrarInfo(){
    super.mostrarInfo();
    System.out.println("Ahorros: " + ahorros);
}

    
}
