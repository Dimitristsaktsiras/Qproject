package project.nationsapi.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "country_languages")
public class CountryLanguage {

    @EmbeddedId
    private CountryLanguageId id;

    @ManyToOne
    @MapsId("countryId")
    @JoinColumn(name = "country_id", nullable = false)
    private Country country;

    @ManyToOne
    @MapsId("languageId")
    @JoinColumn(name = "language_id", nullable = false)
    private Language language;

    @Column(name = "official")
    private Boolean official;

    public CountryLanguage() {}

    public CountryLanguage(CountryLanguageId id, Country country, Language language, Boolean official) {
        this.id = id;
        this.country = country;
        this.language = language;
        this.official = official;
    }

    public CountryLanguageId getId() {
        return id;
    }

    public void setId(CountryLanguageId id) {
        this.id = id;
    }

    public Country getCountry() {
        return country;
    }

    public void setCountry(Country country) {
        this.country = country;
    }

    public Language getLanguage() {
        return language;
    }

    public void setLanguage(Language language) {
        this.language = language;
    }

    public Boolean getOfficial() {
        return official;
    }

    public void setOfficial(Boolean official) {
        this.official = official;
    }
}
