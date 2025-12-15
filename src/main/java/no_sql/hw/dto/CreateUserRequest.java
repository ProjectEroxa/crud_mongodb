package no_sql.hw.dto;

import org.jetbrains.annotations.NotNull;

public class CreateUserRequest {
    @NotNull
    private final String id;
    @NotNull
    private final String email;
    @NotNull
    private final String name;
    @NotNull
    private final String password;

    public CreateUserRequest(String id, String email, String name, String password) {
        this.id = id;
        this.email = email;
        this.name = name;
        this.password = password;
    }


    public String getId() {
        return id;
    }

    public String getEmail() {
        return email;
    }

    public String getName() {
        return name;
    }

    public String getPassword() {
        return password;
    }
}
