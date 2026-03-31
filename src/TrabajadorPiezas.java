import java.util.Scanner;
public class TrabajadorPiezas extends Empleado
{
    private int NumPiezas;
    private double SalarioPiezas;
    //Declarando las variables necesarias para el calculo

    public TrabajadorPiezas(String nombre,String apellido, String nss,int Npiezas , double Spiezas)
    {
        super(nombre,  apellido, nss );
        NumPiezas = Npiezas;
        SalarioPiezas = Spiezas;
    }
    //Constructor con 5 parametros

    public void setNumPiezas(int NumPiezas)
    {
        this.NumPiezas = NumPiezas;
    }
    public int getNumPiezas()
    {
        return NumPiezas;
    }

    public void setSalarioPiezas (double SalarioPiezas){
        this.SalarioPiezas = SalarioPiezas;
    }
    public double getSalarioPiezas(){
        return SalarioPiezas;
    }
    //Setters y getters de Numero y salario de piezas
    @Override
    public static double ingresos()
    {
        return  SalarioPiezas * NumPiezas;
    }
}