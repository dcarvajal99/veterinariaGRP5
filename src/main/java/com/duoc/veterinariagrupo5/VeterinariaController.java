package com.duoc.veterinariagrupo5;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;

import java.util.ArrayList;
import java.util.List;

@Controller
public class VeterinariaController {

    private List<Paciente> pacientes = new ArrayList<>();
    private List<Cita> citas = new ArrayList<>();
    private List<RegistroMedico> registros = new ArrayList<>();
    private List<Factura> facturas = new ArrayList<>();

    @GetMapping("/pacientes")
    public String pacientes(Model model) {
        model.addAttribute("pacientes", pacientes);
        model.addAttribute("nuevoPaciente", new Paciente());
        return "pacientes";
    }

    @PostMapping("/pacientes")
    public String agregarPaciente(@ModelAttribute Paciente paciente) {
        pacientes.add(paciente);
        return "redirect:/pacientes";
    }

    @GetMapping("/citas")
    public String citas(Model model) {
        model.addAttribute("citas", citas);
        model.addAttribute("nuevaCita", new Cita());
        return "citas";
    }

    @PostMapping("/citas")
    public String agregarCita(@ModelAttribute Cita cita) {
        citas.add(cita);
        return "redirect:/citas";
    }

    @GetMapping("/registros_medicos")
    public String registrosMedicos(Model model) {
        model.addAttribute("registros", registros);
        model.addAttribute("nuevoRegistro", new RegistroMedico());
        return "registros_medicos";
    }

    @PostMapping("/registros_medicos")
    public String agregarRegistro(@ModelAttribute RegistroMedico registro) {
        registros.add(registro);
        return "redirect:/registros_medicos";
    }

    @GetMapping("/facturas")
    public String facturas(Model model) {
        model.addAttribute("facturas", facturas);
        model.addAttribute("nuevaFactura", new Factura());
        return "facturas";
    }

    @PostMapping("/facturas")
    public String agregarFactura(@ModelAttribute Factura factura) {
        facturas.add(factura);
        return "redirect:/facturas";
    }

}
