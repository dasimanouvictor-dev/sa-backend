package paning.tech.sabackend.controller;

import jakarta.persistence.EntityNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import paning.tech.sabackend.dto.ClientDTO;
import paning.tech.sabackend.dto.ErrorEntity;
import paning.tech.sabackend.entites.Client;
import paning.tech.sabackend.service.ClientService;

import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

import static org.springframework.data.jpa.domain.AbstractPersistable_.id;
import static org.springframework.http.HttpStatus.BAD_REQUEST;
import static org.springframework.util.MimeTypeUtils.*;

@RestController
@RequestMapping(path = "client")
public class ClientController {

    private ClientService clientService;

    public ClientController(ClientService clientService) {
        this.clientService = clientService;
    }

    @PostMapping(consumes = APPLICATION_JSON_VALUE)
    @ResponseStatus(HttpStatus.CREATED)
    public void creer(@RequestBody Client client) {
        this.clientService.creer(client);
    }

    @GetMapping(produces = APPLICATION_JSON_VALUE)
    public Stream<ClientDTO> afficher() {
        return this.clientService.afficher();
    }

    @GetMapping(path = "{id}", produces = APPLICATION_JSON_VALUE)
    public ClientDTO afficherClientDTOById(@PathVariable Integer id) {
            return this.clientService.afficherClientDTOById(id);
    }

    @PutMapping(path = "{id}", consumes = APPLICATION_JSON_VALUE)
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void modifier(@PathVariable Integer id, @RequestBody Client client) {
        this.clientService.modifier(id,client);
    }

}
