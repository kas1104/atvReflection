package classeReflection.entity;

//Bibliotecas
import java.util.ArrayList;
import java.util.List;

public class ClasseLista {
    //Atributos dentro da classe entidade
    private List<Object> lista = new ArrayList<>();

    //Construtor da classe que recebe um valor da classe principal e adiciona a List
    public ClasseLista(String nome){
        lista.add(nome);
    }

    //Função que retorna todos os valores dentro da lista
    public List<Object> getLista() {
        return lista;
    }

}
