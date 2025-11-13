package com.stevevrhodes.justWeather;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

public class WeatherResponse {
    private String cod;
    private int message;
    private int cnt;
    private List<ForecastList> list;
    private City city;

    // No-arg constructor
    public WeatherResponse() {}

    // Getters and Setters
    public String getCod() { return cod; }
    public void setCod(String cod) { this.cod = cod; }

    public int getMessage() { return message; }
    public void setMessage(int message) { this.message = message; }

    public int getCnt() { return cnt; }
    public void setCnt(int cnt) { this.cnt = cnt; }

    public List<ForecastList> getList() { return list; }
    public void setList(List<ForecastList> list) { this.list = list; }

    public City getCity() { return city; }
    public void setCity(City city) { this.city = city; }

    // Nested class: ForecastList
    public static class ForecastList {
        private long dt;
        private Main main;
        @JsonProperty("dt_txt")
        private String dtTxt;
        private List<Weather> weather;
        private Clouds clouds;
        private Wind wind;
        private long visibility;
        private double pop;
        private int popPercentage;
        private Rain rain;
        private Snow snow;
        private int pptTotal;
        private Sys sys;

        public ForecastList() {}

        public long getDt() { return dt; }
        public void setDt(long dt) { this.dt = dt; }

        public Main getMain() { return main; }
        public void setMain(Main main) { this.main = main; }

        public String getDtTxt() { return dtTxt; }
        public void setDtTxt(String dtTxt) { this.dtTxt = dtTxt; }

        public List<Weather> getWeather() { return weather; }
        public void setWeather(List<Weather> weather) { this.weather = weather; }

        public Clouds getClouds() { return clouds; }
        public void setClouds(Clouds clouds) { this.clouds = clouds; }

        public Wind getWind() { return wind; }
        public void setWind(Wind wind) { this.wind = wind; }

        public long getVisibility() { return visibility; }
        public void setVisibility(long visibility) { this.visibility = visibility; }

        public double getPop() { return pop; }
        public void setPop(double pop) { this.pop = pop; }
        
		public int getPopPercentage() { return popPercentage; }
		public void setPopPercentage(int popPercentage) { this.popPercentage = popPercentage; }
		
        public Rain getRain() { return rain; }
        public void setRain(Rain rain) { this.rain = rain; }

        public Snow getSnow() { return snow; }
        public void setSnow(Snow snow) { this.snow = snow; }
        
        public int getPptTotal() { return pptTotal; }
        public void setPptTotal(int pptTotal) { this.pptTotal = pptTotal; }
        
//        public PptTotal getPptTotal() {return pptTotal; }
//        public void setPptTotal(PptTotal pptTotal) { this.pptTotal = pptTotal; }

        public Sys getSys() { return sys; }
        public void setSys(Sys sys) { this.sys = sys; }
    }

    // Nested class: Main
    public static class Main {
        private int temp;
        @JsonProperty("feels_like")
        private int feelsLike;
        @JsonProperty("temp_min")
        private double tempMin;
        @JsonProperty("temp_max")
        private double tempMax;
        private int pressure;
        @JsonProperty("sea_level")
        private int seaLevel;
        @JsonProperty("grnd_level")
        private int grndLevel;
        private int humidity;
        @JsonProperty("temp_kf")
        private double tempKf;

        public Main() {}

        public int getTemp() { return temp; }
        public void setTemp(int temp) { this.temp = temp; }

        public int getFeelsLike() { return feelsLike; }
        public void setFeelsLike(int feelsLike) { this.feelsLike = feelsLike; }

        public double getTempMin() { return tempMin; }
        public void setTempMin(double tempMin) { this.tempMin = tempMin; }

        public double getTempMax() { return tempMax; }
        public void setTempMax(double tempMax) { this.tempMax = tempMax; }

        public int getPressure() { return pressure; }
        public void setPressure(int pressure) { this.pressure = pressure; }

        public int getSeaLevel() { return seaLevel; }
        public void setSeaLevel(int seaLevel) { this.seaLevel = seaLevel; }

