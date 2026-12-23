package in.shahid.service;

import in.shahid.entity.User;
import in.shahid.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService{

    private UserRepository repo;
    private MailService ser;
    public UserServiceImpl(UserRepository repo, MailService ser){
        this.repo=repo;
        this.ser=ser;
    }

    @Override
    public boolean registerUser(User user) {
        User userSave = repo.save(user);
        String subject="User Registration";
        String body="<h1>Your Account is created by ShahidIT website</h1><br><h2>Welcome To ShahidIT</h2>";
        ser.sendEmail(subject,body,user.getEmail());
        return userSave.getUid()!=null;
    }

    @Override
    public User login(String email, String password) {
        return repo.findByEmailAndPassword(email,password);
    }

    @Override
    public boolean emailExists(String email) {
        return repo.findByEmail(email)!=null;
    }


    @Override
    public boolean forgetPwd(String email, String newPassword) {
        User byEmail = repo.findByEmail(email);
        if(byEmail!=null){
            byEmail.setPassword(newPassword);
            repo.save(byEmail);
            return true;
        }
        return false;
    }

}
