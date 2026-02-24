import Model.ListarEndereco;
import Service.ServiceCep;
import com.google.gson.Gson;

import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Scanner;

public class Main {
    public static void main (String[] args) throws IOException {
        Scanner scan = new Scanner(System.in);

        ListarEndereco lista = new ListarEndereco();
        ServiceCep service = new ServiceCep(lista);

        while (true){
            System.out.print("Informe o CEP de busca: ");
            String cep = scan.nextLine();

            if(cep.equalsIgnoreCase("sair")) break;

            service.buscarCep(cep);
        }
        System.out.println("\nLista de CEP consultados:");
        lista.listarEnderecos();

        System.out.println("Deseja gerar um arquivo com os dados em json? (sim/não)");
        String arquivo = scan.next();
        if (arquivo.equalsIgnoreCase("sim")){
            Path pasta = Paths.get("Docs");

            if (!Files.exists(pasta)) {
                Files.createDirectories(pasta);
            }

            Path arquivoJson = pasta.resolve("ConsultaCEP.json");

            try (FileWriter escrita = new FileWriter(arquivoJson.toFile())) {
                Gson gson = new Gson();
                escrita.write(gson.toJson(lista));
            }
        }
    }

}
