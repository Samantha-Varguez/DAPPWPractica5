package com.ejemplo.config;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.context.RequestScoped;
import jakarta.enterprise.inject.Produces;
import jakarta.enterprise.inject.Disposes;
import jakarta.persistence.*;
@ApplicationScoped
public class JPAConfig {
@Produces
@ApplicationScoped
public EntityManagerFactory emf() {
return Persistence.createEntityManagerFactory("empleadosPU");
}
@Produces
@RequestScoped
public EntityManager em(EntityManagerFactory emf) {
return emf.createEntityManager();
}
public void close(@Disposes EntityManager em) {
if (em.isOpen()) em.close();
}
}