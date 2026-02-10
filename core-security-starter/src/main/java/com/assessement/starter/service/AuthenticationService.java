package com.assessement.security.service;

import com.assessement.security.dto.AuthenticationRequest;
import com.assessement.security.dto.AuthenticationResponse;

public interface AuthenticationService {
    AuthenticationResponse login(AuthenticationRequest request);
}
