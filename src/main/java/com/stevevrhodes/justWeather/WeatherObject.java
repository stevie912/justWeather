package com.stevevrhodes.justWeather;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public record WeatherObject(
	    String cod,
	    int message,
	    int cnt,
	    List<ForecastList> list,
	    City city 
	) {
	    public record ForecastList(
	        long dt,
	        Main main,
	        @JsonProperty("dt_txt") String dtTxt,
	        List<Weather> weather,
	        Clouds clouds,
	        Wind wind,
	        long visibility,
	        double pop,
	        Rain rain,
	        Snow snow,
	        Sys sys
	    ) {}
	    
	    public record Main(
	        double temp,
	        @JsonProperty("feels_like") double feelsLike,
	        @JsonProperty("temp_min") double tempMin,
	        @JsonProperty("temp_max") double tempMax,
	        int pressure,
	        @JsonProperty("sea_level") int seaLevel,
	        @JsonProperty("grnd_level") int grndLevel,
	        int humidity,
	        @JsonProperty("temp_kf") double tempKf
	    ) {}
	    
	    public record Weather(
	        int id,
	        String main,
	        String description,
	        String icon
	    ) {}
	    
	    public record Clouds(
	        int all
	    ) {}
	    
	    public record Wind(
	        double speed,
	        int deg,
	        String direction,
	        double gust
	    ) {}
	    
	    public record Rain(
	        @JsonProperty("3h") double threeH
	    ) {}
	    
	    public record Snow(
	        @JsonProperty("3h") double threeH
	    ) {}
	    public record Sys(
	        String pod
	    ) {}
	    
	    public record City(
	        long id,
	        String name,
	        Coord coord,
	        String country,
	        long population,
	        long timezone,
	        long sunrise,
	        long sunset
	    ) {}
	    
	    public record Coord(
	        double lat,
	        double lon
	    ) {}
	}
