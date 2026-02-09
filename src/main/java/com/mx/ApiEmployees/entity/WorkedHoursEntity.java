package com.mx.ApiEmployees.entity;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;


@Entity
@Table(name = "HORAS_TRABAJADAS")
@Data
public class WorkedHoursEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "ID_HORA_TRABAJADA")
	private Integer idHorasTrabajadas;
	
	@Column(name = "HORAS_TRABAJADAS")
	private Double horasTrabajadas;
	
	@Column(name = "FECHA_TRABAJO")
	private LocalDate fechaTrabajo;
	
	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "ID_EMPLEADO_1")
	private EmployeesEntity empleado;
}
