public class Profesor extends Usuario {

    private String materia_asignada;
    private String horario_clases;
    public Profesor(String nombre, int id, String password, String materia_asignada, String horario_clases) {
        super(nombre, id, password);

        this.materia_asignada = materia_asignada;
        this.horario_clases = horario_clases;
    }  
    public void editar_notas(){
        System.out.println("Está editando notas...");
    }
    public void administrar_notas(){
        System.out.println("Está administrando notas...");
    }   
    public void crear_notas(){
        System.out.println("Está creando notas...");
    }
    public void borrar_notas(){
        System.out.println("Está borrando notas...");
    }
}