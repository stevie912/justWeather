package com.stevevrhodes.justWeather;

import java.io.IOException;
import java.sql.Date;
import java.time.LocalDate;
import java.time.chrono.ChronoLocalDate;

import com.fasterxml.jackson.databind.JsonNode;

public class Request{
	private String city;
	private WeatherResponse weatherResponse;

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
	
	public WeatherResponse getWeatherResponse() {
		return weatherResponse;
	}
	public void setWeatherResponse(WeatherResponse weatherResponse) {
		this.weatherResponse = weatherResponse;
	}

}
