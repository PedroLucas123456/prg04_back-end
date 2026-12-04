package br.com.ifba.infrastructure.exception;

import java.time.LocalDateTime;
import java.util.List;

public class ValidationErrorResponse extends ErrorResponse {

    private List<CampoErro> campos;

    public ValidationErrorResponse() {
    }

    public ValidationErrorResponse(LocalDateTime timestamp, int status,
                                   String error, String message, String path,
                                   List<CampoErro> campos) {
        super(timestamp, status, error, message, path);
        this.campos = campos;
    }

    public List<CampoErro> getCampos() {
        return campos;
    }

    public void setCampos(List<CampoErro> campos) {
        this.campos = campos;
    }

    // Detalhe de cada campo que falhou: qual campo e por quê
    public record CampoErro(String campo, String mensagem) {
    }
}
