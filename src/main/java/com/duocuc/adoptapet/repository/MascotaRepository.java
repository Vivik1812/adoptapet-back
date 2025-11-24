package com.duocuc.adoptapet.repository;

import com.duocuc.adoptapet.model.Mascota;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repositorio para operaciones de base de datos de Mascota.
 * Extiende JpaRepository para obtener metodos CRUD basicos.
 */
@Repository
public interface MascotaRepository extends JpaRepository<Mascota, Long> {

    /**
     * Obtiene todas las mascotas marcadas como favoritas.
     */
    List<Mascota> findByEsFavoritoTrue();

    /**
     * Busca mascotas por especie.
     */
    List<Mascota> findByEspecieIgnoreCase(String especie);

    /**
     * Busca mascotas por raza.
     */
    List<Mascota> findByRazaContainingIgnoreCase(String raza);

    /**
     * Busca mascotas cuyo nombre contenga el texto especificado.
     */
    List<Mascota> findByNombreContainingIgnoreCase(String nombre);
}
