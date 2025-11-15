public class Reptil extends Animal {

    private String tipo_escamas;
    private boolean venenoso;

    public Reptil(String especie, String habitat, String zona_ubicacion, String tipo_escamas, boolean venenoso) {
        super(especie, habitat, zona_ubicacion);
        this.tipo_escamas = tipo_escamas;
        this.venenoso = venenoso;
    }

    public void mudar_piel() {
        System.out.println(this.getEspecie() + " está mudando su piel...");
    }
}