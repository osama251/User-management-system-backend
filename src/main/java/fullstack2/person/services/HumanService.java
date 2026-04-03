package fullstack2.person.services;

import fullstack2.person.models.Human;
import fullstack2.person.repositories.HumanRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class HumanService {

    private final HumanRepository humanRepository;

    public Human findByName(String name) {
        return humanRepository.getHumanByName(name);
    }

    public Human create(Human human) {
        return humanRepository.save(human);
    }

    public List<Human> findAll(){
        return humanRepository.findAll();
    }

}
