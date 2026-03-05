package shyamIT.__Spring_Security.Controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import shyamIT.__Spring_Security.Module.Customer;
import shyamIT.__Spring_Security.Repository.CustomerRepo;
import shyamIT.__Spring_Security.Service.CustomerService;

@RestController
public class RestCustomerController {


    @Autowired
    private CustomerRepo customerRepo;


    @Autowired
    private PasswordEncoder pwdEncoder;

    @Autowired
    private AuthenticationManager authManager;

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody Customer c){

        UsernamePasswordAuthenticationToken token = new UsernamePasswordAuthenticationToken(c.getEmail(),c.getPassword());
        try {
            Authentication authenticate = authManager.authenticate(token);

            if (authenticate.isAuthenticated()) {
                return new ResponseEntity<>("Welcome to Ashok IT", HttpStatus.OK);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return new ResponseEntity<>("Invalid Credentials", HttpStatus.BAD_REQUEST);
    }

    @PostMapping("/register")
    public ResponseEntity<String> registerCustomer(@RequestBody Customer c){

          String encodedPwd =pwdEncoder.encode(c.getPassword());
          c.setPassword(encodedPwd);
          customerRepo.save(c);

//        boolean status = customerService.saveCustomer(c);
//        if(status){
//            return new ResponseEntity<>("Success", HttpStatus.CREATED);
//        }else{
//            return new ResponseEntity<>("Failed",HttpStatus.INTERNAL_SERVER_ERROR);
//        }
        return new ResponseEntity<>("Customer Registered", HttpStatus.CREATED);

    }
}
