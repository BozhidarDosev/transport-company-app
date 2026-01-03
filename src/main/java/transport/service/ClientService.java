package transport.service;

import transport.model.dto.client.ClientCreateRequest;
import transport.model.entity.Client;
import transport.model.entity.Company;
import transport.repository.ClientRepository;
import transport.repository.CompanyRepository;
import transport.validation.ValidationHelper;

import java.util.List;

public class ClientService {

    private final ClientRepository clientRepository = new ClientRepository();
    private final CompanyRepository companyRepository = new CompanyRepository();

    public void createClient(ClientCreateRequest request) {
        ValidationHelper.validate(request);

        Company company = companyRepository.findById(request.getCompanyId());
        if (company == null) {
            throw new IllegalArgumentException("Company not found");
        }

        Client client = new Client(request.getName(), company);
        clientRepository.save(client);
    }

    public List<Client> getAllClients() {
        return clientRepository.findAll();
    }

    public void markClientPaid(Long clientId) {
        Client client = clientRepository.findById(clientId);
        if (client == null) {
            throw new IllegalArgumentException("Client not found");
        }

        client.markPaid();
        clientRepository.update(client);
    }

    public void deleteClient(Long clientId) {
        Client client = clientRepository.findById(clientId);
        if (client == null) {
            throw new IllegalArgumentException("Client not found");
        }

        clientRepository.delete(client);
    }
}
