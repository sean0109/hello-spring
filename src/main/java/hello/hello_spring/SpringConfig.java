package hello.hello_spring;

import hello.hello_spring.aop.TimeTraceAop;
import hello.hello_spring.repository.*;
import hello.hello_spring.service.MemberService;
import jakarta.persistence.EntityManager;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import javax.sql.DataSource;

// 수동으로 의존 주입 설정
@Configuration
public class SpringConfig {

/*
    //---------------------- 방식 1 시작

    private DataSource dataSource;  // DataSourc와 connection 객체를 이용한 고전 방식 또는 JdbcTemplate 방식

    private final EntityManager em; // 순수 JPA 사용할 경우

    @Autowired
    public SpringConfig(DataSource dataSource, EntityManager em) {
        this.dataSource = dataSource;
        this.em = em;
    }

    @Bean
    public MemberService memberService() {
        return new MemberService(memberRepository());
    }

    @Bean
    public MemberRepository memberRepository() {
        //return new MemoryMemberRepository();
        //return new JdbcMemberRepository(dataSource);
        //return new JdbcTemplateMemberRepository(dataSource);
        //return new JpaMemberRepository(em);
    }

    //---------------------- 방식 1 끝
*/


    //---------------------- 방식 2 : Spring JPA 시작

    private MemberRepository memberRepository;

    @Autowired
    public SpringConfig(MemberRepository memberRepository) {
        // 이때 무엇을 주입하느냐? 스프링컨테이너가 JpaRepository를 상속받은 구현체를 찾는다.
        // 즉 우리가 만들어 놓은 SpringDataJpaMemberRepository.java가 자동으로 Bean이 된다.
        this.memberRepository = memberRepository;

    }

    @Bean
    public MemberService memberService() {
        return new MemberService(memberRepository);
    }

    //---------------------- 방식 2 : Spring JPA 끝
        
    // @component 스캔을 TimeTraceAop클래스에 달았으므로, 해당 빈은 주석
    /*@Bean
    public TimeTraceAop timeTraceAop() {
        return new TimeTraceAop();
    }*/

}
