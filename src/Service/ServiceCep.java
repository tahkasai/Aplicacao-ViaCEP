package Service;

import Client.ClientCep;
import Model.Endereco;
import Model.ListarEndereco;
import Record.RecordCep;
import com.google.gson.Gson;

public class ServiceCep {
    private final ClientCep cliente = new ClientCep();
    private ListarEndereco listarEndereco = new ListarEndereco();

    public ServiceCep(ListarEndereco listarEndereco){
        this.listarEndereco = listarEndereco;
    }

    public void buscarCep(String cep){
        try {
            //Teste para ver se está buscando
            String json = cliente.buscarCEP(cep);

            // Adicionando as informações do json no record
            Gson gson = new Gson();
            RecordCep recordCep = gson.fromJson(json, RecordCep.class);

            // Instanciando o record ao modelo Cep
            Endereco endereco = new Endereco(recordCep);
            System.out.println(endereco);

            // Adicionando endereço a lista

            listarEndereco.adicionar(endereco);

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
