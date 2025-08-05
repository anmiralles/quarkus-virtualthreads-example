package me.amiralles.virtualthreads.entity;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;

@Entity
public class Application extends PanacheEntity {
    @Column
    public String name;

    @Column
    public String surname;

    @Column(length = 10)
    public String personalId;

    @Column(length = 10)
    public String country;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    public ApplicationStatus status;

    public Application() {
    }

    public Application(String name,
                       String surname,
                       String personalId,
                       String country,
                       ApplicationStatus status) {
        this.name = name;
        this.surname = surname;
        this.personalId = personalId;
        this.country = country;
        this.status = status;
    }

    @Override
    public String toString() {
        return "Application{" +
                "name='" + name + '\'' +
                ", surname='" + surname + '\'' +
                ", personalId='" + personalId + '\'' +
                ", country='" + country + '\'' +
                ", status=" + status +
                '}';
    }
}
