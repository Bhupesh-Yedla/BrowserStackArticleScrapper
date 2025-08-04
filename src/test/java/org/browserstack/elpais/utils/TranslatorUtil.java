package org.browserstack.elpais.utils;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import java.util.HashMap;
import java.util.Map;

public class TranslatorUtil {

  public static final String X_RAPID_API_HOST = "rapid-translate-multi-traduction.p.rapidapi.com";
  public static final String X_RAPID_API_KEY = "e71b5473b9msh5860c49737458d8p12d14djsn7dec65bf0560";
  public static final String RAPID_API_URL = "https://rapid-translate-multi-traduction.p.rapidapi.com/t";

  public static String translateToEnglish(String spanishText) throws JsonProcessingException {
    Map<String, String> payload = new HashMap<>();
    payload.put("from", "es");
    payload.put("to", "en");
    payload.put("q", spanishText);
    Response response = RestAssured
        .given()
        .header("Content-Type", "application/json")
        .header("X-RapidAPI-Host", X_RAPID_API_HOST)
        .header("X-RapidAPI-Key", X_RAPID_API_KEY)
        .body(payload)
        .post(RAPID_API_URL);

    ObjectMapper mapper = new ObjectMapper();
    return (mapper.readValue(response.asString(), String[].class))[0];
  }
}
