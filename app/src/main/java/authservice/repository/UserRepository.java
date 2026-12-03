package authservice.repository;

import authservice.entities.UserInfo;
import org.springframework.data.repository.CrudRepository;

public interface UserRepository extends CrudRepository<UserInfo, Long> {

    public UserInfo findByUsername(String username);

}
