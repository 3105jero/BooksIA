package com.riwi.w3d4.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/chat")
public class ChatController {

    @GetMapping("/sala")
    public String sala(Model model) {
        List<Map<String, String>> mensajes = new ArrayList<>();

        // Mensaje de ejemplo inicial
        Map<String, String> msg1 = new HashMap<>();
        msg1.put("usuario", "Bibliotecario");
        msg1.put("contenido",
                "¡Saludos, amante de las letras! ¿Qué historia o conocimiento buscas hoy en nuestra biblioteca digital?");
        msg1.put("timestamp", LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm")));

        mensajes.add(msg1);

        model.addAttribute("mensajes", mensajes);
        return "chat/sala";
    }
}
