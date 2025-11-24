package com.duocuc.adoptapet.service;

import com.duocuc.adoptapet.dto.MascotaDTO;
import com.duocuc.adoptapet.model.Mascota;
import com.duocuc.adoptapet.repository.MascotaRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.Mockito;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@SuppressWarnings({"null"})
class MascotaServiceTest {

    @Mock
    private MascotaRepository mascotaRepository;

    @InjectMocks
    private MascotaService mascotaService;

    private Mascota mascota;
    private MascotaDTO mascotaDTO;

    @BeforeEach
    void setUp() {
        mascota = new Mascota();
        mascota.setId(1L);
        mascota.setNombre("Max");
        mascota.setEspecie("Perro");
        mascota.setRaza("Labrador");
        mascota.setEdad(3);
        mascota.setEsFavorito(false);

        mascotaDTO = new MascotaDTO();
        mascotaDTO.setNombre("Max");
        mascotaDTO.setEspecie("Perro");
        mascotaDTO.setRaza("Labrador");
        mascotaDTO.setEdad(3);
        mascotaDTO.setEsFavorito(false);
    }

    @Test
    void testObtenerTodas() {
        List<Mascota> mascotas = Arrays.asList(mascota);
        when(mascotaRepository.findAll()).thenReturn(mascotas);

        List<Mascota> resultado = mascotaService.obtenerTodas();

        assertNotNull(resultado);
        assertEquals(1, resultado.size());
        verify(mascotaRepository, times(1)).findAll();
    }

    @Test
    void testObtenerPorId() {
        when(mascotaRepository.findById(1L)).thenReturn(Optional.of(mascota));

        Optional<Mascota> resultado = mascotaService.obtenerPorId(1L);

        assertTrue(resultado.isPresent());
        assertEquals("Max", resultado.get().getNombre());
        verify(mascotaRepository, times(1)).findById(1L);
    }

    @Test
    void testCrear() {
        when(mascotaRepository.save(Mockito.<Mascota>any())).thenReturn(mascota);

        Mascota resultado = mascotaService.crear(mascotaDTO);

        assertNotNull(resultado);
        assertEquals("Max", resultado.getNombre());
        verify(mascotaRepository, times(1)).save(Mockito.<Mascota>any());
    }

    @Test
    void testActualizar() {
        when(mascotaRepository.findById(1L)).thenReturn(Optional.of(mascota));
        when(mascotaRepository.save(Mockito.<Mascota>any())).thenReturn(mascota);

        mascotaDTO.setNombre("Rex");
        Optional<Mascota> resultado = mascotaService.actualizar(1L, mascotaDTO);

        assertTrue(resultado.isPresent());
        assertEquals("Rex", resultado.get().getNombre());
        verify(mascotaRepository, times(1)).findById(1L);
        verify(mascotaRepository, times(1)).save(Mockito.<Mascota>any());
    }

    @Test
    void testToggleFavorito() {
        when(mascotaRepository.findById(1L)).thenReturn(Optional.of(mascota));
        when(mascotaRepository.save(Mockito.<Mascota>any())).thenReturn(mascota);

        Optional<Mascota> resultado = mascotaService.toggleFavorito(1L);

        assertTrue(resultado.isPresent());
        assertTrue(resultado.get().getEsFavorito());
        verify(mascotaRepository, times(1)).save(Mockito.<Mascota>any());
    }

    @Test
    void testEliminar() {
        when(mascotaRepository.existsById(1L)).thenReturn(true);
        doNothing().when(mascotaRepository).deleteById(1L);

        boolean resultado = mascotaService.eliminar(1L);

        assertTrue(resultado);
        verify(mascotaRepository, times(1)).deleteById(1L);
    }

    @Test
    void testEliminarNoExiste() {
        when(mascotaRepository.existsById(1L)).thenReturn(false);

        boolean resultado = mascotaService.eliminar(1L);

        assertFalse(resultado);
        verify(mascotaRepository, never()).deleteById(1L);
    }
}
