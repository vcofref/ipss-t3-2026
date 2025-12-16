package cl.ipss.demo_api.controllers;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import cl.ipss.demo_api.models.User;
import cl.ipss.demo_api.repositories.UserRepository;
import cl.ipss.demo_api.security.JwtUtil;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private JwtUtil jwtUtil;

    private BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    //register
    @PostMapping("/register")
    public String register(@RequestBody User user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        userRepository.save(user);

        return "Usuario Agregado correctamente";
    }
    
    //login
    @PostMapping("/login")
    public String login(@RequestBody User loginRequest) {
        Optional<User> useropt = userRepository.findByUsername(loginRequest.getUsername());
        if(useropt.isPresent()){
            User user = useropt.get();
            if(passwordEncoder.matches(loginRequest.getPassword(), user.getPassword())){
                return jwtUtil.generateToken(user.getUsername());
            }
            return "Credenciales Incorrectas";
        }        
        return "Credenciales Incorrectas";
    }
    

}
