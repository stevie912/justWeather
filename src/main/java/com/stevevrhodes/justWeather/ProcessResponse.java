package com.stevevrhodes.justWeather;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public class ProcessResponse {
	
	ProcessResponse() {}
	
	public void format(WeatherResponse response) {

		processWind(response);
		
		processPpt(response);
		
		formatDateTime(response);

	}
	
	private void processWind(WeatherResponse response) {
		//convert wind degrees to compass direction
		String[] directions = {"N", "NE", "E", "SE", "S", "SW", "W", "NW"};
		
		for (WeatherResponse.ForecastList forecast : response.getList()) {
			int degrees = forecast.getWind().getDeg();
			String direction = directions[(int)((degrees + 22.5) / 45) % 8];
			forecast.getWind().setDirection(direction);
		}
		
		//convert meters per second to kilometers per hour
		for (WeatherResponse.ForecastList forecast : response.getList()) {
			int speedKph = (int) ((int)forecast.getWind().getSpeed() * 3.6);
			forecast.getWind().setSpeed(speedKph);
		}
	}
	
	private void processPpt(WeatherResponse response) {
		//convert POP to percentage integer
		for (WeatherResponse.ForecastList forecast : response.getList()) {
			int popPercentage = (int) (forecast.getPop() * 100);
			forecast.setPopPercentage(popPercentage);
		}
		
		//combine rain and snow volumes to single variable
		for (WeatherResponse.ForecastList forecast : response.getList()) {
			int rainVolume = (forecast.getRain() != null ? forecast.getRain().getThreeH() : 0);
			int snowVolume = (forecast.getSnow() != null ? forecast.getSnow().getThreeH() : 0);
			forecast.setPptTotal(rainVolume + snowVolume);
		}
	}
	
	public void formatDateTime(WeatherResponse response) {				//***code is autofilled from copilot, not edited yet***
		//convert unix timestamps to human-readable date/time	
		for (WeatherResponse.ForecastList forecast : response.getList()) {
			long unixTime = forecast.getDt();
			Instant instant = Instant.ofEpochSecond(unixTime);
			ZoneId zoneId = ZoneId.systemDefault();
			LocalDateTime localDateTime = LocalDateTime.ofInstant(instant,  zoneId);
			DateTimeFormatter formatter = DateTimeFormatter.ofPattern("E, MMM dd'  -  ' h a", Locale.US);
			forecast.setDtTxt(localDateTime.format(formatter));
		}
		
		
//		//format sunrise and sunset times in city info
//		long sunriseSeconds = response.getCity().getSunrise();
//		java.util.Date sunriseDate = new java.util.Date(sunriseSeconds*1000L); 
//	    java.text.SimpleDateFormat sdfSunrise = new java.text.SimpleDateFormat("HH:mm:ss"); 
//	    sdfSunrise.setTimeZone(java.util.TimeZone.getDefault()); 
//	    String formattedSunrise = sdfSunrise.format(sunriseDate);
//	    response.getCity().setSunriseFormatted(formattedSunrise);
//	    
//	    long sunsetSeconds = response.getCity().getSunset();
//		java.util.Date sunsetDate = new java.util.Date(sunsetSeconds*1000L); 
//	    java.text.SimpleDateFormat sdfSunset = new java.text.SimpleDateFormat("HH:mm:ss"); 
//	    sdfSunset.setTimeZone(java.util.TimeZone.getDefault()); 
//	    String formattedSunset = sdfSunset.format(sunsetDate);
//	    response.getCity().setSunsetFormatted(formattedSunset);
	}


}
