package br.com.senai.s042.client;

import br.com.senai.s042.exception.CEPNãoencontrado;
import br.com.senai.s042.model.Endereco;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import org.apache.http.client.fluent.Request;

import java.io.IOException;

public class viaCepClient {
    public static Endereco getEndereco(String cep) throws IOException {
        String url = "https://viacep.com.br/ws/" + cep + "/json/";
        try {
            String jsonReponse = Request.Get(url)
                    .connectTimeout(1000)
                    .socketTimeout(1000)
                    .execute()
                    .returnContent()
                    .asString();

            JsonObject jsonObject = JsonParser.parseString(jsonReponse).getAsJsonObject();
            if (jsonObject.has("erro") && jsonObject.get("erro").getAsBoolean()) {
                throw new CEPNãoencontrado("Este cep não existe na base de dados!!!");
            }
            Gson gson = new Gson();
            return gson.fromJson(jsonReponse, Endereco.class);

        } catch (IOException e) {
            throw new IOException("Erro de 1/0 " + e.getMessage());

        }
    }
}