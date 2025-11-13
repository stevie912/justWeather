package com.stevevrhodes.justWeather;

import java.io.IOException;

/*
 * TODO for project:
 * Ver 1:
 * better error handling - at least, one for user faults and one for system faults 
 * more robust city selection...country? can I do 'use location'?
 * split mobile and desktop views
 * add option for length of forecast
 */

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class JustWeatherController {
    private final WeatherApi weatherApi;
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
		
		try {
			request.getWeather(request.getCity(), weatherApi);
		} catch (IOException e) {
//			model.addAttribute("error", "Could not retrieve weather data. Please check the city name and try again.");
			e.printStackTrace();
			return "error";
		}
		
		return "weather";
	}
}
