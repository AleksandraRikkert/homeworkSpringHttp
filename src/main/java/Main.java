import com.fasterxml.jackson.databind.ObjectMapper;

public class Main {
    public static void main(String[] args) {

        Todo todoOne = Todo.builder()
            .title("do homework")
            .completed(true)
            .build();
        Todo todoChange = Todo.builder()
            .title("change ToDo")
            .completed(true)
            .build();

        TodoClient todoClient = new TodoClient();

        todoClient.get();
        todoClient.post(todoOne);
        todoClient.put(todoChange);
        todoClient.delete();

    }
}
