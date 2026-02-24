package Model;

import Record.RecordCep;

public class Endereco {
    private String cep;
    private String logradouro;
    private String bairro;
    private String localidade;
    private String uf;

    // Construtor
    public Endereco(RecordCep recordCep){
        this.cep = recordCep.cep();
        this.uf = recordCep.uf();
        this.bairro = recordCep.bairro();
        this.logradouro = recordCep.logradouro();
        this.localidade = recordCep.localidade();
    }

    @Override
    public String toString() {
        return  logradouro+" - "+bairro+", "+ localidade +" - "+uf+", "+cep;
    }
}