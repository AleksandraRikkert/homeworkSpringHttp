import lombok.*;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Todo {

    private Integer userId;
    private Integer id;
    private String title;
    private Boolean completed;

}
