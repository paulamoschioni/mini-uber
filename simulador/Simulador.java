class Carro{
    private int id;
    private double latitude;
    private double longitude;

    public Carro(int i){
        id = i;
        latitude = sortear(-20.01, -19.83); 
        longitude = sortear(-44.035, -43.845);
    }

    private double sortear(double min, double max){
        return min + Math.random() * (max - min);
    }

    public String toString(){
        return "Carro " + id + ": " + latitude + ", " + longitude;
    }
}

public class Simulador{
    public static void main(String[] args){
        Carro[] carros = new Carro[100];

        for(int i = 0; i < carros.length; i++){
            carros[i] = new Carro(i + 1);
            System.out.println(carros[i]);
        }
    }
}