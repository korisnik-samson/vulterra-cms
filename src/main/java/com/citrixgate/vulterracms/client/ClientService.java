package com.citrixgate.vulterracms.client;

import com.citrixgate.vulterracms.common.ConflictException;
import com.citrixgate.vulterracms.common.NotFoundException;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.NonNull;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ClientService {

    private final ClientRepository clientRepository;

    public List<ClientResponse> getAllClients() {
        return clientRepository.findALlByOrderByNameAsc().stream()
                .map(ClientResponse::from)
                .toList();
    }

    public ClientResponse getClientById(UUID id) {
        return ClientResponse.from(find(id));
    }

    @Transactional
    public ClientResponse createClient(@NonNull ClientRequest clientRequest) {
        requireFreeSlug(clientRequest.slug());

        Client client = new Client();
        apply(clientRequest, client);

        return ClientResponse.from(clientRepository.saveAndFlush(client));
    }

    @Transactional
    public ClientResponse update(UUID id, @NonNull ClientRequest req) {
        Client client = find(id);

        if (!Objects.equals(req.version(), client.getVersion()))
            throw new ConflictException("This client was changed since you opened it. Reload and try again.");

        if (!client.getSlug().equals(req.slug())) requireFreeSlug(req.slug());

        apply(req, client);

        return ClientResponse.from(clientRepository.saveAndFlush(client));
    }

    @Transactional
    public void delete(UUID id) {
        Client client = find(id);

        if (clientRepository.hasProducts(id))
            throw new ConflictException("This client still has products. Delete or reassign them first.");

        clientRepository.delete(client);
    }

    private @NonNull Client find(UUID id) {
        return clientRepository.findById(id).orElseThrow(() -> new NotFoundException("Client not found"));
    }

    private void requireFreeSlug(String slug) {
        if (clientRepository.existsBySlug(slug)) throw new ConflictException("Slug is already in use");
    }

    private void apply(@NonNull ClientRequest req, @NonNull Client c) {
        c.setSlug(req.slug());
        c.setName(req.name());
        c.setIndustry(req.industry());
        c.setWebsite(req.website());
        c.setLogoUrl(req.logoUrl());
        c.setPublicVisible(Boolean.TRUE.equals(req.publicVisible()));
    }
}
