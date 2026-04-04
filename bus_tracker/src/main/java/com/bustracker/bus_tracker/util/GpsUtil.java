package com.bustracker.bus_tracker.util;

import com.bustracker.bus_tracker.entity.Registro;

import java.util.List;

public class GpsUtil {
    public GpsUtil(){

    }


    private static double haversineDistance(double lat1, double lon1, double lat2, double lon2) {
        //colocar funcao aqui
        return 1.1;//dummy
    }

     public static boolean isCloserThan(double lat1,double lat2, double lon1, double long2,double maxDistance){
        return haversineDistance(lat1,lat2,lon1,lat2)<=maxDistance;
    }

    public static List<Double> defineOficialLocation(List<Registro> registrosRecentes){
        //dada uma lista de registros recentes, retorna um par de coordendas "oficial"
        //representando a localização atual estimada do onibus

        //calcula uma media(versao bem simples inicial)
        Double mediaLat = 0.0;
        Double mediaLon = 0.0;
        int i = 0;
        for(Registro registro:registrosRecentes){
            mediaLat+=registro.getLatitude();
            mediaLon+=registro.getLongitude();
            i++;
        }
        mediaLat/=i;
        mediaLon/=i;

        return List.of(mediaLat,mediaLon);
    }

    public static boolean closerThanLimitToRoute(Double lat, Double lon, List<Double> BusRoute){
        return true;//dummy
    }



}
