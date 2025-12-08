package com.ticketbooking.service;

import com.ticketbooking.model.Ticket;
import com.ticketbooking.repository.TicketRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class TicketServiceImpl implements TicketService {

    private final TicketRepository ticketRepository;

    @Autowired
    public TicketServiceImpl(TicketRepository ticketRepository) {
        this.ticketRepository = ticketRepository;
    }

    @Override
    @Transactional
    public Ticket bookTicket(Ticket ticket) {
        ticket.setStatus("BOOKED");
        ticket.setCreatedAt(LocalDateTime.now());
        ticket.setUpdatedAt(LocalDateTime.now());
        return ticketRepository.save(ticket);
    }

    @Override
    public List<Ticket> getAllTickets() {
        return ticketRepository.findAll();
    }

    @Override
    public Optional<Ticket> getTicketById(Long id) {
        return ticketRepository.findById(id);
    }

    @Override
    @Transactional
    public Ticket modifyTicket(Long id, Ticket updatedTicket) {
        return ticketRepository.findById(id)
            .map(ticket -> {
                ticket.setPassengerName(updatedTicket.getPassengerName());
                ticket.setFromLocation(updatedTicket.getFromLocation());
                ticket.setToLocation(updatedTicket.getToLocation());
                ticket.setTravelDate(updatedTicket.getTravelDate());
                ticket.setUpdatedAt(LocalDateTime.now());
                return ticketRepository.save(ticket);
            })
            .orElseThrow(() -> new RuntimeException("Ticket not found with id: " + id));
    }

    @Override
    @Transactional
    public void cancelTicket(Long id) {
        ticketRepository.findById(id)
            .ifPresent(ticket -> {
                ticket.setStatus("CANCELLED");
                ticket.setUpdatedAt(LocalDateTime.now());
                ticketRepository.save(ticket);
            });
    }
}
