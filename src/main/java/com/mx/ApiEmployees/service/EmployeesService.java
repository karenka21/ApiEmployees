package com.mx.ApiEmployees.service;
import java.time.LocalDate;
import java.time.Period;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.mx.ApiEmployees.entity.EmployeesEntity;
import com.mx.ApiEmployees.repository.EmployeesRepository;
import com.mx.ApiEmployees.repository.GendersRepository;
import com.mx.ApiEmployees.repository.JobsRepository;




@Service
public class EmployeesService implements EmployeesServImp {
	@Autowired
    EmployeesRepository employeesRepository;

   @Autowired
    GendersRepository gendersRepository;

   @Autowired
    JobsRepository jobsRepository;

   // ================= MOSTRAR TODOS =================
   @Transactional(readOnly = true)
   public List<EmployeesEntity> mostrar() {
       return employeesRepository.findAll();
   }

   // ================= MOSTRAR POR ID =================
   
   @Transactional(readOnly = true)
   public EmployeesEntity mostrar(Integer id) {
       return employeesRepository.findById(id).orElse(null);
   }

   // ================= GUARDAR =================
   
   @Transactional
   public String guardar(EmployeesEntity empleado) {

	   int edad = Period.between(
	            empleado.getFecha_nacimiento(),
	            LocalDate.now()
	    ).getYears();

	    long existe = employeesRepository.countByNombreAndApellido(
	            empleado.getNombre().toUpperCase(),
	            empleado.getApellido().toUpperCase()
	    );

	    if (existe > 0) {
	        return "YA EXISTE UN EMPLEADO CON ESE NOMBRE Y APELLIDO";
	    }

	    if (edad < 18) {
	        return "EL EMPLEADO ES MENOR DE EDAD: " + edad;
	    }

	    boolean generoExiste =
	            gendersRepository.existsById(empleado.getGenero().getIdGenero());

	    boolean empleoExiste =
	            jobsRepository.existsById(empleado.getTrabajo().getIdEmpleo());

	    if (!generoExiste || !empleoExiste) {
	        return "EL GENERO O EL EMPLEO NO EXISTEN";
	    }

	    employeesRepository.save(empleado);
	    return "SE GUARDO CORRECTAMENTE";
   }

   // ================= EDITAR =================
   
   @Transactional
   public String editar(EmployeesEntity empleado) {

       if (!employeesRepository.existsById(empleado.getIdEmpleado())) {
           return "NO EXISTE EL EMPLEADO CON ID " + empleado.getIdEmpleado();
       }

       employeesRepository.save(empleado);
       return "EMPLEADO ACTUALIZADO CORRECTAMENTE";
   }

   // ================= ELIMINAR =================
  
   @Transactional
   public String eliminar(Integer id) {

       if (!employeesRepository.existsById(id)) {
           return "NO EXISTE EL EMPLEADO CON ESE ID";
       }

       employeesRepository.deleteById(id);
       return "EMPLEADO ELIMINADO CORRECTAMENTE";
   }


}
