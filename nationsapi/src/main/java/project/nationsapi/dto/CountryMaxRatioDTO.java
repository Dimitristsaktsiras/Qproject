package project.nationsapi.dto;

public class CountryMaxRatioDTO {
    private String name;
    private String countryCode3;
    private Integer year;
    private Long population;
    private Double gdp;

    public CountryMaxRatioDTO() {}

    public CountryMaxRatioDTO(String name, String countryCode3, Integer year, Long population, Double gdp) {
        this.name = name;
        this.countryCode3 = countryCode3;
        this.year = year;
        this.population = population;
        this.gdp = gdp;
    }

    public String getName() { return name; }
    public String getCountryCode3() { return countryCode3; }
    public Integer getYear() { return year; }
    public Long getPopulation() { return population; }
    public Double getGdp() { return gdp; }

    public void setName(String name) { this.name = name; }
    public void setCountryCode3(String countryCode3) { this.countryCode3 = countryCode3; }
    public void setYear(Integer year) { this.year = year; }
    public void setPopulation(Long population) { this.population = population; }
    public void setGdp(Double gdp) { this.gdp = gdp; }
}
