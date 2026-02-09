package com.mx.ApiEmployees.service;

import java.util.List;

import com.mx.ApiEmployees.entity.WorkedHoursEntity;

public interface WorkedHoursServImp {
	List<WorkedHoursEntity> mostrar();

    WorkedHoursEntity mostrar(Integer id);

    String guardar(WorkedHoursEntity horas);
    
    String editar(WorkedHoursEntity horas);

    String eliminar(Integer id);
}
	
