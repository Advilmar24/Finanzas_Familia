public class Hijo extends ClasePadre{
    

    
    protected Double ahorros = 100000.0;

public Hijo (String nombre, String numeroCuenta, Double totalCuenta, Double deudas ){
    super(nombre, numeroCuenta,totalCuenta,deudas);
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
        receptora.recibirDinero(monto);
    }else{ 
        System.out.println("SALDO INSUFICIENTE");
    }
}

public Double getTotalCuenta(){
    return totalCuenta;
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

    public Double consultarDeudas(Double consulta){
        return deudas;
    }


    

    @Override
public void mostrarInfo(){
    super.mostrarInfo();
    System.out.println("Ahorros: " + ahorros);
}

}

