package com.bustracker.bus_tracker.util;

import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.GeometryFactory;
import org.locationtech.jts.geom.LineString;
import org.locationtech.jts.geom.PrecisionModel;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

import javax.xml.parsers.DocumentBuilderFactory;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class GpxParserUtil {

    private GpxParserUtil() {} // Impede instanciação

    public static LineString extrairLinhaDoGpx(String caminhoArquivo) throws Exception {
        File arquivoGpx = new File(caminhoArquivo);
        Document document = DocumentBuilderFactory.newInstance().newDocumentBuilder().parse(arquivoGpx);
        document.getDocumentElement().normalize();

        NodeList listaDePontos = document.getElementsByTagName("trkpt");
        List<Coordinate> coordenadas = new ArrayList<>();

        for (int i = 0; i < listaDePontos.getLength(); i++) {
            Element pontoGps = (Element) listaDePontos.item(i);
            double lat = Double.parseDouble(pontoGps.getAttribute("lat"));
            double lon = Double.parseDouble(pontoGps.getAttribute("lon"));

            // X = Longitude, Y = Latitude
            coordenadas.add(new Coordinate(lon, lat));
        }

        GeometryFactory factory = new GeometryFactory(new PrecisionModel(), 4326);
        return factory.createLineString(coordenadas.toArray(new Coordinate[0]));
    }
}