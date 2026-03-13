package com.ngtrustLtd.ngtrustBackend.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ngtrustLtd.ngtrustBackend.dto.ClientRegistrationDTO;
import com.ngtrustLtd.ngtrustBackend.dto.LoginDTO;
import com.ngtrustLtd.ngtrustBackend.model.Client;
import com.ngtrustLtd.ngtrustBackend.service.ClientService;

@RestController
@RequestMapping("/api/clients")
public class ClientController {

    @Autowired
    private ClientService clientService;

    @PostMapping(value = "/register", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> registerClient(@RequestBody ClientRegistrationDTO registrationDTO) {
        Client client = new Client();
        client.setPersonalId(registrationDTO.getPersonalId());
        client.setFullName(registrationDTO.getFullName());
        client.setPhone(registrationDTO.getPhone());
        client.setWorkplace(registrationDTO.getWorkplace());
        client.setEmail(registrationDTO.getEmail());
        client.setPasswordHash(registrationDTO.getPassword());

        String result = clientService.registerClient(client);

        if (result.equals("Client registered successfully")) {
            return new ResponseEntity<String>(result, HttpStatus.CREATED);
        } else {
            return new ResponseEntity<String>(result, HttpStatus.CONFLICT);
        }
    }

    @PostMapping(value = "/login", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> login(@RequestBody LoginDTO loginDTO) {
        Client client = clientService.login(loginDTO.getEmail(), loginDTO.getPassword());

        if (client != null) {
            return new ResponseEntity<Client>(client, HttpStatus.OK);
        } else {
            return new ResponseEntity<String>("Invalid email or password", HttpStatus.UNAUTHORIZED);
        }
    }

    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<Client>> getAllClients() {
        List<Client> clients = clientService.getAllClients();
        return new ResponseEntity<List<Client>>(clients, HttpStatus.OK);
    }

    @GetMapping(value = "/paginated", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> getAllClientsPaginated(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String direction) {
        try {
            Sort sort = direction.equalsIgnoreCase("desc") ? Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();
            Pageable pageable = PageRequest.of(page, size, sort);
            Page<Client> clients = clientService.getAllClientsPaginated(pageable);
            return new ResponseEntity<Page<Client>>(clients, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<String>("Error: " + e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> getClientById(@PathVariable Long id) {
        Client client = clientService.getClientById(id);

        if (client != null) {
            return new ResponseEntity<Client>(client, HttpStatus.OK);
        } else {
            return new ResponseEntity<String>("Client not found with ID: " + id, HttpStatus.NOT_FOUND);
        }
    }

    @PutMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> updateClient(@PathVariable Long id, @RequestBody Client client) {
        String result = clientService.updateClient(id, client);

        if (result.equals("Client updated successfully")) {
            return new ResponseEntity<String>(result, HttpStatus.OK);
        } else {
            return new ResponseEntity<String>(result, HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> deleteClient(@PathVariable Long id) {
        String result = clientService.deleteClient(id);

        if (result.equals("Client deleted successfully")) {
            return new ResponseEntity<String>(result, HttpStatus.OK);
        } else {
            return new ResponseEntity<String>(result, HttpStatus.NOT_FOUND);
        }
    }

}
