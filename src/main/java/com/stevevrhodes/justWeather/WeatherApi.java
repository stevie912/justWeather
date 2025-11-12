package com.stevevrhodes.justWeather;
/***
 * Class to handle API requests to OpenWeatherMap and deserialize JSON response, returning WeatherResponse object
 ***/

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.URL;
import java.net.URLEncoder;
import java.net.HttpURLConnection;
import java.nio.charset.StandardCharsets;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class WeatherApi {
	
	@Value("${WEATHER_apiKey}") 
	private static final String BASE_URL = "https://api.openweathermap.org/data/2.5/forecast";
	private String jsonString;
	
	public WeatherResponse getForecast(String city) throws IOException {
		String apiUrl = BASE_URL + "?q=" + URLEncoder.encode(city, StandardCharsets.UTF_8.toString()) + "&appid=" + apiKey + "&units=metric";
		URL url = new URL(apiUrl);
		HttpURLConnection connection = (HttpURLConnection) url.openConnection();
		connection.setRequestMethod("GET");
		
		BufferedReader reader = new BufferedReader(new InputStreamReader(connection.getInputStream()));
		
		StringBuilder response = new StringBuilder();
		String line;
		
		while ((line = reader.readLine()) != null) {
			response.append(line);
		}
		
		reader.close();
		
		jsonString = response.toString();
		
		return deserializeJson(jsonString);
		
	}	
	
	private WeatherResponse deserializeJson(String jsonResponse) throws JsonMappingException, JsonProcessingException {
		ObjectMapper objectMapper = new ObjectMapper();
		WeatherResponse weatherResponse = objectMapper.readValue(jsonResponse, WeatherResponse.class);
		return weatherResponse;
	}
	
//	public WeatherRecord deserializeJsonRecord() throws JsonMappingException, JsonProcessingException {
//		ObjectMapper objectMapper = new ObjectMapper();
//		WeatherRecord weatherRecord = objectMapper.readValue(jsonString, WeatherRecord.class);
//		return weatherRecord;
//	}
	


	
}
