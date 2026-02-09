package com.mx.ApiEmployees.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.mx.ApiEmployees.entity.EmployeesEntity;
import com.mx.ApiEmployees.service.EmployeesService;


@RestController
@RequestMapping("/employeesWs")
@CrossOrigin
public class EmployeesWS {


    @Autowired
    private EmployeesService employeesService;

    // ================= MOSTRAR TODOS =================
    //http://localhost:9000/employeesWs/mostrar
    @GetMapping("/mostrar")
    public ResponseEntity<List<EmployeesEntity>> mostrar() {
        return new ResponseEntity<>(employeesService.mostrar(), HttpStatus.OK);
    }

    // ================= MOSTRAR POR ID =================
  //http://localhost:9000/employeesWs/mostrar{id}
    @GetMapping("/mostrar/{id}")
    public ResponseEntity<EmployeesEntity> mostrarPorId(@PathVariable Integer id) {
        return new ResponseEntity<>(employeesService.mostrar(id), HttpStatus.OK);
    }

    // ================= GUARDAR =================
    //http://localhost:9000/employeesWs/guardar
    @PostMapping("/guardar")
    public ResponseEntity<String> guardar(@RequestBody EmployeesEntity empleado) {
        String mensaje = employeesService.guardar(empleado);
        return new ResponseEntity<>(mensaje, HttpStatus.OK);
    }

    // ================= EDITAR =================
    //http://localhost:9000/employeesWs/editar
    @PutMapping("/editar")
    public ResponseEntity<String> editar(@RequestBody EmployeesEntity empleado) {
        String mensaje = employeesService.editar(empleado);
        return new ResponseEntity<>(mensaje, HttpStatus.OK);
    }

    // ================= ELIMINAR =================
  //http://localhost:9000/employeesWs/eliminar/{id}
    @DeleteMapping("/eliminar/{id}")
    public ResponseEntity<String> eliminar(@PathVariable("id") Integer id) {
        String mensaje = employeesService.eliminar(id);
        return new ResponseEntity<>(mensaje, HttpStatus.OK);
    }
}
   
