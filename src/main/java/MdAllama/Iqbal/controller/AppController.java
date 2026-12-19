package MdAllama.Iqbal.controller;

import MdAllama.Iqbal.dto.*;
import MdAllama.Iqbal.service.QuestionService;
import MdAllama.Iqbal.service.StanzaService;
import MdAllama.Iqbal.util.RateLimiter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class AppController {

    private final StanzaService stanzaService;
    private final QuestionService questionService;
    private final RateLimiter rateLimiter;

    @GetMapping("/poems/{slug}/stanzas")
    public List<StanzaSummaryDto> getStanzas(@PathVariable String slug) {
        return stanzaService.getStanzas(slug);
    }

    @GetMapping("/stanzas/{id}")
    public StanzaDetailDto getStanza(@PathVariable Long id) {
        return stanzaService.getStanza(id);
    }

    @GetMapping("/links")
    public List<LinkDto> getLinks() {
        return stanzaService.getLinks();
    }

    @GetMapping("/stanzas/{id}/questions")
    public List<QuestionDto> getQuestions(@PathVariable Long id) {
        return questionService.getQuestions(id);
    }

    @PostMapping("/stanzas/{id}/questions")
    @ResponseStatus(HttpStatus.CREATED)
    public QuestionDto createQuestion(@PathVariable Long id,
                                      @Valid @RequestBody CreateQuestionRequest request,
                                      @AuthenticationPrincipal Jwt jwt,
                                      HttpServletRequest httpRequest) {
        String adminName = adminName(jwt);
        if (adminName == null) rateLimiter.check(httpRequest);
        return questionService.createQuestion(id, request, adminName);
    }

    @PostMapping("/questions/{id}/report")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void reportQuestion(@PathVariable Long id) {
        questionService.reportQuestion(id);
    }

    @PostMapping("/questions/{id}/answers")
    @ResponseStatus(HttpStatus.CREATED)
    public AnswerDto createAnswer(@PathVariable Long id,
                                  @Valid @RequestBody CreateAnswerRequest request,
                                  @AuthenticationPrincipal Jwt jwt,
                                  HttpServletRequest httpRequest) {
        String adminName = adminName(jwt);
        if (adminName == null) rateLimiter.check(httpRequest);
        return questionService.createAnswer(id, request, adminName);
    }

    @PostMapping("/answers/{id}/report")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void reportAnswer(@PathVariable Long id) {
        questionService.reportAnswer(id);
    }

    // Sahi token aaya to admin ka naam, warna null (normal reader)
    private String adminName(Jwt jwt) {
        return jwt == null ? null : jwt.getSubject();
    }
}