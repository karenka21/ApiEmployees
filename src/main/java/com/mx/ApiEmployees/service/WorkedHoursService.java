package com.mx.ApiEmployees.service;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.mx.ApiEmployees.entity.WorkedHoursEntity;
import com.mx.ApiEmployees.repository.EmployeesRepository;
import com.mx.ApiEmployees.repository.WorkedHoursRepository;

@Service
public class WorkedHoursService implements WorkedHoursServImp{
	
	@Autowired
    private WorkedHoursRepository workedHoursRepository;

    @Autowired
    private EmployeesRepository employeesRepository;

    // ================= MOSTRAR TODOS =================
    @Transactional(readOnly = true)
    @Override
    public List<WorkedHoursEntity> mostrar() {
        return workedHoursRepository.findAll();
    }

    // ================= MOSTRAR POR ID =================
    @Transactional(readOnly = true)
    @Override
    public WorkedHoursEntity mostrar(Integer id) {
        return workedHoursRepository.findById(id).orElse(null);
    }

    // ================= GUARDAR =================
    @Transactional
    @Override
    public String guardar(WorkedHoursEntity horas) {

        if (horas.getEmpleado() == null || horas.getEmpleado().getIdEmpleado() == null) {
            return "DEBE ENVIAR EL ID DEL EMPLEADO";
        }

        Integer idEmpleado = horas.getEmpleado().getIdEmpleado();

        if (!employeesRepository.existsById(idEmpleado)) {
            return "EL EMPLEADO NO EXISTE";
        }

        workedHoursRepository.save(horas);
        return "HORAS REGISTRADAS CORRECTAMENTE";
    }

    // ================= EDITAR =================
    @Transactional
    @Override
    public String editar(WorkedHoursEntity horas) {

        if (!workedHoursRepository.existsById(horas.getIdHorasTrabajadas())) {
            return "NO EXISTE EL REGISTRO DE HORAS";
        }

        workedHoursRepository.save(horas);
        return "HORAS ACTUALIZADAS CORRECTAMENTE";
    }

    // ================= ELIMINAR =================
    @Transactional
    @Override
    public String eliminar(Integer id) {

        if (!workedHoursRepository.existsById(id)) {
            return "NO EXISTE EL REGISTRO DE HORAS";
        }

        workedHoursRepository.deleteById(id);
        return "HORAS ELIMINADAS CORRECTAMENTE";
    }

	

}
