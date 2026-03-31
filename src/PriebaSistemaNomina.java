// Fig. 10.9: PruebaSistemaNomina.java
// Programa de prueba para la jerarqu?a de Empleado.

public class PruebaSistemaNomina
{
    private static Empleado TrabajadorPiezas;

    public static void main(String args[] )
    {
        // crea objetos de las subclases
        EmpleadoAsalariado empleadoAsalariado =
                new EmpleadoAsalariado( "John", "Smith", "111-11-1111", 800.00 );
        EmpleadoPorHoras empleadoPorHoras =
                new EmpleadoPorHoras( "Karen", "Price", "222-22-2222", 16.75, 40 );
        EmpleadoPorComision empleadoPorComision =
                new EmpleadoPorComision(
                        "Sue", "Jones", "333-33-3333", 10000, .06 );
        EmpleadoBaseMasComision empleadoBaseMasComision =
                new EmpleadoBaseMasComision(
                        "Bob", "Lewis", "444-44-4444", 5000, .04, 300 );
        TrabajadorPiezas trabajdorpiezas =
                new TrabajadorPiezas( "Diego", "Perez", "111-11-1111", 800 , 400);

        System.out.println( "Empleados procesados por separado:\n" );

        System.out.printf( "%s\n%s: $%,.2f\n\n",
                empleadoAsalariado, "ingresos", empleadoAsalariado.ingresos() );
        System.out.printf( "%s\n%s: $%,.2f\n\n",
                empleadoPorHoras, "ingresos", empleadoPorHoras.ingresos() );
        System.out.printf( "%s\n%s: $%,.2f\n\n",
                empleadoPorComision, "ingresos", empleadoPorComision.ingresos() );
        System.out.printf( "%s\n%s: $%,.2f\n\n",
                empleadoBaseMasComision,
                "ingresos", empleadoBaseMasComision.ingresos() );
        System.out.printf( "%s\n%s: $%,.2f\n\n",
                TrabajadorPiezas, "ingresos", TrabajadorPiezas.ingresos() );

        // crea un arreglo Empleado de cuatro elementos
        Empleado empleados[] = new Empleado[ 5 ];

        // inicializa el arreglo con objetos Empleado
        empleados[ 0 ] = empleadoAsalariado;
        empleados[ 1 ] = empleadoPorHoras;
        empleados[ 2 ] = empleadoPorComision;
        empleados[ 3 ] = empleadoBaseMasComision;
        empleados[ 4 ] = TrabajadorPiezas;

        System.out.println( "Empleados procesados en forma polimorfica:\n" );

        // procesa en forma gen?rica a cada elemento en el arreglo de empleados
        for ( Empleado empleadoActual : empleados )
        {
            System.out.println( empleadoActual ); // invoca a toString

            // determina si el elemento es un EmpleadoBaseMasComision
            if ( empleadoActual instanceof EmpleadoBaseMasComision )
            {
                // conversi?n descendente de la referencia de Empleado
                // a una referencia de EmpleadoBaseMasComision
                EmpleadoBaseMasComision empleado =
                        ( EmpleadoBaseMasComision ) empleadoActual;

                double salarioBaseAnterior = empleado.obtenerSalarioBase();
                empleado.establecerSalarioBase( 1.10 * salarioBaseAnterior );
                System.out.printf(
                        "el nuevo salario base con 10%% de aumento es : $%,.2f\n",
                        empleado.obtenerSalarioBase() );
            } // fin de if

            System.out.printf(
                    "ingresos $%,.2f\n\n", empleadoActual.ingresos() );
        } // fin de for

        // obtiene el nombre del tipo de cada objeto en el arreglo de empleados
        for ( int j = 0; j < empleados.length; j++ )
            System.out.printf( "El empleado %d es un %s\n", j,
                    empleados[ j ].getClass().getName() );
    } // fin de main
} // fin de la clase PruebaSistemaNomina

