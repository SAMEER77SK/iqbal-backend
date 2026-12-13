package MdAllama.Iqbal.service;

import MdAllama.Iqbal.dto.LoginRequest;
import MdAllama.Iqbal.dto.TokenResponse;

public interface AuthService {
    TokenResponse login(LoginRequest request);
}