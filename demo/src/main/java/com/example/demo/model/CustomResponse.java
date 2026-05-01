package com.example.demo.model;

public class CustomResponse {
    private Boolean status;
    private String mensagem;

   
    public CustomResponse() {}
    public CustomResponse(Boolean status, String mensagem) {
        this.status = status;
        this.mensagem = mensagem;
    }

    public Boolean getStatus() { return status; }
    public void setStatus(Boolean status) { this.status = status; }

    public String getMensagem() { return mensagem; }
    public void setMensagem(String mensagem) { this.mensagem = mensagem; }
}