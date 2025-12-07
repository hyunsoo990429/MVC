package hello.springmvc.basic;

import lombok.Data;

@Data //getter, setter, ToString, EqualsAndHashCode, RequiredArgsConstructor 어노테이션 포함
public class HelloData {
    private String username;
    private int age;
}
