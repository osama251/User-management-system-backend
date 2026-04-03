package fullstack2.person.repositories;

import fullstack2.person.models.Human;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HumanRepository extends JpaRepository<Human,Long> {


    Human getHumanByName(String name);
}