        public int getGrndLevel() { return grndLevel; }
        public void setGrndLevel(int grndLevel) { this.grndLevel = grndLevel; }

        public int getHumidity() { return humidity; }
        public void setHumidity(int humidity) { this.humidity = humidity; }

        public double getTempKf() { return tempKf; }
        public void setTempKf(double tempKf) { this.tempKf = tempKf; }
    }

    // Nested class: Weather
    public static class Weather {
        private int id;
        private String main;
        private String description;
        private String icon;

        public Weather() {}

        public int getId() { return id; }
        public void setId(int id) { this.id = id; }

        public String getMain() { return main; }
        public void setMain(String main) { this.main = main; }

        public String getDescription() { return description; }
        public void setDescription(String description) { this.description = description; }

        public String getIcon() { return icon; }
        public void setIcon(String icon) { this.icon = icon; }
    }

    // Nested class: Clouds
    public static class Clouds {
        private int all;

        public Clouds() {}

        public int getAll() { return all; }
        public void setAll(int all) { this.all = all; }
    }

    // Nested class: Wind
    public static class Wind {
        private int speed;
        private int deg;
        private String direction;
        private int gust;

        public Wind() {}

        public int getSpeed() { return speed; }
        public void setSpeed(int speed) { this.speed = speed; }

        public int getDeg() { return deg; }
        public void setDeg(int deg) { this.deg = deg; }

        public String getDirection() { return direction; }
        public void setDirection(String direction) { this.direction = direction; }

        public int getGust() { return gust; }
        public void setGust(int gust) { this.gust = gust; }
    }

    // Nested class: Rain
    public static class Rain {
        @JsonProperty("3h")
        private int threeH;

        public Rain() {}

        public int getThreeH() { return threeH; }
        public void setThreeH(int threeH) { this.threeH = threeH; }
    }

    // Nested class: Snow
    public static class Snow {
        @JsonProperty("3h")
        private int threeH;

        public Snow() {}

        public int getThreeH() { return threeH; }
        public void setThreeH(int threeH) { this.threeH = threeH; }
    }

    // Nested class: Sys
    public static class Sys {
        private String pod;

        public Sys() {}

        public String getPod() { return pod; }
        public void setPod(String pod) { this.pod = pod; }
    }

    // Nested class: City
    public static class City {
        private long id;
        private String name;
        private Coord coord;
        private String country;
        private long population;
        private long timezone;
        private long sunrise;
        private String sunriseTxt;
        private long sunset;
        private String sunsetTxt;

        public City() {}

        public long getId() { return id; }
        public void setId(long id) { this.id = id; }

        public String getName() { return name; }
        public void setName(String name) { this.name = name; }

        public Coord getCoord() { return coord; }
        public void setCoord(Coord coord) { this.coord = coord; }

        public String getCountry() { return country; }
        public void setCountry(String country) { this.country = country; }

        public long getPopulation() { return population; }
        public void setPopulation(long population) { this.population = population; }

        public long getTimezone() { return timezone; }
        public void setTimezone(long timezone) { this.timezone = timezone; }

        public long getSunrise() { return sunrise; }
        public void setSunrise(long sunrise) { this.sunrise = sunrise; }
        
        public String getSunriseTxt() { return sunriseTxt; }
        public void setSunriseTxt(String sunriseTxt) { this.sunriseTxt = sunriseTxt; }

        public long getSunset() { return sunset; }
        public void setSunset(long sunset) { this.sunset = sunset; }
        
        public String getSunsetTxt() { return sunsetTxt; }
        public void setSunsetTxt(String sunsetTxt) { this.sunsetTxt = sunsetTxt; }
    }

    // Nested class: Coord
    public static class Coord {
        private double lat;
        private double lon;

        public Coord() {}

        public double getLat() { return lat; }
        public void setLat(double lat) { this.lat = lat; }

        public double getLon() { return lon; }
        public void setLon(double lon) { this.lon = lon; }
    }
}



