package in.shahid.service;

import in.shahid.entity.User;

public interface UserService {
    public boolean registerUser(User user);
    public User login(String email, String password);

    public boolean emailExists(String email);

    boolean forgetPwd(String email, String newPassword);
}
