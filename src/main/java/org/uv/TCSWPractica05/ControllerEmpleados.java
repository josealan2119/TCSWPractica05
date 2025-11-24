/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/springframework/RestController.java to edit this template
 */
package org.uv.TCSWPractica05;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;

/**
 *
 * @author josealanth
 */
@RestController
@RequestMapping("/empleados")
public class ControllerEmpleados {
    
    @Autowired
    private RepositoryEmpleados repositoryEmpleados;
    
    @GetMapping()
    public List<Empleados> list() {
        return repositoryEmpleados.findAll();
    }
    
    @GetMapping("/{id}")
    public Object get(@PathVariable Long id) {
        Optional<Empleados> emp = repositoryEmpleados.findById(id);
        if(!emp.isEmpty()){
             return emp.get();
        }else{
            return null;
        }
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Empleados> put(@PathVariable Long id, @RequestBody Empleados emp) {
        Optional<Empleados> optionalEmpleado = repositoryEmpleados.findById(id);
        if (!optionalEmpleado.isPresent()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        Empleados empExistente = optionalEmpleado.get();
        empExistente.setDireccion(emp.getDireccion());
        empExistente.setNombre(emp.getNombre());
        empExistente.setTelefono(emp.getTelefono());
         
        Empleados actualizado = repositoryEmpleados.save(empExistente);
        return ResponseEntity.ok(actualizado);         
    }
    
    @PostMapping
    public ResponseEntity<Empleados> post(@RequestBody Empleados emp) {
        Empleados empNew = this.repositoryEmpleados.save(emp);
        return ResponseEntity.ok(empNew);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Empleados> delete(@PathVariable Long id) {        
        Optional<Empleados> optionalEmpleado = repositoryEmpleados.findById(id);
        if (!optionalEmpleado.isPresent()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        repositoryEmpleados.delete(optionalEmpleado.get());
        return ResponseEntity.noContent().build();
    }
    
    @ExceptionHandler(Exception.class)
    @ResponseStatus(value = HttpStatus.INTERNAL_SERVER_ERROR, reason = "Error message")
    public void handleError() {
    }
    
}
