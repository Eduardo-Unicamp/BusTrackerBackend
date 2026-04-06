package com.bustracker.bus_tracker.util;

import com.bustracker.bus_tracker.entity.Registro;
import com.bustracker.bus_tracker.entity.RotaPrincipalOnibus;
import org.locationtech.jts.geom.*;
import org.locationtech.jts.operation.distance.DistanceOp;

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


    //dada a rota e um conjunto de dados(Devices), devolve o ponto da rota
    //mais próximo de todos os pontos
    public static Point closestRoutePointToCluster(List<Registro> registrosRecentes, LineString busRoute){
        //caso de lista vazia
        if (registrosRecentes == null || registrosRecentes.isEmpty()) {
            return null; // Futuramente lançar excessão
        }

        GeometryFactory factory = new GeometryFactory(new PrecisionModel(), 4326);

        double lat=0,lon=0;
        int numberOfPoints=0;

        for (Registro registro : registrosRecentes) {
            Point location = registro.getLocalizacao();

            //coodenadas do ponto na linha
            lat += location.getY();
            lon += location.getX();
            numberOfPoints++;
        }

        lon /= numberOfPoints;
        lat /= numberOfPoints;

        Point pontoMedio = factory.createPoint(new Coordinate(lon,lat));

        //projeta o ponto medio na rota
        Coordinate[] coordenadasProximas = DistanceOp.nearestPoints(busRoute,pontoMedio);
        Coordinate pontoNaLinha = coordenadasProximas[0];

        return factory.createPoint(pontoNaLinha);
    }
//remove pontos que estao isolados(Acima de um limiar de distancia de tds ou outros)
    public static void removePointsTooFarFromCluster(List<Registro> registrosRecentes, double outlierMaxDistance){
        int numberOfDevices = registrosRecentes.size();
        //0 ou 1 dispositivos: funcao nao se aplica
        if(numberOfDevices<=1){
            return;
        }
        //Futuramente: se tiver 2 tem que escolher o "mais confiavel" ou mais coerente


        //versao inicial: se um ponto está a mais de X metros de todos os outros descarta ele
        boolean isOutlier = true;

        for(Registro registro:registrosRecentes){
            Point ponto = registro.getLocalizacao();
            double lat = ponto.getY();
            double lon = ponto.getX();

            for(Registro registro1:registrosRecentes){
                Point ponto1 = registro1.getLocalizacao();
                double lat1 = ponto1.getY();
                double lon1 = ponto1.getX();

                if(ponto.isWithinDistance(ponto1,outlierMaxDistance)){
                    isOutlier = false;
                    break;
                }
            }
            if(isOutlier){
                registrosRecentes.remove(registro);
            }
        }




    }


}
