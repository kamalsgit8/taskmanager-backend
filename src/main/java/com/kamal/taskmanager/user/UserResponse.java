package com.kamal.taskmanager.user;

public record UserResponse(Long id, String email) {
}


//Why: it controls what leaves the API. The password hash must never be sent back, even hashed.