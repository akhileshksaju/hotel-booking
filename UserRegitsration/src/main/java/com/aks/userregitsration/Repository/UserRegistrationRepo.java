package com.aks.userregitsration.Repository;

import com.aks.userregitsration.Model.User;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import javax.validation.constraints.Email;
import javax.validation.constraints.NotBlank;

@Repository
public interface UserRegistrationRepo extends MongoRepository<User, ObjectId> {

    boolean existsByEmail(@NotBlank(message = "Email is required") @Email(message = "Invalid email format") String email);
}
