
package com.logistica.andina.repository;

import com.logistica.andina.model.Envio;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EnvioRepository extends JpaRepository<Envio, Long> {

    long countByEstado(String estado);

}
