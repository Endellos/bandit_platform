package be.kdg.integ5.user.adaptor.out.db.in.web;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/user")
public class UserController {




    //http://localhost:8092/api/user
    @GetMapping
    public String hello() {
        return "Hello, User!";
    }



    //player
    public ResponseEntity<HttpStatus> addNewUser() {
        return new ResponseEntity<>(HttpStatus.CREATED);
    }

    //player
    public ResponseEntity<HttpStatus> updateUser() {
        return new ResponseEntity<>(HttpStatus.OK);
    }

    //player
    public ResponseEntity<HttpStatus> fetchUserProfile() {
        return new ResponseEntity<>(HttpStatus.OK);
    }




}