package org.evideojuego.clases.personas;

public abstract class Persona {
    public String name;
    public String apellico;
    public int edad;

    public Persona() {
    }

    public Persona(String name, String apellico, int edad) {
        this.name = name;
        this.apellico = apellico;
        this.edad = edad;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getApellico() {
        return apellico;
    }

    public void setApellico(String apellico) {
        this.apellico = apellico;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }
}
