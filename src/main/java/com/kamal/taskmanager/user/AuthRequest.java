package com.kamal.taskmanager.user;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record AuthRequest(@Email @NotBlank String email, @NotBlank @Size(min=8) String password) {

}


// Why: a record is a short immutable data holder, ideal for request bodies.
//A separate request class also means clients can't set fields like id directly, which they could if we accepted the User entity.