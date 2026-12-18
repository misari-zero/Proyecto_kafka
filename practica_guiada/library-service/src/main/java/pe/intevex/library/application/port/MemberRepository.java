package pe.intevex.library.application.port;

import org.springframework.stereotype.Repository;
import pe.intevex.library.domain.Member;

import java.util.List;
import java.util.Optional;

@Repository
public interface MemberRepository {

    List<Member> findAll();

    Optional<Member> findById(String id);
}
