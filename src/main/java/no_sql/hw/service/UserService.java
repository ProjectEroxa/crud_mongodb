package no_sql.hw.service;

import no_sql.hw.model.User;
import no_sql.hw.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    //сохранить
    public void create(User user) {
        userRepository.save(user);
    }

    //вернуть все
    public List<User> getAll() {
        return userRepository.findAll();
    }

    //обновить
    public User update(String id, User user) {
        user.setId(id);
        return userRepository.save(user);
    }
    //удалить
    public void delete(String id){
        userRepository.deleteById(id);
    }
}
