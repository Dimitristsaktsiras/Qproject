package project.nationsapi.dto;

public class LanguageDTO {
    private String name;
    private Boolean official;

    public LanguageDTO() {}

    public LanguageDTO(String name, Boolean official) {
        this.name = name;
        this.official = official;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Boolean getOfficial() {
        return official;
    }

    public void setOfficial(Boolean official) {
        this.official = official;
    }
}
