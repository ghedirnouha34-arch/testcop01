package com.agilenergy.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.agilenergy.backend.entity.Client;

public interface ClientRepository extends JpaRepository<Client, Long> {
}