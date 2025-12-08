package com.ticketbooking.controller;

import com.ticketbooking.model.Ticket;
import com.ticketbooking.service.TicketService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tickets")
public class TicketApiController {

    private final TicketService ticketService;

    @Autowired
    public TicketApiController(TicketService ticketService) {
        this.ticketService = ticketService;
    }

    /**
     * Endpoint 1: Book a ticket
     */
    @PostMapping
    public ResponseEntity<Ticket> bookTicket(@Valid @RequestBody Ticket ticket) {
        Ticket bookedTicket = ticketService.bookTicket(ticket);
        return new ResponseEntity<>(bookedTicket, HttpStatus.CREATED);
    }

    /**
     * Endpoint 2: View all tickets
     */
    @GetMapping
    public ResponseEntity<List<Ticket>> getAllTickets() {
        List<Ticket> tickets = ticketService.getAllTickets();
        return ResponseEntity.ok(tickets);
    }

    /**
     * Endpoint 2a: View a specific ticket by ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<Ticket> getTicketById(@PathVariable Long id) {
        return ticketService.getTicketById(id)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Endpoint 3: Modify a ticket
     */
    @PutMapping("/{id}")
    public ResponseEntity<Ticket> modifyTicket(@PathVariable Long id, 
                                               @Valid @RequestBody Ticket ticket) {
        try {
            Ticket modifiedTicket = ticketService.modifyTicket(id, ticket);
            return ResponseEntity.ok(modifiedTicket);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    /**
     * Endpoint 3a: Cancel a ticket
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> cancelTicket(@PathVariable Long id) {
        ticketService.cancelTicket(id);
        return ResponseEntity.noContent().build();
    }
}
