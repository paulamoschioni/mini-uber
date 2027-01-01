package com.paulamoschioni.miniuber;

public class Distancia {
    private static final double KM_POR_GRAU_LAT = 111.0;
    private static final double KM_POR_GRAU_LON = 104.4;

    public static double emKm(double lat1, double lon1, double lat2, double lon2){
        double norteSul = (lat2 - lat1) * KM_POR_GRAU_LAT;
        double lesteOeste = (lon2 - lon1) * KM_POR_GRAU_LON; 
        return Math.sqrt(norteSul * norteSul + lesteOeste * lesteOeste);              
}