package com.itq.fasteat.util;

public class GeofenceHelper {
    public static final double CAMPUS_LAT = 20.5937;
    public static final double CAMPUS_LON = -100.4096;
    public static final double RADIO_MAXIMO_METROS = 3000.0;

    public static double calcularDistanciaMetros(double latUsuario, double lonUsuario, double latCampus, double lonCampus) {
        double radioTierra = 6371000.0;
        double dLat = Math.toRadians(latCampus - latUsuario);
        double dLon = Math.toRadians(lonCampus - lonUsuario);
        double a = Math.sin(dLat / 2) * Math.sin(dLat / 2)
                + Math.cos(Math.toRadians(latUsuario)) * Math.cos(Math.toRadians(latCampus))
                * Math.sin(dLon / 2) * Math.sin(dLon / 2);
        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
        return radioTierra * c;
    }

    public static boolean estaDentroDeCampus(double latUsuario, double lonUsuario) {
        return calcularDistanciaMetros(latUsuario, lonUsuario, CAMPUS_LAT, CAMPUS_LON) <= RADIO_MAXIMO_METROS;
    }
}