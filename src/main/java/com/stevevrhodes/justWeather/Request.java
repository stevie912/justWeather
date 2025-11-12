package com.stevevrhodes.justWeather;

import java.io.IOException;
import java.sql.Date;
import java.time.LocalDate;
import java.time.chrono.ChronoLocalDate;

import com.fasterxml.jackson.databind.JsonNode;

public class Request{

	private String city;
	private String date = LocalDate.now().toString();
	private WeatherResponse weatherResponse;
	private String sunrise;
	private String sunset;

	
	public Request() {}
	
		
	public void getWeather(String city) throws IOException {
		WeatherApi api = new WeatherApi();
		weatherResponse = api.getForecast(city);
		
		ProcessResponse processResponse = new ProcessResponse();
		processResponse.format(weatherResponse);
		
		sunrise = formatUnixTime(weatherResponse.getCity().getSunrise());
		sunset = formatUnixTime(weatherResponse.getCity().getSunset());
			
	}
	
	private String formatUnixTime(long unixSeconds) {
		java.util.Date date = new java.util.Date(unixSeconds*1000L); 
	    java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("HH:mm:ss"); 
	    sdf.setTimeZone(java.util.TimeZone.getDefault()); 
	    String formattedTime = sdf.format(date);
	    return formattedTime;
	}
	
	
	//get/set methods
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
	
	public WeatherResponse getWeatherResponse() {
		return weatherResponse;
	}
	public void setWeatherResponse(WeatherResponse weatherResponse) {
		this.weatherResponse = weatherResponse;
	}
	
	public String getSunrise() {
		return sunrise;
	}
	public void setSunrise(String sunrise) {
		this.sunrise = sunrise;
	}
	public String getSunset() {
		return sunset;
	}
	public void setSunset(String sunset) {
		this.sunset = sunset;
	}

}
