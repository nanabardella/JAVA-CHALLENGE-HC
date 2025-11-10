package br.com.fiap.service;

import br.com.fiap.dao.FeedbackDao;
import br.com.fiap.dto.FeedbackCadastroDto;
import br.com.fiap.enums.TipoAvaliacaoEnum;
import br.com.fiap.models.Feedback;

import java.util.List;

public class FeedbackService {

    private FeedbackDao dao = new FeedbackDao();

    public void cadastrarFeedback(int idPaciente, FeedbackCadastroDto feedback) {
        dao.cadastrarFeedback(feedback, idPaciente);
    }

    public Feedback buscarFeedback(int idFeedback) {
        return dao.buscarPorId(idFeedback);
    }

    public List<Feedback> listarPorPaciente(int idPaciente) {
        return dao.listarPorPaciente(idPaciente);
    }

    public boolean atualizarFeedback(int idFeedback, TipoAvaliacaoEnum tipoAvaliacao, String comentario) {
        dao.atualizarFeedback(idFeedback, tipoAvaliacao, comentario);
        return false;
    }

    public boolean deletarFeedback(int idFeedback) {
        dao.deletarFeedback(idFeedback);
        return false;
    }

    public void deletarFeedbacksPorPaciente(int idPaciente) {
        dao.deletarFeedbacksPorPaciente(idPaciente);
    }
}
