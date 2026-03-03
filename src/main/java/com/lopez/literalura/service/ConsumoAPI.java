package com.lopez.literalura.service;
import java.net.URI;
import java.net.http.*;
public class ConsumoAPI {
    public String obtenerDatos(String url) {
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder().uri(URI.create(url)).build();
        try { return client.send(request, HttpResponse.BodyHandlers.ofString()).body(); }
        catch (Exception e) { return null; }
    }
}
