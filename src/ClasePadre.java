public abstract class ClasePadre {
    protected String nombre;
    protected String numeroCuenta;
    protected Double totalCuenta;
    protected Double deudas;

    public ClasePadre(String nombre, String numeroCuenta, Double totalCuenta, Double deudas){
        this.nombre = nombre;
        this.numeroCuenta = numeroCuenta;
        this.totalCuenta = totalCuenta;
        this.deudas = deudas;
    }

    public abstract Double sumarIngreso(Double valor);
    public abstract Double reducirPagar(Double valor);
    public abstract Double restarRetirar(Double valor);

    public Double consultarSaldo(){
        return totalCuenta;
    }

    public void recibirDinero(Double monto){
        totalCuenta += monto;
    }

    public Double consultarDeudas(Double consulta){
        return deudas;
    }

    public void mostrarInfo(){
        System.out.println("Nombre: " + nombre);
        System.out.println("Numero de cuenta: " + numeroCuenta);
        System.out.println("Total Cuenta: " + totalCuenta);
        System.out.println("Deudas: " + deudas);
    }


}
