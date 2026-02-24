package Model;

import java.util.ArrayList;
import java.util.List;

public class ListarEndereco {
    private final List<Endereco> listaEnderecos = new ArrayList<>();

    public void adicionar(Endereco endereco) {
        if (endereco == null) {
            throw new IllegalArgumentException("CEP não pode ser nulo");
        }
        listaEnderecos.add(endereco);
    }

    public void listarEnderecos(){
        for(Endereco endereco: listaEnderecos){
            System.out.println(endereco);
        }
    }


}
