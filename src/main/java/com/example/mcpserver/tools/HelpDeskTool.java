package com.example.mcpserver.tools;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.mcp.annotation.McpTool;
import org.springframework.ai.mcp.annotation.McpToolParam;
import org.springframework.stereotype.Component;

import com.example.mcpserver.entity.HelpDeskTicket;
import com.example.mcpserver.model.HelpDeskTicketRequest;
import com.example.mcpserver.service.HelpDeskTicketService;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class HelpDeskTool {

    private static final Logger LOGGER = LoggerFactory.getLogger(HelpDeskTool.class);
    private final HelpDeskTicketService service;

    @McpTool(name = "createTicket", description = "Create the Support Ticket")
    public String createTicket(
            @McpToolParam(description = "Details to create support ticket") HelpDeskTicketRequest helpDeskTicketRequest) {
        LOGGER.info("Creating support ticket for user: {} with request details: {}",  helpDeskTicketRequest);
        HelpDeskTicket savedTicket = service.createTicket(helpDeskTicketRequest);
        LOGGER.info("Ticket created successfully. Ticket ID: {}, Username: {}", savedTicket.getId(), savedTicket.getUsername());
        return "Ticket #" + savedTicket.getId() + " created successfully for the user " + savedTicket.getUsername();
    }

    @McpTool(name = "getTicketStatus", description = "Fetch the status of the tickets based on a given username")
    public List<HelpDeskTicket> getTicketStatus(
            @McpToolParam(description = "Username to fetch the status of the help desk tickets") String username) {
        LOGGER.info("Fetching tickets for user: {}", username);
        List<HelpDeskTicket> tickets = service.getTicketByUserName(username);
        LOGGER.info("Found {} tickets for user: {}", tickets.size(), username);
        return tickets;
    }
}