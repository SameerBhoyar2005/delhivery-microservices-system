package com.example.AgentService.repository;

import com.example.AgentService.data.DelhiveryAgent;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AgentRepository extends JpaRepository<DelhiveryAgent,Long> {

    DelhiveryAgent findByEmail(String email);
}
