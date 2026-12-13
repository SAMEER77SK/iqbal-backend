package MdAllama.Iqbal.controller;

import MdAllama.Iqbal.dto.*;
import MdAllama.Iqbal.service.AdminService;
import MdAllama.Iqbal.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
public class AdminController {

    private final AuthService authService;
    private final AdminService adminService;

    @PostMapping("/login")
    public TokenResponse login(@Valid @RequestBody LoginRequest request) {
        return authService.login(request);
    }

    @GetMapping("/questions")
    public List<AdminQuestionDto> getQuestions(@RequestParam(defaultValue = "false") boolean reported) {
        return adminService.getQuestions(reported);
    }

    @PutMapping("/questions/{id}/answer")
    public AnswerDto answer(@PathVariable Long id, @Valid @RequestBody AnswerRequest request) {
        return adminService.answerQuestion(id, request);
    }

    @PatchMapping("/questions/{id}/status")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void updateStatus(@PathVariable Long id, @Valid @RequestBody UpdateStatusRequest request) {
        adminService.updateQuestionStatus(id, request.status());
    }

    @PutMapping("/stanzas/{id}")
    public StanzaDetailDto updateStanza(@PathVariable Long id, @Valid @RequestBody UpdateStanzaRequest request) {
        return adminService.updateStanza(id, request);
    }
}