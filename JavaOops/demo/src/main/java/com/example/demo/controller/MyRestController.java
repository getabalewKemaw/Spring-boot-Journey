// package com.example.demo.controller;

// import org.springframework.security.core.userdetails.User;
// import org.springframework.web.bind.annotation.DeleteMapping;
// import org.springframework.web.bind.annotation.GetMapping;
// import org.springframework.web.bind.annotation.PathVariable;
// import org.springframework.web.bind.annotation.RequestMapping;
// import org.springframework.web.bind.annotation.RestController;

// @RestController
// @RequestMapping("/api")
// public class MyRestController  {
//     private final UserRepo userRepo;
//     private final CustomRepo customRepo;
//     // constructor creation 
//     public MyRestController(UserRepo userRepo,CustomRepo customRepo){
//         this.userRepo=userRepo;
//         this.customRepo=customRepo;
//     } 

//     //get all users  with there respective id usifn the methid called path variablen
//     @GetMapping("/{userId}")
//     public User getUser(@PathVariable Long  userId){
//         return this.userRepo.findById(userId).get().orElseThrow(() -> new IllegalArgumentException("Invalid user ID: "+userId));
//     }

//     // get all the customers details   using userID/customers
//     @GetMapping("/{userId}/customers")
// public List<Customer> getUserCustomers(@PathVariable Long userId){
//     		return this.userRepo.findById(userId).map(this.customerRepo::findByUser).get();

// }
// @DeleteMapping("/{userId}")
// public void deleteUser(@PathVariable long userId) {
// 	this.userRepo.deleteById(userId);
// }
// }
