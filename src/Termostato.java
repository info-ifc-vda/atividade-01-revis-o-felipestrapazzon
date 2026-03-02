public class Termostato extends Dispositivo implements Conectavel, Monitoravel{
    
    private double temperaturaAlvo;
    private double temperaturaAtual;

    public Termostato(String localizacao, double temperaturaAtual){

        super(localizacao);
        this.temperaturaAtual = temperaturaAtual;
    }

    @Override
    public void conectarWifi(){

        System.out.println("Wifi Conectado!");
    };

    @Override
    public void desconectarWifi(){

        System.out.println("Wifi Desconectado!");
    };

    @Override
    public void gerarRelatorio(){

        System.out.println("A temperatura da " + localizacao + " está em: " + temperaturaAtual + "e em breve estará em: " + temperaturaAlvo);
    };

    @Override
    public void funcionar(){
        
        temperaturaAlvo = 25;
        temperaturaAtual = temperaturaAlvo;
        System.out.println("Controlando temperatura...");
        System.out.println("A temperatura foi alterada para : " + temperaturaAtual);
        System.out.println("======================");
    }
}
