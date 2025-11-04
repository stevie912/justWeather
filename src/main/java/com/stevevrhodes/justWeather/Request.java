package com.stevevrhodes.justWeather;

import java.io.IOException;
import java.sql.Date;
import java.time.LocalDate;
import java.time.chrono.ChronoLocalDate;
import java.util.ArrayList;

public class Request{

	private String city;
	private String date = LocalDate.now().toString();
	private ArrayList<String> response;
	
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
	
	public ArrayList<String> getResponse() {
		return response;
	}
	public void setResponse(ArrayList<String> response) {
		this.response = response;
	}
	
	public void getWeather(String city) throws IOException {
		WeatherApi api = new WeatherApi();
		response = api.getForecast(city);
//		response = "the weather!";

//		System.out.println(forecastString);
//		WeatherParser parser = new WeatherParser();
//		parser.parseAndPrint(response, city, date);
		
		
	}
}
