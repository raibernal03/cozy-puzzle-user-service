package com.user.user_service.controllers;

import com.user.user_service.dto.PointsAwardRequestDTO;
import com.user.user_service.dto.UserRequestDTO;
import com.user.user_service.dto.UserResponseDTO;
import com.user.user_service.models.User;
import com.user.user_service.repository.UserRepository;
import com.user.user_service.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("api/user")
public class UserController {
    @Autowired
    private UserRepository userRepository;

    private final UserService userService;

   /*
   //getting user by exact name or getting all users
    @GetMapping
    public List<User> getAllUsers(@RequestParam Optional<String> username){
        if(username.isPresent()){
            return this.userRepository.findByUsernameContaining(username.get());
        }
        else{
            return this.userRepository.findAll();
        }
    }

    //getting user by ID
    @GetMapping("{id}")
    public User getUserById(@PathVariable Long id){
        Optional<User> user = this.userRepository.findById(id);

        if (user.isPresent()){
            return user.get();
        } else{
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Could not find user with that ID");
        }
    }
    */

    public UserController(UserService userService) {
        this.userService = userService;
    }

    // Get all users or search by username
    @GetMapping
    public List<UserResponseDTO> getAllUsers(
            @RequestParam(required = false) String username) {

        return userService.getAllUsers(username);
    }

    // Get user by ID
    @GetMapping("{id}")
    public UserResponseDTO getUserById(@PathVariable Long id) {
        return userService.getUserById(id);
    }

    /*
    // Adding new user
    @PostMapping
    @ResponseStatus(value = HttpStatus.CREATED)
    public User createUser(@RequestBody User user){
        return this.userRepository.save(user);
    }*/

    @PostMapping
    @ResponseStatus(value = HttpStatus.CREATED)
    public UserResponseDTO createUser(
            @RequestBody UserRequestDTO request) {

        return userService.createUser(request);
    }



    /*// Updating user's level
    @PutMapping("{id}")
    public User updateUser(@RequestBody User user, @PathVariable Long id){
        Optional<User> userToUpdate = this.userRepository.findById(id);

        if (userToUpdate.isEmpty()){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found");
        }

        userToUpdate.get().setLevel(user.getLevel());
        return this.userRepository.save(userToUpdate.get());
    }*/


    // Award points to a player
    @PostMapping("{id}/points")
    public UserResponseDTO awardPoints(
            @PathVariable Long id,
            @RequestBody PointsAwardRequestDTO request) {

        return userService.awardPoints(id, request);
    }


    // DELETE user
    @DeleteMapping("{id}")
    @ResponseStatus(value = HttpStatus.NO_CONTENT)
    public void deleteUser(@PathVariable Long id){
        if (!userRepository.existsById(id)){
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "User not found"
            );
        }

        userRepository.deleteById(id);
    }
}
