import java.util.Scanner;

public class Lampada extends Dispositivo implements Conectavel, Agendavel {

    Scanner scanner = new Scanner(System.in);

    private String cor;
    private int intensidade;
    

    public Lampada(String localizacao, String cor, int intensidade) {

        super(localizacao); // chama construtor do pai
        this.cor = cor;
        this.intensidade = intensidade;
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
    public void agendarAtividade(){
        
        System.out.println("Atividade agendada");        
    };

    @Override
    public void cancelarAgendamento(){

        System.out.println("Atividade cancelada");
    };

    @Override
    public void funcionar(){
        
        if(ligado = true){
            System.out.println("Lampada ligada");
            System.out.println("A intesidade da lâmpada está em: " + intensidade + "%");
            System.out.println("A cor atual da lâmpada está em: " + cor);
        }else{
            
            System.out.println("Lampada desligada");
        }

        System.out.println("======================");
    }

}
