package paning.tech.sabackend.service;

import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import paning.tech.sabackend.dto.ClientDTO;
import paning.tech.sabackend.entites.Client;
import paning.tech.sabackend.mapper.ClientDTOMapper;
import paning.tech.sabackend.repository.ClientRepository;

import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Stream;

@Service
public class ClientService {

    private ClientRepository clientRepository;
    private ClientDTOMapper clientDTOMapper;

    public ClientService(ClientRepository clientRepository, ClientDTOMapper clientDTOMapper) {
        this.clientRepository = clientRepository;
        this.clientDTOMapper = clientDTOMapper;
    }

    public void creer(Client client) {
        Client clientDansLaBDD = clientRepository.findByEmail(client.getEmail());
        if (clientDansLaBDD == null) {
            clientDansLaBDD = this.clientRepository.save(client);
        }
    }

    public Client lireOuCreer(Client clientACreer) {
        Client clientDansLaBDD = this.clientRepository.findByEmail(clientACreer.getEmail());

        if (clientDansLaBDD == null) {
            clientDansLaBDD = this.clientRepository.save(clientACreer);
        }

        return clientDansLaBDD;
    }

    public Stream<ClientDTO> afficher() {
        return this.clientRepository.findAll()
                .stream()
                .map(clientDTOMapper);
    }

    public ClientDTO afficherClientDTOById(Integer id) {
        Optional<ClientDTO> optionalClient = clientRepository.findById(id).map(clientDTOMapper);
        return optionalClient.orElseThrow(() -> new EntityNotFoundException("Le client n'existe pas"));
    }


    public Client afficherById(Integer id) {
        Optional<Client> optionalClient = clientRepository.findById(id);
        return optionalClient.orElseThrow(() -> new EntityNotFoundException("Le client n'existe pas"));
    }

    public void modifier(Integer id, Client client) {
        Client clientDansLaBDD = this.afficherById(id);
        if (clientDansLaBDD.getId() == client.getId()) {
            clientDansLaBDD.setEmail(client.getEmail());
            clientDansLaBDD.setTelephone(client.getTelephone());
            this.clientRepository.save(clientDansLaBDD);
        }

    }

}
