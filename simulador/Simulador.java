import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

class Carro{
    private int id;
    private double latitude;
    private double longitude;
    private double destinoLat; 
    private double destinoLon;
    
    public Carro(int i){
        id = i;
        latitude = sortear(-20.01, -19.83); 
        longitude = sortear(-44.035, -43.845);
        sortearDestino();
    }

    private double sortear(double min, double max){
        return min + Math.random() * (max - min);
    }

    private void sortearDestino(){
        destinoLat = sortear(-20.01, -19.83);
        destinoLon = sortear(-44.035, -43.845);
    }

    public void mover(){
        double passo = 0.0001;
        double faltaLat = destinoLat - latitude;
        double faltaLon = destinoLon - longitude;                    
        double distancia = Math.sqrt(faltaLat * faltaLat + faltaLon * faltaLon);  //pitagoras

        if(distancia <= passo){
            latitude = destinoLat;
            longitude = destinoLon;
            sortearDestino();                                  // espaço 2
        } else {
            latitude = latitude + faltaLat / distancia * passo;
            longitude = longitude + faltaLon / distancia * passo;                      // espaço 3
        }
    }

    public String toString(){
        return "Carro " + id + ": " + latitude + ", " + longitude;
    }

    public String getDados(){
        return "id=" + id + "&lat=" + latitude + "&lon=" + longitude;
    }

}

public class Simulador{
    private static HttpClient cliente = HttpClient.newHttpClient();

    private static void enviar(Carro c) throws Exception{
        HttpRequest.Builder b = HttpRequest.newBuilder();
        b.uri(URI.create("http://localhost:8080/posicoes?" + c.getDados()));
        b.header("X-Chave", System.getenv("SIMULADOR_CHAVE"));
        b.POST(HttpRequest.BodyPublishers.noBody());
        HttpRequest pedido = b.build();
        cliente.send(pedido, HttpResponse.BodyHandlers.discarding());
    }

    public static void main(String[] args) throws Exception{
        Carro[] carros = new Carro[100];
        for(int i = 0; i < carros.length; i++){
            carros[i] = new Carro(i + 1);
        }

        //a cada segundo, todos andam
         while(true){
            for(int i = 0; i < carros.length; i++){
                carros[i].mover();
                enviar(carros[i]);
            }
            System.out.println(carros[41]);
            Thread.sleep(1000);
        }
    }
}