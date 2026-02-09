package com.mx.ApiEmployees.service;

import java.util.List;

import com.mx.ApiEmployees.entity.EmployeesEntity;

public interface EmployeesServImp {
    List<EmployeesEntity> mostrar();
	
    EmployeesEntity mostrar(Integer id);
    
    String guardar(EmployeesEntity empleado);
    
    String editar(EmployeesEntity empleado);
    
    String eliminar(Integer id);

}
