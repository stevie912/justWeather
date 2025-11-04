package com.stevevrhodes.justWeather;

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
	public String weather(Request request, Model model) {
		model.addAttribute("request", request);
		return "weather";
	}
}
