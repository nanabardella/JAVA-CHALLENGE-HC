package br.com.fiap.service;

import br.com.fiap.dao.ConsultaDao;
import br.com.fiap.dto.ConsultaDto;
import br.com.fiap.dto.ConsultaResponseDto;
import br.com.fiap.models.Consulta;

import java.util.List;

public class ConsultaService {

    private final ConsultaDao dao = new ConsultaDao();

    public boolean cadastrarConsulta(Consulta consulta) {
        if (consulta == null || !consulta.isDataValida()) {
            return false;
        }
        dao.cadastrarConsulta(consulta);
        return true;
    }

    public List<ConsultaResponseDto> listarConsultas() {
        return dao.listarConsultas();
    }

    public ConsultaResponseDto buscarConsulta(int idConsulta) {
        return dao.buscarPorId(idConsulta);
    }

    public void atualizarConsulta(int id, ConsultaDto consulta) {
        dao.alterarConsulta(id, consulta);
    }

    public boolean deletarConsulta(int idConsulta) {
        ConsultaResponseDto existente = dao.buscarPorId(idConsulta);

        if (existente == null) {
            return false;
        }

        dao.deletarConsulta(idConsulta);
        return true;
    }
}
