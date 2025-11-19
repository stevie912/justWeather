package com.stevevrhodes.justWeather;
/***
 * class to process and format WeatherResponse data for display
 ***/

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

//import com.stevevrhodes.justWeather.WeatherRecord.Rain;
import com.stevevrhodes.justWeather.WeatherResponse.ForecastList;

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
		
		//replace null amounts with 0
		for (WeatherResponse.ForecastList forecast : response.getList()) {
			if (forecast.getRain() == null) {
				WeatherResponse.Rain rain = new WeatherResponse.Rain();
				rain.setThreeH(0);
				forecast.setRain(rain);
			}
			if (forecast.getSnow() == null) {
				WeatherResponse.Snow snow = new WeatherResponse.Snow();
				snow.setThreeH(0);
				forecast.setSnow(snow);
			}
		}
		
		//combine rain and snow volumes to single variable
		for (WeatherResponse.ForecastList forecast : response.getList()) {
			int rainVolume = (forecast.getRain() != null ? forecast.getRain().getThreeH() : 0);
			int snowVolume = (forecast.getSnow() != null ? forecast.getSnow().getThreeH() : 0);
			forecast.setPptTotal(rainVolume + snowVolume);
		}
	}
	
	public void formatDateTime(WeatherResponse response) {				
		//convert unix timestamps to regular date/time	
		//convert forecast dt
		String pattern = "E, MMM dd'  -  ' h a";
		for (WeatherResponse.ForecastList forecast : response.getList()) {
			forecast.setDtTxt(format(forecast.getDt(), pattern));
		}
		
		//convert sunrise/sunset
		pattern = "h:mm a";
		response.getCity().setSunriseTxt(format(response.getCity().getSunrise(), pattern));
		response.getCity().setSunsetTxt(format(response.getCity().getSunset(), pattern));
	}
	
	private String format(long unixSeconds, String pattern) {
		Instant instant = Instant.ofEpochSecond(unixSeconds);
		ZoneId zoneId = ZoneId.systemDefault();
		LocalDateTime localDateTime = LocalDateTime.ofInstant(instant,  zoneId);
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern(pattern, Locale.US);
		return localDateTime.format(formatter);
	}
}
