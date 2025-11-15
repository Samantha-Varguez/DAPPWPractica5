package com.ejemplo.vista;
import com.ejemplo.modelo.Empleado;
import com.ejemplo.servicio.EmpleadoService;
import jakarta.annotation.PostConstruct;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import org.primefaces.PrimeFaces;
import java.io.Serializable;
import java.util.*;
@Named("empleadoBean")
@ViewScoped
public class EmpleadoBean implements Serializable {
@Inject EmpleadoService service;
private List<Empleado> empleados;
private Empleado seleccionado;
@PostConstruct
public void init() {
empleados = service.listar();
seleccionado = new Empleado();
}
public void nuevo() { seleccionado = new Empleado(); }
public void guardar() {
service.guardar(seleccionado);
empleados = service.listar();
PrimeFaces.current().executeScript("PF('dlg').hide()");
}
public void eliminar() {
service.eliminar(seleccionado.getClave());
empleados = service.listar();
}
// getters y setters
public List<Empleado> getEmpleados() { return empleados; }
public Empleado getSeleccionado() { return seleccionado; }
public void setSeleccionado(Empleado seleccionado) { this.seleccionado =
seleccionado; }
}