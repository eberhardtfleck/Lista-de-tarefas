// Implemente uma classe ListaTarefas que gerencie uma lista simples de tarefas a fazer.

// Sua classe deve ter os seguintes métodos:
// adicionar(tarefa) - Adiciona uma nova tarefa ao final da lista
// remover(tarefa) - Remove uma tarefa específica da lista
// listar() - Retorna todas as tarefas
// marcar_concluida(tarefa) - Marca uma tarefa como concluída (adicione "finalizada" ao final)
// total() - Retorna o número total de tarefas

import java.util.ArrayList;
import java.util.List;

public class ListaTarefas{
    List<String> lista;

    public ListaTarefas(){
        this.lista = new ArrayList<>();
    }

    public void adicionar(String tarefa){
        this.lista.add(tarefa);
        System.out.println("Tarefa adicionada ao final da lista.");
    }

    public void remover(String tarefa){
        if (this.lista.remove(tarefa)){
            System.out.println("Tarefa removida com sucesso");
            return; 
        }else{
            System.out.println("Tarefa nao encontrada na lista.");
        }
    }

    public void listar(){
        if (this.lista.isEmpty()){
            System.out.println("Nenhuma tarefa na lista.");
            return;
        }
        for (String tarefa : this.lista)
            System.out.println(tarefa);
    }

    public void marcar_concluida(String tarefa){
        if (this.lista.isEmpty()){
            System.out.println("Nenhuma tarefa na lista.");
            return;
        }
        for (int i = 0; i < this.lista.size(); i++){
            if (this.lista.get(i).equals(tarefa)){
                this.lista.set(i, tarefa + " - Finalizada");
                System.out.println("Tarefa marcada como finalizada.");
                return;
            }
        }
        System.out.println("Tarefa nao encontrada na lista.");
    }

    public int total(){
        return this.lista.size();
    }

    public static void main(String[] args){
        ListaTarefas tarefas = new ListaTarefas();

        tarefas.listar();
        tarefas.adicionar("Tarefa 1");
        tarefas.adicionar("Tarefa 2");
        tarefas.remover("Tarefa 1");
        tarefas.remover("Tarefa 3");
        tarefas.listar();
        tarefas.marcar_concluida("Tarefa 2");
        tarefas.marcar_concluida("Tarefa 1");
        tarefas.adicionar("Tarefa 4");
        tarefas.listar();
        System.out.println("Total de tarefas: " + tarefas.total());
    }
}