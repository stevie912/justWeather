package com.stevevrhodes.justWeather;

import java.io.IOException;
import java.sql.Date;
import java.time.LocalDate;
import java.time.chrono.ChronoLocalDate;

import com.fasterxml.jackson.databind.JsonNode;

public class Request{

	private String city;
	private String date = LocalDate.now().toString();
	private String response;
	private JsonNode forecastNode;
	public String forecastString;
	
	public Request() {}
	
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	
	public String getDate() {
		return date;
	}
	public void setDate(String date) {
		this.date = date;
	}
	
	public String getResponse() {
		return response;
	}
	public void setResponse(String response) {
		this.response = response;
	}
	
	public void getWeather(String city) throws IOException {
		WeatherApi api = new WeatherApi();
		response = api.getForecast(city);
		forecastNode = api.parseAndReturn(response);
		forecastString = forecastNode.get("list.main").toString();
		
//		response = "the weather!";

//		System.out.println(forecastString);
//		WeatherParser parser = new WeatherParser();
//		parser.parseAndPrint(response, city, date);
		
		
	}
}
