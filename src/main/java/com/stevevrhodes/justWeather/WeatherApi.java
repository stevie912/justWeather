package com.stevevrhodes.justWeather;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.URL;
import java.net.URLEncoder;
import java.net.HttpURLConnection;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

import org.json.JSONArray;
import org.json.JSONObject;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

public class WeatherApi {
	
	@Value("${WEATHER_apiKey}") 
	private static final String BASE_URL = "https://api.openweathermap.org/data/2.5/forecast";
	
	public String getForecast(String city) throws IOException {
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
		
		return response.toString();
		
	}	
	
	public WeatherObject deserializeJson(String jsonResponse) throws JsonMappingException, JsonProcessingException {
		ObjectMapper objectMapper = new ObjectMapper();
		WeatherObject weatherObject = objectMapper.readValue(jsonResponse, WeatherObject.class);
		return weatherObject;
	}
	
	
//	public JsonNode parseAndReturn(String jsonResponse) throws JsonMappingException, JsonProcessingException {
//		ObjectMapper objectMapper = new ObjectMapper();
//		JsonNode rootNode = objectMapper.readTree(jsonResponse);
//		return rootNode;
//		
//	}
	
//	public void parseToObject(String jsonResponse) {
//		JSONObject jsonObject = new JSONObject(jsonResponse);
//
//		if (jsonObject.getInt("cod") == 200) {
//			JSONArray forecasts = jsonObject.getJSONArray("list");
//			for (int i =0; i < forecasts.length(); i++) {
//				JSONObject forecast = forecasts.getJSONObject(i);
//				long timestamp  = forecast.getLong("dt");
//				String date = new SimpleDateFormat("yyyy-MM-dd").format(new Date(timestamp * 1000));
//				String printDate = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date(timestamp * 1000));
//				if (date.equals(userDate) || userDate.equals("na")) {
//					double temp = forecast.getJSONObject("main").getDouble("temp");
//					int humidity = forecast.getJSONObject("main").getInt("humidity");
//					String description = forecast.getJSONArray("weather").getJSONObject(0).getString("description");
//
//					System.out.println(printDate + ": " + temp + "C, humidity " + humidity + "%, " + description);
//				}
//			}
//		} else {
//			System.out.println("Error parsing JSON");
//		}
//	}
//	
	
	
//	public ArrayList<String> getForecast(String city) throws IOException {
//		String apiUrl = BASE_URL + "?q=" + URLEncoder.encode(city, StandardCharsets.UTF_8.toString()) + "&appid=" + apiKey + "&units=metric";
//		URL url = new URL(apiUrl);
//		HttpURLConnection connection = (HttpURLConnection) url.openConnection();
//		connection.setRequestMethod("GET");
//		
//		BufferedReader reader = new BufferedReader(new InputStreamReader(connection.getInputStream()));
//		
//		StringBuilder response = new StringBuilder();
//		String line;
//		
//		ArrayList<String> lines = new ArrayList<>();
//		
//		while ((line = reader.readLine()) != null) {
//			lines.add(line);
//		}
//		
//		reader.close();
//		
//		return lines;
//		
//	}
	

	
}
