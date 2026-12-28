public class Carro {
    private int id;
    private double latitude;
    private double longitude;

    public Carro(int i){
        id = i;
        latitude = sortear(-20.01, -19.83); 
        longitude = sortear(-44.035, -43.845);
    }

    private double sortear(double min, double max){
        return Math.random();
    }

    public String toString(){
        return "Carro " + id + ": " + latitude + ", " + longitude;
    }
}
