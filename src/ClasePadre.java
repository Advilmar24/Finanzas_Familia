public abstract class ClasePadre {
    private double nombre;
    private double numeroCuenta;
    private double totalCuenta;
    private double deudas;

    public ClasePadre(double nombre, double numeroCuenta, double totalCuenta, double deudas){
        this.nombre = nombre;
        this.numeroCuenta = numeroCuenta;
        this.totalCuenta = totalCuenta;
        this.deudas = deudas;
    }

    public abstract Double sumarIngreso(Double valor);
    public abstract Double reducirPagar(Double valor);
    public abstract Double restarSacar(Double valor);

    public Double consultarSaldo(){
        return totalCuenta;
    }


}
