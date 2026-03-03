public class Usuariogame {
    private String nomb;
    private int nivel;
    private  int exp;
    private  int vida;
    private  boolean vivo;




 public Usuariogame(String nomb) {
        this.nomb = nomb;
        this.nivel = 1;
        this.exp = 0;
        this.vida = 100;
        this.vivo = true;
    }

    public String getNomb() {
        return nomb;
    }

    public void setNomb(String nomb) {
        this.nomb = nomb;
    }

    public int getNivel() {
        return nivel;
    }

    public void setNivel(int nivel) {
        this.nivel = nivel;
    }

    public int getExp() {
        return exp;
    }

    public void setExp(int exp) {
        this.exp = exp;
    }

    public int getVida() {
        return vida;
    }

    public void setVida(int vida) {
        this.vida = vida;
    }

    public boolean isVivo() {
        return vivo;
    }

    public void setVivo(boolean vivo) {
        this.vivo = vivo;
    }

    @Override
    public String toString() {
        return "Usuariogame{" +
                "nomb='" + nomb + '\'' +
                ", nivel=" + nivel +
                ", exp=" + exp +
                ", vida=" + vida +
                ", vivo=" + vivo +
                '}';
    }
    // metodos

    public int ganar(){

     if(vivo == true) {

         System.out.println("El personaje esta muerto ");

         exp += 10;
         System.out.println("el personaje gano 10 puntps experiencia");
     }
         public int subirnivel(){
            if(vivo == true) {

                System.out.println("El personaje esta muerto ");

                nivel++;
                System.out.println("el personaje a subido de nivel a"+ nivel+ "Experiencia reiniciada";

            }
            vida-=15;
            if(vida <= 0){
                vida = 0;
                vivo = false;
                System.out.println("se desnuco el personaje ");

            }  else {
                System.out.println("a recibido 15 de daño");
            }
            public int curar




        }


 }

 }




