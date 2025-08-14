package project.nationsapi.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "languages")
public class Language {

    @Id
    @Column(name = "language_id")
    private Integer id;

    @Column(name = "language")
    private String name;

    public Language() {}

    public Language(Integer id, String name) {
        this.id = id;
        this.name = name;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
