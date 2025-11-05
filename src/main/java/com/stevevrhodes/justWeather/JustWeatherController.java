package com.stevevrhodes.justWeather;

import java.io.IOException;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class JustWeatherController {
	
	@GetMapping("/")
	public String index(Model model) {
		model.addAttribute("request", new Request());
		return "index";
	}	
	
	@PostMapping("/weather")
	public String weather(Request request, Model model) throws IOException {
		model.addAttribute("request", request);
		
		try {
			request.getWeather(request.getCity());
		} catch (IOException e) {
//			model.addAttribute("error", "Could not retrieve weather data. Please check the city name and try again.");
			e.printStackTrace();
			return "error";
		}
		
//		request.getWeather(request.getCity());
		return "weather";
	}
}
