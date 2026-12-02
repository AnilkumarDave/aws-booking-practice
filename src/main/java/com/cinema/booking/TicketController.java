package com.cinema.booking;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/cinema")
public class TicketController {

    private final List<Ticket> tickets = new ArrayList<>();

    @PostMapping("/tickets")
    public Ticket bookTicket(@RequestBody Ticket ticket) {
        tickets.add(ticket);
        return ticket;
    }

    @GetMapping("/tickets")
    public List<Ticket> getTickets() {
        return tickets;
    }
}