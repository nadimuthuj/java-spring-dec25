package com.ticketbooking.controller;

import com.ticketbooking.model.Ticket;
import com.ticketbooking.service.TicketService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/")
public class TicketWebController {

    private final TicketService ticketService;

    @Autowired
    public TicketWebController(TicketService ticketService) {
        this.ticketService = ticketService;
    }

    @GetMapping
    public String home() {
        return "redirect:/tickets";
    }

    @GetMapping("/tickets")
    public String viewTickets(Model model) {
        model.addAttribute("tickets", ticketService.getAllTickets());
        return "tickets";
    }

    @GetMapping("/tickets/book")
    public String showBookingForm(Model model) {
        model.addAttribute("ticket", new Ticket());
        return "book-ticket";
    }

    @PostMapping("/tickets/book")
    public String bookTicket(@Valid @ModelAttribute("ticket") Ticket ticket,
                           BindingResult result,
                           RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            return "book-ticket";
        }
        
        ticketService.bookTicket(ticket);
        redirectAttributes.addFlashAttribute("success", "Ticket booked successfully!");
        return "redirect:/tickets";
    }

    @GetMapping("/tickets/modify/{id}")
    public String showModifyForm(@PathVariable Long id, Model model) {
        return ticketService.getTicketById(id)
            .map(ticket -> {
                model.addAttribute("ticket", ticket);
                return "modify-ticket";
            })
            .orElse("redirect:/tickets");
    }

    @PostMapping("/tickets/modify/{id}")
    public String modifyTicket(@PathVariable Long id,
                             @Valid @ModelAttribute("ticket") Ticket ticket,
                             BindingResult result,
                             RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            return "modify-ticket";
        }
        
        try {
            ticketService.modifyTicket(id, ticket);
            redirectAttributes.addFlashAttribute("success", "Ticket modified successfully!");
        } catch (RuntimeException e) {
            redirectAttributes.addFlashAttribute("error", "Ticket not found!");
        }
        
        return "redirect:/tickets";
    }

    @PostMapping("/tickets/cancel/{id}")
    public String cancelTicket(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        ticketService.cancelTicket(id);
        redirectAttributes.addFlashAttribute("success", "Ticket cancelled successfully!");
        return "redirect:/tickets";
    }
}
