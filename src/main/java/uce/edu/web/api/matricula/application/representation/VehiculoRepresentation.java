package uce.edu.web.api.matricula.application.representation;

import java.time.LocalDateTime;


public class VehiculoRepresentation {

    public Integer id;
    public String marca;
    public String modelo;
    public String chasis;
    public LocalDateTime fechaMatricula;
    public LocalDateTime fechaFabricacion;
    public Integer getId() {
        return id;
    }
    public void setId(Integer id) {
        this.id = id;
    }
    public String getMarca() {
        return marca;
    }
    public void setMarca(String marca) {
        this.marca = marca;
    }
    public String getModelo() {
        return modelo;
    }
    public void setModelo(String modelo) {
        this.modelo = modelo;
    }
    public String getChasis() {
        return chasis;
    }
    public void setChasis(String chasis) {
        this.chasis = chasis;
    }
    public LocalDateTime getFechaMatricula() {
        return fechaMatricula;
    }
    public void setFechaMatricula(LocalDateTime fechaMatricula) {
        this.fechaMatricula = fechaMatricula;
    }
    public LocalDateTime getFechaFabricacion() {
        return fechaFabricacion;
    }
    public void setFechaFabricacion(LocalDateTime fechaFabricacion) {
        this.fechaFabricacion = fechaFabricacion;
    }

    


}
