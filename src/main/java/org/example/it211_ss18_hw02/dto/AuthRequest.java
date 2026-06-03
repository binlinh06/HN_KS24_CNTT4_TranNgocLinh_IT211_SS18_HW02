package org.example.it211_ss18_hw02.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.jspecify.annotations.Nullable;
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class AuthRequest {
    public String username;
    public String password;
}