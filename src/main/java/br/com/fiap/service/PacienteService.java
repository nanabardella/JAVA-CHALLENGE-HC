package br.com.fiap.service;

import br.com.fiap.dao.PacienteDao;
import br.com.fiap.models.Paciente;

import java.util.List;

public class PacienteService {

    private PacienteDao pacienteDao = new PacienteDao();

    public void cadastrarPaciente(Paciente paciente) {
        pacienteDao.cadastrarPaciente(paciente);
    }

    public void atualizarPaciente(Paciente paciente) {
        pacienteDao.atualizarPaciente(paciente);
    }

    public void deletarPaciente(int idPaciente) {
        pacienteDao.deletarPaciente(idPaciente);
    }

    public Paciente buscarPacientePorId(int idPaciente) {
        return pacienteDao.buscarPorId(idPaciente);
    }

    public List<Paciente> listarTodosPacientes() {
        return pacienteDao.listarPacientes();
    }
}
