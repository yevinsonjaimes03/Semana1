public class Cuidador {
    private String nombre;
    private int id;
    private String password;

    // Constructor
    public Cuidador(String nombre, int id, String password) {
        this.nombre = nombre;
        this.id = id;
        this.password = password;
    }

    public void registrar_animal(String especie) {
        System.out.println("Cuidador está registrando animal...");
    }

    public void ver_lista_animales() {
        System.out.println("Cuidador está viendo lista de animales...");
    }

    public void mostrar_informacion_animal(String especie) {
        System.out.println("Cuidador está mostrando información de animal...");
    }

    public void actualizar_o_eliminar_informacion_animal(String especie) {
        System.out.println("Cuidador está actualizando/eliminando información de animal...");
    }
}