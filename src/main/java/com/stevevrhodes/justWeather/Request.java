package com.stevevrhodes.justWeather;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class Request{
	private String city;
	private String country;
	private WeatherResponse weatherResponse;
	private Map<String, Integer> customForecast = new HashMap<>();

	public Request() {}
	
	public void getWeather(String city, WeatherApi api) throws IOException {
		weatherResponse = api.getForecast(city);
		ProcessResponse processResponse = new ProcessResponse();
		processResponse.format(weatherResponse);
	}

	//getters and setters
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	
	public String getCountry() {
		return country;
	}
	public void setCountry(String country) {
		this.country = country;
	}

	public WeatherResponse getWeatherResponse() {
		return weatherResponse;
	}
	public void setWeatherResponse(WeatherResponse weatherResponse) {
		this.weatherResponse = weatherResponse;
	}
	
	public Map<String, Integer> getCustomForecast() {
		return customForecast;
	}
	
	public void setCustomForecast(Map<String, Integer> customForecast) {
	    this.customForecast = customForecast;
	}

}
