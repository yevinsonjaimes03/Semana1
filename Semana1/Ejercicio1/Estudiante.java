public class Estudiante extends Usuario {

    private String horario_clases;
    private String grupo;
    public Estudiante(String nombre, int id, String password, String horario_clases, String grupo) {
        super(nombre, id, password);

        this.horario_clases = horario_clases;
        this.grupo = grupo;
    }
    public void subir_trabajos(){
        System.out.println("Está subiendo trabajos...");
    }
    public void actualizar_informacion(){
        System.out.println("Está actualizando información...");
    }
}
