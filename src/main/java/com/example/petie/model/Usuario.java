package com.example.petie.model;

import jakarta.persistence.*;

import java.util.Objects;

@Entity
@Table(name = "Usuario")
public class Usuario {


    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long id;

    @Column(name = "nombre")
    private String nombre;

    @Column(name = "a_paterno")
    private String a_paterno;

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    @Column(name = "matricula")
    private String matricula;

    @Column(name = "a_materno")
    private String a_materno;

    public String getNip() {
        return nip;
    }

    public void setNip(String nip) {
        this.nip = nip;
    }

    @Column(name = "nip")
    private String nip;

    public String getEmail() {
        return email;
    }

    @Column(name = "email")
    private String email;

    public Usuario() {

    }


    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getA_paterno() {
        return a_paterno;
    }

    public void setA_paterno(String a_paterno) {
        this.a_paterno = a_paterno;
    }

    public Usuario(String a_paterno, String a_materno, String matricula) {
        this.a_materno = a_materno;
        this.a_paterno = a_paterno;
        this.matricula = matricula;

    }


    @Override
    public String toString() {
        return "Usuario [id=" + id + ", nombre=" + nombre
                + ", aPaterno=" + a_paterno + ", aMaterno=" + a_materno + "]";
    }
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Usuario usuario = (Usuario) o;
        return Objects.equals(id, usuario.id) && Objects.equals(nombre, usuario.nombre) && Objects.equals(a_paterno, usuario.a_paterno) && Objects.equals(matricula, usuario.matricula);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, a_paterno, a_materno, matricula,nip, email);
    }


    public void setEmail(String email) {
        this.email = email;
    }
}
