package com.stevevrhodes.justWeather;

import java.text.SimpleDateFormat;
import java.util.Date;

import org.json.JSONArray;
import org.json.JSONObject;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

public class WeatherParser {
	
	public void parseAndPrint(String jsonResponse, String city, String userDate) {
		JSONObject jsonObject = new JSONObject(jsonResponse);

		if (jsonObject.getInt("cod") == 200) {
			System.out.println("Weather forecast for " + city + ": ");
			JSONArray forecasts = jsonObject.getJSONArray("list");
			for (int i =0; i < forecasts.length(); i++) {
				JSONObject forecast = forecasts.getJSONObject(i);
				long timestamp  = forecast.getLong("dt");
				String date = new SimpleDateFormat("yyyy-MM-dd").format(new Date(timestamp * 1000));
				String printDate = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date(timestamp * 1000));
				if (date.equals(userDate) || userDate.equals("na")) {
					double temp = forecast.getJSONObject("main").getDouble("temp");
					int humidity = forecast.getJSONObject("main").getInt("humidity");
					String description = forecast.getJSONArray("weather").getJSONObject(0).getString("description");

					System.out.println(printDate + ": " + temp + "C, humidity " + humidity + "%, " + description);
				}
			}
		} else {
			System.out.println("Error parsing JSON");
		}
	}
	
	public JsonNode parseAndReturn(String jsonResponse) throws JsonMappingException, JsonProcessingException {
		ObjectMapper objectMapper = new ObjectMapper();
		JsonNode rootNode = objectMapper.readTree(jsonResponse);
		return rootNode;
		
	}
	

}

