
package com.logistica.andina.service;

import com.logistica.andina.model.Envio;
import com.logistica.andina.repository.EnvioRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EnvioService {

    private final EnvioRepository envioRepository;

    public EnvioService(EnvioRepository envioRepository) {
        this.envioRepository = envioRepository;
    }

    public List<Envio> listarEnvios() {
        return envioRepository.findAll();
    }

    public void guardarEnvio(Envio envio) {
        envioRepository.save(envio);
    }

    public Envio buscarPorId(Long id) {
        return envioRepository.findById(id).orElse(null);
    }

    public void eliminarEnvio(Long id) {
        envioRepository.deleteById(id);
    }

    // Total de envios
    public long contarEnvios() {
        return envioRepository.count();
    }

    // Cantidad de envios pendientes
    public long contarPendientes() {
        return envioRepository.countByEstado("Pendiente");
    }

    // Cantidad de envios en transito
    public long contarEnTransito() {
        return envioRepository.countByEstado("En tránsito");
    }

    // Cantidad de envios entregados
    public long contarEntregados() {
        return envioRepository.countByEstado("Entregado");
    }
}
