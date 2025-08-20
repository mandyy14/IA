package org.example.aicaracter;

import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class AiCharacterController {

    private final AiCharacterService service;
    private static final String[] SPECIES = {"HUMAN", "CYBORG", "ALIEN", "ANDROID"};

    public AiCharacterController(AiCharacterService service) {
        this.service = service;
    }

    @GetMapping("/characters")
    public String index(Model model) {
        model.addAttribute("characters", service.listAll());
        return "index";
    }

    @GetMapping("/characters/new")
    public String form(Model model) {
        model.addAttribute("character", new AiCharacter());
        model.addAttribute("speciesOptions", SPECIES);
        return "form";
    }

    @PostMapping("/characters/new")
    public String create(@Valid AiCharacter character,
                         BindingResult binding,
                         Model model,
                         RedirectAttributes redirect) {
        if (binding.hasErrors()) {
            model.addAttribute("speciesOptions", SPECIES);
            return "form";
        }
        service.save(character);
        redirect.addFlashAttribute("message", "Character created!");
        return "redirect:/characters";
    }
}
