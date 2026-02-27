package com.customerplatform.ai_support_platform.ticket.controller;


import com.customerplatform.ai_support_platform.ticket.entity.Ticket;
import com.customerplatform.ai_support_platform.ticket.service.TicketService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tickets")
public class TicketController {

    private  final TicketService ticketService;

    public TicketController(TicketService ticketService){
        this.ticketService= ticketService;
    }


    @PostMapping
    public Ticket createTicket(HttpServletRequest request,
                               @RequestBody String message) {

        Long userId = (Long) request.getAttribute("userId");

        if (userId == null) {
            throw new RuntimeException("Unauthorized: userId missing");
        }

        return ticketService.createTicket(message, userId);
    }



    @GetMapping("/user")
    public List<Ticket> getUserTickets(HttpServletRequest request) {
        Long userId = (Long) request.getAttribute("userId");
        return ticketService.getTicketForUser(userId);
    }


    @GetMapping("/admin")
    public List<Ticket> getAllTickets() {
        return ticketService.getAllTickets();
    }

    @PatchMapping("/{id}/status")
    public Ticket updateStatus (
            @PathVariable Long id,
            @RequestParam String status
    ){
        return ticketService.updateStatus(id,status);
    }

    @GetMapping("/alerts/high-priority")
    public List<Ticket> getHighPriorityAlerts(){
        return ticketService.getHighPriorityTickets();
    }

    @PatchMapping("/{id}/alert-sent")
    public void markAlertSent(@PathVariable Long id){
        ticketService.markAlertSent(id);
    }

    @GetMapping("admin/my")
    public List<Ticket> getMyTickets(HttpServletRequest request) {
        Long adminId = (Long) request.getAttribute("userId");
        return ticketService.getTicketsForAdmin(adminId);
    }


}
