package com.example.petie.model;

import jakarta.persistence.*;

@Entity
@Table(name = "Usuario")
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long id_usuario;

    @Column(name = "nombre")
    private String nombre;

    @Column(name = "a_paterno")
    private String a_paterno;

    @Column(name = "matricula")
    private String matricula;

    @Column(name = "a_materno")
    private String a_materno;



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
        return "Usuario [id=" + id_usuario + ", nombre=" + nombre
                + ", aPaterno=" + a_paterno + ", aMaterno=" + a_materno + "]";
    }


}
