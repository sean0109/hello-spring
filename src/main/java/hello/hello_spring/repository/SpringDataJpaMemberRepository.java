package hello.hello_spring.repository;

import hello.hello_spring.domain.Member;
import org.hibernate.mapping.Map;
import org.springframework.context.annotation.Bean;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

// JpaRepository 을 상속하면, spring data jpa가 구현체를 자동으로 만들어주고, 빈에 자동으로 등록해 준다.
public interface SpringDataJpaMemberRepository extends JpaRepository<Member, Long>, MemberRepository  {

    // jpaRepository가 공통으로 구현못한 로직은, 메서드 명명 규칙에 따라 다음과 같이 써주면 내부적으로 쿼리를 만들어준다.
    // select m from Member m where m.name = ?
    // 아래는 명식적으로 MemberRepository를 재정의 해 준 것이지만, 사실 다시 안 써줘도 된다.
    @Override
    Optional<Member> findByName(String name);

    //findByNameAndId(String name, Long id);    --> select m from Member m where m.name = ? and m.id = ?

}
