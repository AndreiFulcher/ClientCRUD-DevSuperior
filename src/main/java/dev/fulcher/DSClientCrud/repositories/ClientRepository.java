package dev.fulcher.DSClientCrud.repositories;

import dev.fulcher.DSClientCrud.entities.Client;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ClientRepository extends JpaRepository<Client, Long> {
}