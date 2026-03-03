package com.lopez.literalura.service;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
public class ConvertirDatos {
    private ObjectMapper mapper = new ObjectMapper();
    public JsonNode obtenerLista(String json) {
        try { return mapper.readTree(json).get("results"); }
        catch (Exception e) { return null; }
    }
}
