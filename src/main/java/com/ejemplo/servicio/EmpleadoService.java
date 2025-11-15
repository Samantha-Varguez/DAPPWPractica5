package com.ejemplo.servicio;
import com.ejemplo.modelo.Empleado;
import com.ejemplo.repositorio.EmpleadoRepository;
import jakarta.enterprise.context.ApplicationScoped;

import jakarta.inject.Inject;
import java.util.List;
@ApplicationScoped
public class EmpleadoService {
@Inject EmpleadoRepository repo;
public List<Empleado> listar() { return repo.listar(); }
public void guardar(Empleado e) { if (e.getClave()==null) repo.crear(e);
else repo.actualizar(e); }
public void eliminar(Long id) { repo.eliminar(id); }
}