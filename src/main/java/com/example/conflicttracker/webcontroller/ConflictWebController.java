package com.example.conflicttracker.webcontroller;

import com.example.conflicttracker.dto.ConflictRequestDTO;
import com.example.conflicttracker.dto.ConflictResponseDTO;
import com.example.conflicttracker.model.ConflictStatus;
import com.example.conflicttracker.service.ConflictService;
import com.example.conflicttracker.service.CountryService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/web/conflicts")
public class ConflictWebController {

    private final ConflictService conflictService;
    private final CountryService countryService;

    public ConflictWebController(ConflictService conflictService, CountryService countryService) {
        this.conflictService = conflictService;
        this.countryService = countryService;
    }

    @GetMapping
    public String list(@RequestParam(required = false) ConflictStatus status, Model model) {
        model.addAttribute("conflicts", conflictService.findAll(status));
        model.addAttribute("currentStatus", status);
        model.addAttribute("statuses", ConflictStatus.values());
        return "conflicts/list";
    }

    @GetMapping("/{id}")
    public String detail(@PathVariable Long id, Model model) {
        ConflictResponseDTO conflict = conflictService.findById(id);
        model.addAttribute("conflict", conflict);
        return "conflicts/detail";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("conflictForm", new ConflictRequestDTO());
        model.addAttribute("statuses", ConflictStatus.values());
        model.addAttribute("countries", countryService.findAll());
        return "conflicts/form";
    }

    @PostMapping
    public String create(@Valid @ModelAttribute("conflictForm") ConflictRequestDTO dto,
                         BindingResult result,
                         Model model) {
        if (result.hasErrors()) {
            model.addAttribute("statuses", ConflictStatus.values());
            model.addAttribute("countries", countryService.findAll());
            return "conflicts/form";
        }
        ConflictResponseDTO created = conflictService.create(dto);
        return "redirect:/web/conflicts/" + created.getId();
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id) {
        conflictService.delete(id);
        return "redirect:/web/conflicts";
    }
}
