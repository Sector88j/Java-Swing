package org.evideojuego.clases.personas;

public class Empleado extends Persona{
    private String codigo;
    private String cargo;
    private double salario;

    public Empleado() {
    }

    public Empleado(String codigo, String name, String apellico, Integer edad, String cargo, Double salario) {
        super(name, apellico, edad);
        this.codigo = codigo;
        this.cargo = cargo;
        this.salario = salario;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }

    @Override
    public String toString() {
        return "Empleados{" +
                "codigo='" + codigo + '\'' +
                ", cargo='" + cargo + '\'' +
                ", salario=" + salario +
                 getName() + getApellico() +
                ", edad=" + edad + '}';
    }
}
