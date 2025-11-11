import java.sql.Date;

public class Empleado {

    private String dni;
    private String nombre;
    private char sexo;
    private int categoria, anios,sueldo;

    public Empleado(int anios, int sueldo, String nombre, char sexo, int categoria, String dni) {
        this.anios = anios;
        this.sueldo = sueldo;
        this.nombre = nombre;
        this.sexo = sexo;
        this.categoria = categoria;
        this.dni = dni;

        if(nombre.isEmpty() == false){
            if(dni.isEmpty() == false){
                if(sexo == 'F' || sexo == 'H'){
                    System.out.println("Se ha creado correctamente");
                } else {
                    throw new Exception("El genero debe ser H o F");
                }
            }else{
                throw new Exception("DNI esta vacio");
            }
        }else{
            throw new Exception("Nombre esta vacio");
        }
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public void setSexo(char sexo) {

        this.sexo = sexo;
    }

    public void setCategoria(int categoria) {
        if(1 <= categoria && categoria <=10){
            this.categoria = categoria;
            System.out.println("Categoria cambiada con exito");
        }else{
            System.out.println("La categoria debe ser un número entre 1 y 10");
        }
    }

    public int incrAnyo() {
        this.aniosos = anios+1;
        System.out.println("Se ha incrementado los anyos trabajados");
        return anios;
    }

    public void setSueldo(int sueldo) {
        this.sueldo = sueldo;
    }

    public String getNombre() {
        return nombre;
    }

    public String getDni() {
        return dni;
    }

    public char getSexo() {
        return sexo;
    }

    public int getCategoria() {
        return categoria;
    }

    public int getAnios() {
        return anios;
    }

    public int getSueldo() {
        return sueldo;
    }

    @java.lang.Override
    public java.lang.String toString() {
        return "Empleado{" +
                "dni='" + dni + '\'' +
                ", nombre='" + nombre + '\'' +
                ", sexo=" + sexo +
                ", categoria=" + categoria +
                ", anios=" + anios +
                ", sueldo=" + sueldo +
                '}';
    }
}