package in.shahid.controller;

import in.shahid.entity.User;
import in.shahid.service.UserService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class UserController {

    private UserService service;
    public UserController(UserService service){
        this.service=service;
    }

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("user",new User());
        return "login";
    }
    @GetMapping("/login")
    public String loginPage(Model model){
        model.addAttribute("user",new User());
        return "login";
    }

    @GetMapping("/register")
    public String registerPage(Model model){
        model.addAttribute("user",new User());
        return "register";
    }

    @GetMapping("/forgot-password")
    public String forgotPasswordPage(Model model) {
        model.addAttribute("user",new User());
        return "forgot-password";
    }

    @PostMapping("/register")
    public String saveRegister(User user, Model model){
        boolean emailcheck = service.emailExists(user.getEmail());

        if(emailcheck){
            model.addAttribute("emsg","Email Already Exists");
            model.addAttribute("user",new User());
            return "register";
        }

        boolean isSaved = service.registerUser(user);
        if(isSaved){
            model.addAttribute("smsg","Registration Successful. Please Login.");
        }else {
            model.addAttribute("emsg","Registration Failed");
        }
        model.addAttribute("user",new User());
        return "register";
    }

    @PostMapping("/login")
    public String login(User user, Model model, HttpSession session) {

        User dbUser = service.login(user.getEmail(), user.getPassword());

        if (dbUser != null) {

            session.setAttribute("loggedInUser", dbUser);

            return "success";

        } else {

            model.addAttribute("emsg", "Invalid Email or Password");
            model.addAttribute("user", new User());

            return "login";
        }
    }

    @PostMapping("/forgot-password")
    public String forgotPassword(
            @RequestParam String email,
            @RequestParam String newPassword,
            Model model) {

        boolean updated = service.forgetPwd(email, newPassword);

        if (updated) {
            model.addAttribute("smsg",
                    "Password updated successfully. Please login.");
            model.addAttribute("user",new User());
            return "login";
        }else {
            model.addAttribute("emsg",
                    "Email not found.");
            model.addAttribute("user",new User());

            return "forgot-password";
        }
    }

    @GetMapping("/logout")
    public String logOut(HttpSession session){
        session.invalidate();
        return "redirect:/login";
    }
}
