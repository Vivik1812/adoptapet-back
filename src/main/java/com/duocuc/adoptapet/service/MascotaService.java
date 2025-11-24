package com.duocuc.adoptapet.service;

import com.duocuc.adoptapet.dto.MascotaDTO;
import com.duocuc.adoptapet.model.Mascota;
import com.duocuc.adoptapet.repository.MascotaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

/**
 * Servicio que contiene la logica de negocio para las operaciones de Mascota.
 */
@Service
@Transactional
public class MascotaService {

    @Autowired
    private MascotaRepository mascotaRepository;

    /**
     * Obtiene todas las mascotas registradas.
     */
    public List<Mascota> obtenerTodas() {
        return mascotaRepository.findAll();
    }

    /**
     * Obtiene una mascota por su ID.
     */
    @SuppressWarnings("null")
    public Optional<Mascota> obtenerPorId(Long id) {
        return mascotaRepository.findById(id);
    }

    /**
     * Obtiene todas las mascotas marcadas como favoritas.
     */
    public List<Mascota> obtenerFavoritas() {
        return mascotaRepository.findByEsFavoritoTrue();
    }

    /**
     * Obtiene mascotas por especie.
     */
    public List<Mascota> obtenerPorEspecie(String especie) {
        return mascotaRepository.findByEspecieIgnoreCase(especie);
    }

    /**
     * Busca mascotas por nombre.
     */
    public List<Mascota> buscarPorNombre(String nombre) {
        return mascotaRepository.findByNombreContainingIgnoreCase(nombre);
    }

    /**
     * Crea una nueva mascota.
     */
    public Mascota crear(MascotaDTO mascotaDTO) {
        Mascota mascota = new Mascota();
        mascota.setNombre(mascotaDTO.getNombre());
        mascota.setEspecie(mascotaDTO.getEspecie());
        mascota.setRaza(mascotaDTO.getRaza());
        mascota.setEdad(mascotaDTO.getEdad());
        mascota.setDescripcion(mascotaDTO.getDescripcion());
        mascota.setImagenUrl(mascotaDTO.getImagenUrl());
        mascota.setEsFavorito(mascotaDTO.getEsFavorito() != null ? mascotaDTO.getEsFavorito() : false);
        
        return mascotaRepository.save(mascota);
    }

    /**
     * Actualiza una mascota existente.
     */
    @SuppressWarnings("null")
    public Optional<Mascota> actualizar(Long id, MascotaDTO mascotaDTO) {
        return mascotaRepository.findById(id).map(mascota -> {
            mascota.setNombre(mascotaDTO.getNombre());
            mascota.setEspecie(mascotaDTO.getEspecie());
            mascota.setRaza(mascotaDTO.getRaza());
            mascota.setEdad(mascotaDTO.getEdad());
            mascota.setDescripcion(mascotaDTO.getDescripcion());
            mascota.setImagenUrl(mascotaDTO.getImagenUrl());
            if (mascotaDTO.getEsFavorito() != null) {
                mascota.setEsFavorito(mascotaDTO.getEsFavorito());
            }
            return mascotaRepository.save(mascota);
        });
    }

    /**
     * Alterna el estado de favorito de una mascota.
     */
    @SuppressWarnings("null")
    public Optional<Mascota> toggleFavorito(Long id) {
        return mascotaRepository.findById(id).map(mascota -> {
            mascota.setEsFavorito(!mascota.getEsFavorito());
            return mascotaRepository.save(mascota);
        });
    }

    /**
     * Elimina una mascota por su ID.
     */
    @SuppressWarnings("null")
    public boolean eliminar(Long id) {
        if (mascotaRepository.existsById(id)) {
            mascotaRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
