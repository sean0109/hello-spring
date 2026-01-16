import java.util.*;
import java.util.function.Consumer;
import java.util.function.Function;

public class FreeNote {

    // java 8
    public static void main(String[] args) {
        // ctrl + shift + T 누르면 테스트 실행 : 테스트 패키지에 테스트 코드 작성

        System.out.println("Hello World");

        Function<String, Integer> f = Integer::parseInt;
        Integer i =  f.apply("3");
        System.out.println(i);

        Consumer<String> f_2 = System.out::println;
        Function <int[], Integer> f_3 = x -> x.length;

        Map<String, String> testMap = new HashMap();
        Collection test = testMap.values();

        testMap.put("test_1", "value_1");
        testMap.put("test_2", "test_2");
        testMap.put("test_3", "value_3");
        testMap.put("test_4", "value_4");

        
        // 단축키 정리
        // ctrl + shift + P => 반환 타입 보기
        testMap.values();
        // ctrl + alt + v => 반환타입 바로 작성
        Optional<String> result = testMap.values().stream().filter(s -> "value_4".equals(s)).findAny();
        result.ifPresent(System.out::println);
    }
    // /** + Enter => 메소드 주석 형식 탄생
    /**
     * 
     * @param count
     */
    public static void testMethod(int count){

    }
}
