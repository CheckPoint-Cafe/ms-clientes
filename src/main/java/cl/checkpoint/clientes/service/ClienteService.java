package cl.checkpoint.clientes.service;

import cl.checkpoint.clientes.model.Cliente;
import cl.checkpoint.clientes.repository.ClienteRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@Transactional
public class ClienteService {
    private final ClienteRepository repo;

    public ClienteService(ClienteRepository repo) {
        this.repo = repo;
    }

    @Transactional(readOnly = true)
    public List<Cliente> listar() {
        return repo.findAll();
    }

    @Transactional(readOnly = true)
    public Cliente obtener(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Cliente " + id + " no encontrado"));
    }

    public Cliente crear(Cliente item) {
        return repo.save(item);
    }

    /** PUT: reemplaza todos los datos del cliente (el cuerpo ya viene validado). */
    public Cliente actualizar(Long id, Cliente item) {
        Cliente actual = obtener(id);
        actual.setNombre(item.getNombre());
        actual.setCorreo(item.getCorreo());
        actual.setTelefono(item.getTelefono());
        return repo.save(actual);
    }

    public void eliminar(Long id) {
        repo.delete(obtener(id));
    }
}
