package com.mx.ApiEmployees.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mx.ApiEmployees.entity.WorkedHoursEntity;
import com.mx.ApiEmployees.service.WorkedHoursServImp;



@RestController
@RequestMapping("/workedHoursWs")
@CrossOrigin
public class WorkedHoursSW {

	 @Autowired
	    private WorkedHoursServImp workedHoursService;

	    // ================= MOSTRAR TODOS =================
	    // http://localhost:9000/workedHoursWs/mostrar
	    @GetMapping("/mostrar")
	    public ResponseEntity<List<WorkedHoursEntity>> mostrar() {
	        return new ResponseEntity<>(workedHoursService.mostrar(), HttpStatus.OK);
	    }

	    // ================= MOSTRAR POR ID =================
	    // http://localhost:9000/workedHoursWs/mostrar/1
	    @GetMapping("/mostrar/{id}")
	    public ResponseEntity<WorkedHoursEntity> mostrarPorId(@PathVariable("id") Integer id) {
	        return new ResponseEntity<>(workedHoursService.mostrar(id), HttpStatus.OK);
	    }

	    // ================= GUARDAR =================
	    // http://localhost:9000/workedHoursWs/guardar
	    @PostMapping("/guardar")
	    public ResponseEntity<String> guardar(@RequestBody WorkedHoursEntity horas) {
	        String mensaje = workedHoursService.guardar(horas);
	        return new ResponseEntity<>(mensaje, HttpStatus.OK);
	    }

	    // ================= ELIMINAR =================
	    // http://localhost:9000/workedHoursWs/eliminar/1
	    @DeleteMapping("/eliminar/{id}")
	    public ResponseEntity<String> eliminar(@PathVariable("id") Integer id) {
	        String mensaje = workedHoursService.eliminar(id);
	        return new ResponseEntity<>(mensaje, HttpStatus.OK);
	    }
}
