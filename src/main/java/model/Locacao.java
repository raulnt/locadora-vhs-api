package model;

public class Locacao {

    private Integer id;
    private Integer clienteId;
    private String dataLocacao;
    private String dataDevolucao;

    public Locacao() {
    }

    public Locacao(
            Integer id,
            Integer clienteId,
            String dataLocacao,
            String dataDevolucao
    ) {
        this.id = id;
        this.clienteId = clienteId;
        this.dataLocacao = dataLocacao;
        this.dataDevolucao = dataDevolucao;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getClienteId() {
        return clienteId;
    }

    public void setClienteId(Integer clienteId) {
        this.clienteId = clienteId;
    }

    public String getDataLocacao() {
        return dataLocacao;
    }

    public void setDataLocacao(String dataLocacao) {
        this.dataLocacao = dataLocacao;
    }

    public String getDataDevolucao() {
        return dataDevolucao;
    }

    public void setDataDevolucao(String dataDevolucao) {
        this.dataDevolucao = dataDevolucao;
    }
}