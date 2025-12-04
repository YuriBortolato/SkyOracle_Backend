package com.skyoracle.api.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.Map;

@Data
@JsonIgnoreProperties(ignoreUnknown = true) // Ignora campos que a gente não quiser mapear
public class NasaResponse {

    // A NASA manda os metadados aqui (unidades, localização, etc)
    private Header header;

    // A parte "properties" contém os dados climáticos reais
    private Properties properties;

    @Data
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Header {
        private String title;
        private String api_version;
    }

    @Data
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Properties {
        // A NASA usa datas como chaves (ex: "20230101": 25.5)
        // Por isso usamos um Map<String, Double> para ser flexível
        @JsonProperty("parameter")
        private Map<String, Map<String, Double>> parameter;
    }
}
