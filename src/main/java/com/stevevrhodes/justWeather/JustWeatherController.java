package com.stevevrhodes.justWeather;


/*
 * TODO for project:
 * Ver 1:
 * more robust city selection...country? can I do 'use location'?
 * split mobile and desktop views
 * add option for length of forecast
 */
import java.util.List;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class JustWeatherController {
    private final WeatherApi weatherApi;
    private Boolean custom = false;
    // Constructor injection
    public JustWeatherController(WeatherApi weatherApi) {
        this.weatherApi = weatherApi;
    }
    
	@GetMapping("/")
	public String index(Model model) {
		model.addAttribute("request", new Request());
		return "index";
	}	
	
	@PostMapping("/weather")
	public String weather(Request request, Model model) {
		model.addAttribute("request", request);
		//get weather forecast for selected location
		try {
			request.getWeather(request.getCity(), weatherApi);
		} catch (FileNotFoundException e) {
			e.printStackTrace();
			return "errorUser";
		} catch (IOException e) {
			e.printStackTrace();
			return "errorSys";
		}
		//determine if user chose a custom forecast, if not return a default forecast
		for (Integer checked : request.getCustomForecast().values()) {
			if (checked != null) {
				custom = true;
			}
		}
		
		if (custom) { 
			//create custom forecast
			List<Map<String, Object>> selectedData = new ArrayList<>();
			for (WeatherResponse.ForecastList forecast : request.getWeatherResponse().getList()) {
				Map<String, Object> forecastData = new HashMap<>();
				for(Map.Entry<String, Integer> entry : request.getCustomForecast().entrySet()) {
					if (entry.getValue() != null) {
						String field = entry.getKey();
						Object value = getFieldValue(forecast, field);
						forecastData.put(field, value);
					}
				}
				selectedData.add(forecastData);
			}
			model.addAttribute("selectedData", selectedData);
			return "custom";
		}
		
		return "weather";
	}
	
	private Object getFieldValue(WeatherResponse.ForecastList forecast, String field) {
		switch(field) {
		case "temperature":
			return forecast.getMain().getTemp();
		case "feelsLike":
			return forecast.getMain().getFeelsLike();
		case "pressure":
			return forecast.getMain().getPressure();
		case "humidity":
			return forecast.getMain().getHumidity();
		case "clouds":
			return forecast.getClouds();
		case "visiblity":
			return forecast.getVisibility();
		case "windSpeed":
			return forecast.getWind().getSpeed();
		case "windDirection":
			return forecast.getWind().getDirection();
		case"windGust":
			return forecast.getWind().getGust();
		case "pop":
			return forecast.getPopPercentage();
		case "rainAmount":
			return forecast.getRain().getThreeH();
		case "snowAmount":
			return forecast.getSnow().getThreeH();
		}
		return "n/a";
	}
}
