package org.example.aicaracter;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class AiCharacterService {
    private final AiCharacterRepository repository;

    public AiCharacterService(AiCharacterRepository repository) {
        this.repository = repository;
    }

    public List<AiCharacter> listAll() {
        return repository.findAll();
    }

    public AiCharacter save(AiCharacter c) {
        return repository.save(c);
    }
}
