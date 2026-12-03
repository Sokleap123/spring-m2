package kh.edu.istad.restapim2.init;

import jakarta.annotation.PostConstruct;
import kh.edu.istad.restapim2.model.User;
import kh.edu.istad.restapim2.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Component
@Slf4j
@RequiredArgsConstructor
public class UserInitialization {

    private final UserRepository userRepository;

    @PostConstruct
    void init() {
        log.info("Initialization user data...");

         //1
//         User user = new User();
//         user1.setUsername("Administration");
//         user1.setUsername("Admin");
//         user1.setPassword("qwer");
//         user1.setIsActive(true);

         User user2 = new User();
         user2.setName("John Doe");
         user2.setUsername("john");
         user2.setPassword("qwer");
         user2.setIsActive(true);

         User user3 = new User();
         user3.setName("Jane Doe");
         user3.setUsername("jane");
         user3.setPassword("qwer");
         user3.setIsActive(true);
         User user4 = new User();
         user4.setName("Alice Smith");
         user4.setUsername("alice");
         user4.setPassword("qwer");
         user4.setIsActive(true);

         User user5 = new User();
         user5.setName("Bob Johnson");
         user5.setUsername("bob");
         user5.setPassword("qwer");
         user5.setIsActive(true);
//      start saving into database
         if (userRepository.count() == 0) {
//             userRepository.save(user1);
             userRepository.save(user2);
             userRepository.save(user3);
             userRepository.save(user4);
             userRepository.save(user5);
         }
     }
}
