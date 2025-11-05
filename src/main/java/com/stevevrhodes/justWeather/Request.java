package com.stevevrhodes.justWeather;

import java.io.IOException;
import java.sql.Date;
import java.time.LocalDate;
import java.time.chrono.ChronoLocalDate;

import com.fasterxml.jackson.databind.JsonNode;

public class Request{

	private String city;
	private String date = LocalDate.now().toString();
	private WeatherObject weatherObject;
	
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
	
	public WeatherObject getWeatherObject() {
		return weatherObject;
	}
	public void setWeatherObject(WeatherObject weatherObject) {
		this.weatherObject = weatherObject;
	}
	
	public void getWeather(String city) throws IOException {
		WeatherApi api = new WeatherApi();
		weatherObject = api.getForecast(city);
			
	}
}
