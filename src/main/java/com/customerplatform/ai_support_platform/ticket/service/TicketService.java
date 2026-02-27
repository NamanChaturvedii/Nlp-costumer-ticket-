package com.customerplatform.ai_support_platform.ticket.service;


import com.customerplatform.ai_support_platform.nlp.service.NlpDecisionService;
import com.customerplatform.ai_support_platform.ticket.entity.Ticket;
import com.customerplatform.ai_support_platform.ticket.repository.TicketRepository;
import com.customerplatform.ai_support_platform.user.UserRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class TicketService {

    private final NlpDecisionService nlpDecisionService;
    private final TicketRepository ticketRepository;
    private final UserRepository userRepository;
    private final RestTemplate restTemplate;
    @Value("${webhook.url}")
    private String webhookUrl;

    public TicketService (NlpDecisionService nlpDecisionService, TicketRepository ticketRepository,
                          UserRepository userRepository, RestTemplate restTemplate){
        this.nlpDecisionService=nlpDecisionService;
        this.ticketRepository = ticketRepository;
        this.userRepository = userRepository;
        this.restTemplate= restTemplate;
    }


    public Ticket createTicket(String message , Long userId){
        var decision = nlpDecisionService.analyze(message);

        Ticket ticket = new Ticket();
        ticket.setMessage(message);
        ticket.setIntent(decision.getIntent());
        ticket.setPriority(decision.getPriority());
        ticket.setCreatedBy(userId);

        // assignment logic
       ticket.setHighPriorityAlert("HIGH".equals(decision.getPriority()));
       ticket.setAlertSent(false);

       Long adminId= getAdminIdByPriority(decision.getPriority());
       ticket.setAssignedTo(adminId);


        Ticket savedTicket= ticketRepository.save(ticket);

        if ("HIGH".equals(savedTicket.getPriority())) {

            Map<String, Object> payload = new HashMap<>();
            payload.put("ticketId", savedTicket.getId());
            payload.put("message", savedTicket.getMessage());
            payload.put("priority", savedTicket.getPriority());
            payload.put("assignedTo", savedTicket.getAssignedTo());

            restTemplate.postForObject(
                    webhookUrl,
                    payload,
                    String.class
            );
        }

        return savedTicket;

    }


    public List<Ticket> getTicketForUser(Long userId){
        return ticketRepository.findByCreatedBy(userId);
    }

    public List<Ticket> getAllTickets(){
        return ticketRepository.findAll();
    }

    public Ticket updateStatus(Long ticketId , String status){
        Ticket ticket = ticketRepository.findById(ticketId).
                orElseThrow(()-> new RuntimeException("Ticket Not Found."));

        ticket.setStatus(status);
        return ticketRepository.save(ticket);
    }



//    anothe service

    public List<Ticket> getHighPriorityTickets() {
        return ticketRepository.findByHighPriorityAlertTrueAndAlertSentFalse();
    }

//    //////////////////
    public void  markAlertSent(Long ticketId){
        Ticket ticket =  ticketRepository.findById(ticketId)
                .orElseThrow(()-> new RuntimeException("Ticket Not Found"));

        ticket.setAlertSent(true);
        ticketRepository.save(ticket);
    }

    private  Long getAdminIdByPriority(String priority){
        return switch (priority) {
            case "HIGH" ->
                    userRepository.findByRole("ADMIN_HIGH").getId();
            case "MEDIUM" ->
                    userRepository.findByRole("ADMIN_MEDIUM").getId();
            default ->
                    userRepository.findByRole("ADMIN_LOW").getId();
        };
    }




    public List<Ticket> getTicketsForAdmin(Long adminId) {
        return ticketRepository.findByAssignedTo(adminId);
    }



}
