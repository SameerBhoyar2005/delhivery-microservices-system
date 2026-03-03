package com.example.AgentService.data.DTOs;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class AgentaDtoForClients {
    private Long Id;

    private String email;

    private String Mobile;

    private String VehicleNo;

    private String name;
}

