
package com.logistica.andina.controller;

import com.logistica.andina.service.EnvioService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ReporteController {

    private final EnvioService envioService;

    public ReporteController(EnvioService envioService) {
        this.envioService = envioService;
    }

    @GetMapping("/reportes")
    public String mostrarReportes(Model model) {

        model.addAttribute("total", envioService.contarEnvios());
        model.addAttribute("pendientes", envioService.contarPendientes());
        model.addAttribute("transito", envioService.contarEnTransito());
        model.addAttribute("entregados", envioService.contarEntregados());

        return "reportes";
    }
}
