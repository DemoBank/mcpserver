package com.example.mcpserver.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.mcpserver.entity.HelpDeskTicket;
import com.example.mcpserver.model.HelpDeskTicketRequest;
import com.example.mcpserver.repository.HelpDeskTicketRepository;

import lombok.RequiredArgsConstructor;

@Service 
@RequiredArgsConstructor 
public class HelpDeskTicketService {

    private final HelpDeskTicketRepository helpDeskTicketsRepository;

    public HelpDeskTicket createTicket(HelpDeskTicketRequest helpDeskTicketRequest){
        HelpDeskTicket helpdeskTicket = HelpDeskTicket.builder()
                .issue(helpDeskTicketRequest.issue())
                .username(helpDeskTicketRequest.username())
                .status("OPEN")
                .createdAt(LocalDateTime.now())
                .eta(LocalDateTime.now().plusDays(7))
                .build();
        return helpDeskTicketsRepository.save(helpdeskTicket);
    }

    public List<HelpDeskTicket> getTicketByUserName(String username){
        return helpDeskTicketsRepository.findByUsername(username);
    }


}
