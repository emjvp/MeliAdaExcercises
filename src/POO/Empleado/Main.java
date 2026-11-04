package POO.Empleado;

class Empleado {

    String nombre;
    int edad;
    String cargo;
    double salario;
    int antiguedad;

    Empleado(String nombre,
             int edad,
             String cargo,
             double salario,
             int antiguedad) {

        this.nombre = nombre;
        this.edad = edad;
        this.cargo = cargo;
        this.salario = salario;
        this.antiguedad = antiguedad;
    }

    double calcularBono(){

        return this.antiguedad >= 5 ? this.salario * 0.2 : this.salario * 0.1;

    }

    void cumplirAnio(){
        this.edad++;
        this.antiguedad++;
        this.salario += (salario * 0.03);
    }

    void mostrarFicha() {
        System.out.println("Nombre: " + this.nombre +", Cargo: " + this.cargo + ", Salario: " + this.salario);
    }

}


public class Main {
    static void main(String[] args) {

        Empleado empleado1 = new Empleado(
                "Juan",
                21,
                "Operario",
                1400000,
                1
        );

        Empleado empleado2 = new Empleado(
                "Mateo",
                34,
                "Inspector",
                3500000,
                5
        );

        Empleado empleado3 = new Empleado(
                "Pepito",
                40,
                "Coordinador",
                8000000,
                15
                );

        empleado1.mostrarFicha();
        System.out.println();
        //
        empleado1.cumplirAnio();
        empleado1.mostrarFicha();
        System.out.println();
        empleado1.cumplirAnio();

        //
        empleado1.mostrarFicha();
        empleado2.mostrarFicha();
        empleado3.mostrarFicha();
    }
}
