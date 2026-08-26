public class Persona {

    // Atributos privados
    private String nombre;
    private int edad;
    private String documento;

    // Constructor
    public Persona(String nombre, int edad, String documento) {
        this.nombre = nombre;
        this.edad = edad;
        this.documento = documento;
    }

    // Getter nombre
    public String getNombre() {
        return nombre;
    }

    // Setter nombre
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    // Getter edad
    public int getEdad() {
        return edad;
    }

    // Setter edad
    public void setEdad(int edad) {
        this.edad = edad;
    }

    // Getter documento
    public String getDocumento() {
        return documento;
    }

    // Setter documento
    public void setDocumento(String documento) {
        this.documento = documento;
    }

    // Mostrar información
    public void mostrarInformacion() {

        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad);
        System.out.println("Documento: " + documento);
    }

    // Verificar si es mayor de edad
    public boolean esMayorDeEdad() {

        return edad > 18;
    }
}