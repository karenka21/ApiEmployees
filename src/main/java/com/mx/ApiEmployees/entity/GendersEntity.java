package com.mx.ApiEmployees.entity;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Data;


@Entity
@Table(name = "GENEROS")
@Data
public class GendersEntity {
	@Id
	@Column(name = "ID_GENERO")
	private Integer idGenero;
	
	@Column(name = "NOMBRE")
	private String nombre;
	
	@OneToMany(mappedBy = "genero", cascade = CascadeType.ALL)
	@JsonIgnore
	private List<EmployeesEntity> empleados = new ArrayList<>();
}
