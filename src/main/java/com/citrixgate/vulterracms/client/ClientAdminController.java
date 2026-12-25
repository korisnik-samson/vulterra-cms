package com.citrixgate.vulterracms.client;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/admin/clients")
@RequiredArgsConstructor
public class ClientAdminController {

    private final ClientService service;

    @GetMapping
    List<ClientResponse> list() { return service.getAllClients(); }

    @GetMapping("/{id}")
    ClientResponse get(@PathVariable UUID id) { return service.getClientById(id); }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    ClientResponse create(@Valid @RequestBody ClientRequest req) { return service.createClient(req); }

    @PutMapping("/{id}")
    ClientResponse update(@PathVariable UUID id, @Valid @RequestBody ClientRequest req) {
        return service.update(id, req);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    void delete(@PathVariable UUID id) { service.delete(id); }
}