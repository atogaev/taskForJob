package taskforjob.controller;


import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import taskforjob.dto.AuthorizationRequest;
import taskforjob.dto.AuthorizationResponse;
import taskforjob.service.AuthService;

/**
* @author Abduhoshim
* @since 4/10/2025
*/

@RestController
@RequestMapping(path = "api/v1/auth")
@RequiredArgsConstructor
public class AuthorizationController {

    private final AuthService authService;

    @PostMapping("login")
    public ResponseEntity<@NotNull AuthorizationResponse> login(@RequestBody AuthorizationRequest authorizationRequest) {
        return ResponseEntity.ok(authService.login(authorizationRequest));
    }
}
