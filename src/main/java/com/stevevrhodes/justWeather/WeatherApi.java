package com.stevevrhodes.justWeather;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.URL;
import java.net.URLEncoder;
import java.net.HttpURLConnection;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;

public class WeatherApi {
	
	@Value("${WEATHER_apiKey}") 
	private static final String BASE_URL = "https://api.openweathermap.org/data/2.5/forecast";
	
	public ArrayList<String> getForecast(String city) throws IOException {
		String apiUrl = BASE_URL + "?q=" + URLEncoder.encode(city, StandardCharsets.UTF_8.toString()) + "&appid=" + apiKey + "&units=metric";
		URL url = new URL(apiUrl);
		HttpURLConnection connection = (HttpURLConnection) url.openConnection();
		connection.setRequestMethod("GET");
		
		BufferedReader reader = new BufferedReader(new InputStreamReader(connection.getInputStream()));
		
		StringBuilder response = new StringBuilder();
		String line;
		
		ArrayList<String> lines = new ArrayList<>();
		
		while ((line = reader.readLine()) != null) {
			lines.add(line);
		}
		
		reader.close();
		
		return lines;
		
	}
	
//	public String getForecast(String city) throws IOException {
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
//		while ((line = reader.readLine()) != null) {
//			response.append(line);
//		}
//		
//		reader.close();
//		
//		return response.toString();
//		
//	}
	
}
