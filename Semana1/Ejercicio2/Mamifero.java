public class Mamifero extends Animal {
    
    private String tipo_pelaje;
    private String alimentacion;

    public Mamifero(String especie, String habitat, String zona_ubicacion, String tipo_pelaje, String alimentacion) {
        super(especie, habitat, zona_ubicacion);
        this.tipo_pelaje = tipo_pelaje;
        this.alimentacion = alimentacion;
    }

    public void descansar() {
        System.out.println(this.getEspecie() + " está descansando...");
    }
}