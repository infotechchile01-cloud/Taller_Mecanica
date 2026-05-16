package cl.duoc.DiagnosticoMS.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import cl.duoc.DiagnosticoMS.model.Diagnostico;
import cl.duoc.DiagnosticoMS.repository.DiagnosticoRepository;
import java.util.List;

@Service
public class DiagnosticoService {
    @Autowired

    private DiagnosticoRepository diagnosticoRepository; 

    //Guardar un nuevo Diagnostico
    public Diagnostico guardarDiagnostico(Diagnostico diagnostico) {
        return diagnosticoRepository.save(diagnostico);
    }

    //Listar todos los diagnosticcos
    public List<Diagnostico> listarDiagnosticos() {
        return diagnosticoRepository.findAll();
    }

    //Buscar un diagnostico por id
    public Diagnostico buscarDiagnosticoPorId(Integer id) {
        return diagnosticoRepository.findById(id).
        orElseThrow(() -> new RuntimeException("Diagnostico no encontrado con id: " + id));
    }

    //Buscar un diagnostico por empleadoId
    public List<Diagnostico> buscarDiagnosticosPorEmpleadoId(Integer empleadoId) {
        return diagnosticoRepository.findByEmpleadoId(empleadoId);
    }

    //Eliminar diagnostico por ID
    public void eliminarDiagnostico(Integer id) {

        Diagnostico diagnostico = diagnosticoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Diagnostico no encontrado con ID: " + id));

        diagnosticoRepository.delete(diagnostico);
    }

    //Actualizar un diagnostico por ID
    public Diagnostico actualizarDiagnostico(Integer id, Diagnostico diagnosticoActualizado) {
        Diagnostico diagnosticoExistente = diagnosticoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Diagnostico no encontrado con ID: " + id));

        diagnosticoExistente.setDescripcion(diagnosticoActualizado.getDescripcion());
        diagnosticoExistente.setClienteId(diagnosticoActualizado.getClienteId());
        diagnosticoExistente.setEmpleadoId(diagnosticoActualizado.getEmpleadoId());

        return diagnosticoRepository.save(diagnosticoExistente);
    }  

}