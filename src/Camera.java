public class Camera extends Dispositivo implements Conectavel, Monitoravel, Atualizavel{
    
    private boolean gravando;

    public Camera(String localizacao, boolean gravando){
        
        super(localizacao);
        this.gravando = gravando;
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

        if (ligado == true && gravando == true) {
            
            System.out.println("O dispositivo está ligado e está gravando");
        }else{

            System.out.println("A câmera está desligada.");
        }
    };

    @Override
    public void atualizarFirmware(){

        System.out.println("O Dispositivo foi atualizado!");
    };

    @Override
    public void funcionar(){

        gravando = true;
        if (ligado == true && gravando == true) {
            
            System.out.println("O câmera está ligada e está gravando");
        }
        
        if (gravando == true) {
            System.out.println("O sistema gravou alguns vídeos...");
            System.out.println("ATENÇÃO! Fizemos uma captação de movimento de imagem.");
        }
        
        System.out.println("======================");
    }
}
