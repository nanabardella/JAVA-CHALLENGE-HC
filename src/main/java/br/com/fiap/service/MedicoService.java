package br.com.fiap.service;

import br.com.fiap.dao.MedicoDao;
import br.com.fiap.models.Medico;

import java.util.List;

public class MedicoService {

    private final MedicoDao dao = new MedicoDao();

    public void cadastrarMedico(Medico medico) {
        dao.cadastrarMedico(medico);
    }

    public List<Medico> listarMedicos() {
        return dao.listarMedicos();
    }

    public Medico buscarMedico(int idMedico) {
        return dao.buscarPorId(idMedico);
    }

    public void atualizarMedico(Medico medico) {
        dao.atualizarMedico(medico);
    }

    public void deletarMedico(int idMedico) {
        dao.deletarMedico(idMedico);
    }
}
