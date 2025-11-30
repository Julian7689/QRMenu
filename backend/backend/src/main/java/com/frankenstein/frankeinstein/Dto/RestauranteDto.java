package com.frankenstein.frankeinstein.Dto;

import com.frankenstein.frankeinstein.entity.Usuario;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RestauranteDto {
    private long id;
    private String nombre;
    private String telefono;
    private String email;
    private String logoUrl;
    private Date fechaCreacion;
    private Boolean estado;
    private String direccion;
}
