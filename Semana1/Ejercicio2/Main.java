public class Main {
    public static void main(String[] args) {
        
        Cuidador juan = new Cuidador("Juan", 101, "pass123");

        Mamifero leonGenerico = new Mamifero("León", "Sabana", "Carnívoro", "África", "Pelo");
        Mamifero delfinGenerico = new Mamifero("Delfín", "Océano", "Carnívoro", "Pacífico", "Piel lisa");
        Reptil iguanaGenerica = new Reptil("Iguana", "Bosque", "Herbívoro", "América", false);
        Reptil serpienteGenerica = new Reptil("Serpiente", "Pantano", "Carnívoro", "Amazonas", false);


        juan.registrar_animal(leonGenerico.getEspecie());
        juan.ver_lista_animales();
        juan.mostrar_informacion_animal(delfinGenerico.getEspecie());
        juan.actualizar_o_eliminar_informacion_animal(serpienteGenerica.getEspecie());

        
        // León
        leonGenerico.comer();
        leonGenerico.descansar();
        
        // Delfín
        delfinGenerico.comer();
        delfinGenerico.descansar();
        
        // Iguana
        iguanaGenerica.comer();
        iguanaGenerica.mudar_piel();
        
        // Serpiente
        serpienteGenerica.comer();
        serpienteGenerica.mudar_piel();
    }
}