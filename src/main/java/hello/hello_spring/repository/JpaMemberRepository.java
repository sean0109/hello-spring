package hello.hello_spring.repository;

import hello.hello_spring.domain.Member;
import jakarta.persistence.EntityManager;

import java.util.List;
import java.util.Optional;

public class JpaMemberRepository implements MemberRepository {
    // JPA 를 쓰려면 엔터티 매니저를 주입 받아야한다.
    private final EntityManager em; // JPA는 엔터티 매니저로 모든것이 동작한다. build.gradle에서 받은 라이브러리에서 스프링부트가 자동으로 엔터티 매니저라는 것을 생성해 준다.

    public JpaMemberRepository(EntityManager em) {
        this.em = em;
    }

    @Override
    public Member save(Member member) {
        em.persist(member); // 자기가 알아서 다 해줌
        return member;
    }

    @Override
    public Optional<Member> findById(Long id) {
        // 특정 pk로 단건을 찾는것은 EntityManager 에서 쉽게 처리 가능
        Member member = em.find(Member.class, id);
        return Optional.ofNullable(member);
    }

    @Override
    public Optional<Member> findByName(String name) {
        // pk로 찾는 것이 아니거나 여러 데이터가 뽑아진다면 createQuery로 가능
        List<Member> result = em.createQuery("select m from Member m where m.name = :name", Member.class)
                .setParameter("name", name)
                .getResultList();

        return result.stream().findAny();
    }

    @Override
    public List<Member> findAll() {
        // 객체를 대상으로 쿼리를 날림  ( 객체 자체를 꺼냄 m )
        return em.createQuery("select m from Member m", Member.class)
                .getResultList();
    }
}
