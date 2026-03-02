public abstract class Dispositivo {
    
    private static int contadorId = 0;

    protected String localizacao;
    private int id;
    protected boolean ligado = false;

    public Dispositivo(String localizacao){
        
        contadorId++;
        this.id = contadorId;
        this.localizacao = localizacao;
        this.ligado = false;
    }

    public void ligar(){
        
        ligado = true;
    }

    public void desligar(){

        ligado = false;
    }

    public void exibirStatus(){

        System.out.println("Localização: " + localizacao);
        System.out.println("ID: " + id);

        if (ligado = true) {
            System.out.println("On / Off: On");
            
        }

        if (ligado = false) {
            System.out.println("On / Off: Off");
            
        }
        
        //SEPARADOR
        System.out.println("---------------");
    }

    abstract void funcionar();

    

}
