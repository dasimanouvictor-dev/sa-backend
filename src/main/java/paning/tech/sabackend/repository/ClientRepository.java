package paning.tech.sabackend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import paning.tech.sabackend.entites.Client;

public interface ClientRepository extends JpaRepository<Client, Integer> {
    Client findByEmail(String email);
}
