package com.ticketbooking.service;

import com.ticketbooking.model.Ticket;

import java.util.List;
import java.util.Optional;

public interface TicketService {
    
    Ticket bookTicket(Ticket ticket);
    
    List<Ticket> getAllTickets();
    
    Optional<Ticket> getTicketById(Long id);
    
    Ticket modifyTicket(Long id, Ticket ticket);
    
    void cancelTicket(Long id);
}
