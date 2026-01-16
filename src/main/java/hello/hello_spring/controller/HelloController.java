package hello.hello_spring.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.Arrays;
import java.util.List;

@Controller
public class HelloController {

    @GetMapping("hello")
    public String hello(Model model) {
        model.addAttribute("data", "spring!!");
        return "hello";
    }

    @GetMapping("hello-mvc")
    public String helloMvc(@RequestParam("name") String name, Model model) {
       
        model.addAttribute("name", name);
        return "hello-template";
    }

    @GetMapping("hello-string")
    @ResponseBody
    public String hellloString(@RequestParam("name") String name) {

        // @ResponseBody를 사용하면 뷰 리졸버(viewResolver)를 사용하지 않음
        // 대신에 HTTP의 BODY에 문자 내용을 직접 반환 ( HTML BODY TAG를 말하는 것이 아님 )

        return  "hello " + name;    // "hello spring"
    }

    static class Hello{
        private String name;

        public Hello(String name) {
            this.name = name;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }
    }

    @GetMapping("hello-api")
    @ResponseBody
    private Hello helloApi(@RequestParam("name") String name) {
        Hello hello = new Hello(name);

        /*
        httpMessageConverter 에서 변환 처리
        객체일 경우 JsonConverter 작동
        문자일 경우 StringConverter 작동
        기본 객체 처리 : 'MappingJackson2HttpMessageConverter' => 객체를 json으로 바꿔주는 라이브러리
        */

        return hello;
    }

    @GetMapping("hello-api-list")
    @ResponseBody
    private List helloApiList(@RequestParam("name") String name) {
        System.out.println("리스트 형식 데이터 반환");
        Hello hello = new Hello("Sean");
        Hello hello2 = new Hello("test");
        Hello hello3 = new Hello(name);

        List<Hello> helloList =  Arrays.asList(hello ,hello2, hello3);
        return helloList;
    }
}
