package com.alquileres.alquileres.entidades;

import java.util.List;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;

@Entity
public class usuarioenty {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    @Column(name = "id_usuario")
    private int idUsuario;
    
    @Column(name = "nom_usuario")
    private String nomUsuario;
    
    private String documento;
    private String correo;
    private String password;
    private String telefono;

    @ManyToOne
    @JoinColumn(name = "cargo")  // Nombre de la columna FK en la BD
    private CargoEntity cargo; //entidad y mobre de referencia

    @OneToMany(mappedBy = "usuario", cascade = CascadeType.ALL)
    private List<alquilerenty> alquiler;

    public usuarioenty() {
    }

    public int getId() {
        return idUsuario;
    }

    public void setId(int id) {
        this.idUsuario = id;
    }

    public String getNomUsuario() {
        return nomUsuario;
    }

    public void setNomUsuario(String nomUsuario) {
        this.nomUsuario = nomUsuario;
    }

    public String getDocumento() {
        return documento;
    }

    public void setDocumento(String documento) {
        this.documento = documento;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public CargoEntity getCargo() {
        return cargo;
    }

    public void setCargo(CargoEntity cargo) {
        this.cargo = cargo;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public List<alquilerenty> getAlquiler() {
        return alquiler;
    }

    public void setAlquiler(List<alquilerenty> alquiler) {
        this.alquiler = alquiler;
    }







}
