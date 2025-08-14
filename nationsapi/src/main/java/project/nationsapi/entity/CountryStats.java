package project.nationsapi.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "country_stats")
public class CountryStats {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @ManyToOne
    @JoinColumn(name = "country_id", nullable = false)
    private Country country;

    @Column(name = "year")
    private Integer year;

    @Column(name = "population")
    private Long population;

    @Column(name = "gdp")
    private Double gdp;

    public CountryStats() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Country getCountry() { return country; }
    public void setCountry(Country country) { this.country = country; }

    public Integer getYear() { return year; }
    public void setYear(Integer year) { this.year = year; }

    public Long getPopulation() { return population; }
    public void setPopulation(Long population) { this.population = population; }

    public Double getGdp() { return gdp; }
    public void setGdp(Double gdp) { this.gdp = gdp; }
}
