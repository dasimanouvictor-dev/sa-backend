package paning.tech.sabackend.mapper;

import org.springframework.stereotype.Component;
import paning.tech.sabackend.dto.ClientDTO;
import paning.tech.sabackend.entites.Client;

import java.util.function.Function;

@Component
public class ClientDTOMapper implements Function<Client, ClientDTO> {
    @Override
    public ClientDTO apply(Client client) {
        return new ClientDTO(client.getId(),client.getEmail(),client.getTelephone());
    }
}
