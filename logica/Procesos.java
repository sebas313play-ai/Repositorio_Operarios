package logica;

public class Procesos {

    public void calcularSueldoNuevo(Operario op) {

        double sueldo = op.getSueldo();
        int antiguedad = op.getAntiguedad();

        double aumento = 0;
        double sueldoNuevo = sueldo;

        if (sueldo < 500 && antiguedad >= 10) {

            aumento = sueldo * 0.20;
            sueldoNuevo = sueldo + aumento;

        } else if (sueldo < 500 && antiguedad < 10) {

            aumento = sueldo * 0.05;
            sueldoNuevo = sueldo + aumento;

        } else {

            aumento = 0;
            sueldoNuevo = sueldo;

        }

        op.setAumento(aumento);
        op.setSueldoNuevo(sueldoNuevo);
    }
}