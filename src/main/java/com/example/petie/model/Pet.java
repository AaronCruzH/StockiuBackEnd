package com.example.petie.model;

import jakarta.persistence.*;

import java.util.Objects;

@Entity
@Table(name = "pet")
public class Pet {


    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long id;

    @Column(name = "name")
    private String name;

    @Column(name = "owner")
    private String owner;

    public String getSpecies() {
        return species;
    }

    public void setSpecies(String species) {
        this.species = species;
    }

    @Column(name = "species")
    private String species;

    @Column(name = "sex")
    private char sex;
    @Column(name = "birth")
    private String birth;

    @Column(name = "death")
    private String death;

    public String getBirth() {
        return birth;
    }

    public void setBirth(String nip) {
        this.birth = nip;
    }

    public char getSex() {
        return sex;
    }

    public void setSex(char sex) {
        this.sex = sex;
    }

    public String getDeath() {
        return death;
    }

    public Pet() {

    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getOwner() {
        return owner;
    }

    public void setOwner(String owner) {
        this.owner = owner;
    }

    public Pet(String name, String death, String owner, String species, char sex, String birth) {
        this.species = species;
        this.owner = owner;
        this.sex = sex;
        this.birth = birth;
        this.death = death;
        this.name=name;

    }


    @Override
    public String toString() {
        return "Pet [id=" + id + ", name=" + name
                + ", Owner=" + owner + ", specie=" + species + "]";
    }
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Pet pet = (Pet) o;
        return Objects.equals(id, pet.id) && Objects.equals(name, pet.name) && Objects.equals(owner, pet.owner)&&Objects.equals(species,pet.species) && Objects.equals(sex, pet.sex);
    }


    @Override
    public int hashCode() {
        return Objects.hash(id, name, owner, species, sex, birth, death, id);
    }

    public void setDeath(String death) {
        this.death = death;
    }
}
