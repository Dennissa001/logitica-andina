package com.logistica.andina.controller;

import com.logistica.andina.model.Envio;
import com.logistica.andina.service.EnvioService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class EnvioController {

    private final EnvioService envioService;

    public EnvioController(EnvioService envioService) {
        this.envioService = envioService;
    }

    @GetMapping("/envios")
    public String listarEnvios(Model model) {
        model.addAttribute("envios", envioService.listarEnvios());
        return "envios";
    }

    @GetMapping("/registrar")
    public String mostrarFormulario(Model model) {
        model.addAttribute("envio", new Envio());
        return "registrar";
    }

    @PostMapping("/guardar")
    public String guardarEnvio(@ModelAttribute Envio envio) {
        envioService.guardarEnvio(envio);
        return "redirect:/envios";
    }

    @GetMapping("/editar/{id}")
    public String editarEnvio(@PathVariable Long id, Model model) {
        model.addAttribute("envio", envioService.buscarPorId(id));
        return "registrar";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminarEnvio(@PathVariable Long id) {
        envioService.eliminarEnvio(id);
        return "redirect:/envios";
    }

    @GetMapping("/estado/{id}/{estado}")
    public String cambiarEstado(@PathVariable Long id,
                                @PathVariable String estado) {
        Envio envio = envioService.buscarPorId(id);

        if (envio != null) {
            envio.setEstado(estado);
            envioService.guardarEnvio(envio);
        }

        return "redirect:/envios";
    }
}