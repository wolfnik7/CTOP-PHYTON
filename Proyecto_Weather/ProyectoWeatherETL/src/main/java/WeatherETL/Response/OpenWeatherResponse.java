package WeatherETL.Response;

public class OpenWeatherResponse {
    private String name;
    private Sys sys;
    private Main main;
    private Weather[] weather;
    private Wind wind;
    private long dt;

    // Getters y Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Sys getSys() { return sys; }
    public void setSys(Sys sys) { this.sys = sys; }

    public Main getMain() { return main; }
    public void setMain(Main main) { this.main = main; }

    public Weather[] getWeather() { return weather; }
    public void setWeather(Weather[] weather) { this.weather = weather; }

    public Wind getWind() { return wind; }
    public void setWind(Wind wind) { this.wind = wind; }

    public long getDt() { return dt; }
    public void setDt(long dt) { this.dt = dt; }

    public static class Sys {
        private String country;

        public String getCountry() { return country; }
        public void setCountry(String country) { this.country = country; }
    }

    public static class Main {
        private double temp;
        private double humidity;
        private double pressure;

        public double getTemp() { return temp; }
        public void setTemp(double temp) { this.temp = temp; }

        public double getHumidity() { return humidity; }
        public void setHumidity(double humidity) { this.humidity = humidity; }

        public double getPressure() { return pressure; }
        public void setPressure(double pressure) { this.pressure = pressure; }
    }

    public static class Weather {
        private String main;
        private String description;

        public String getMain() { return main; }
        public void setMain(String main) { this.main = main; }

        public String getDescription() { return description; }
        public void setDescription(String description) { this.description = description; }
    }

    public static class Wind {
        private double speed;

        public double getSpeed() { return speed; }
        public void setSpeed(double speed) { this.speed = speed; }
    }
}