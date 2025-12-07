package hello.springmvc.basic;

import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j //Logger 객체를 만들지 않아도 된다.
@RestController //Rest Api용, view동작을 거치지 않고 해당 데이터를 담아 보낸다.
public class LogTestController {

    //private final Logger log = LoggerFactory.getLogger(getClass());
    //private final Logger log = LoggerFactory.getLogger(LogTestController.class);

    //@RequestMapping("/log-test")
    @GetMapping("/log-test")
    public String logTest(){
        String name = "Spring";

        //로그 레벨 trace > debug > info, warn, error
        //properties를  통해 찍히는 log의 범위를 설정할 수 있다, 기본값은 info 범위
        //log.level.프로젝트 명 =
        log.trace("trace log={}", name);
        log.debug("debug log={}", name);
        log.info("info log={}", name);
        log.warn("warn log={}", name);

        //{}와 +의 차이, +는 해당 메서드가 실행이 안되어도 해당 문자열을 리소스로 들고 있기 때문에 자원의 누수가 발생
        //log.error("error log=" + name);

        log.error("error log={}", name);

        return "ok";
    }
}
