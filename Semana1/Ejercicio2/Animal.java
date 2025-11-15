public class Animal {
   private String especie;
   private String habitat;
   private String zona_ubicacion;

   public Animal(String especie, String habitat, String zona_ubicacion) {
      this.especie = especie;
      this.habitat = habitat;
      this.zona_ubicacion = zona_ubicacion;
   }

   public void comer() {
      System.out.println(this.especie + " está comiendo...");
   }

   public String getEspecie() {
      return this.especie;
   }    
}