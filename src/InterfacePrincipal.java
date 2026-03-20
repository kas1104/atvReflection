//Conexão com a classe entidade
import classeReflection.entity.ClasseLista;

//Bibliotecas
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;

public class InterfacePrincipal {
    public static void main(String... args) throws InvocationTargetException, NoSuchMethodException, InstantiationException, IllegalAccessException {

        //Varivael que recebe o metodo exibirItens, para retornar os atributos, metodos ou parametros dentro da classe entidade
    Object minhaLista = exibirItens(ClasseLista.class, "Fosforo");

    //Metodo que adiciona um valor novo a List da classe entidade
    adicionarAlista(minhaLista, 10);

        //Mensagem que exibe todos os valores dentro da classe entidade sem a necessidade de instancia-la diretamente
        System.out.println("Os itens dentro da lista é: " + ((ClasseLista) minhaLista).getLista());

    }

    //Função que adiciona valores a List da classe entidade
    private static void adicionarAlista(Object objetoEntidade, Object item) throws NoSuchMethodException, InvocationTargetException, IllegalAccessException {

        //Varivael do tipo Method que recebe os metodos da classe entidade que está sendo referenciada
        Method metodoAdicionarLista = objetoEntidade.getClass().getMethod("getLista");

        //List que chama o metodo getLista para retornar os dados dentro da List lista para poder manipulá-la
        List<Object>Lista = (List<Object>) metodoAdicionarLista.invoke(objetoEntidade);

        //Parametor que adicionar um novo valor a lista
        Lista.add(item);
    }

    private static Object exibirItens(Class listaRefletida, Object... itens) throws NoSuchMethodException, InvocationTargetException, InstantiationException, IllegalAccessException {

        //Lista que irá armazenar os itens dentro da List da classe entidade
        Class[] itensLista = new Class[itens.length];

        //Estrutura de repetição que pegar todos os valores dentro da classe entidade e os atribui a lista itensLista
        for(int x = 0; x < itens.length; x++){
            itensLista[x] = itens[x].getClass();
        }
        //Parametro que recebe os valores dentro do construtor na classe entidade
        Constructor construtorObjeto = listaRefletida.getConstructor(itensLista);

        //Retorna os valores, atributos e parametros da classe entidade
        return construtorObjeto.newInstance(itens);
    }

}
