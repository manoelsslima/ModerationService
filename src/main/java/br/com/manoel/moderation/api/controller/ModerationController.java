package br.com.manoel.moderation.api.controller;

import br.com.manoel.moderation.api.model.ModerationInputDTO;
import br.com.manoel.moderation.api.model.ModerationOutputDTO;
import br.com.manoel.moderation.api.service.ModerationService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/moderation")
@Slf4j
public class ModerationController {

    private final ModerationService moderationService;

    public ModerationController(ModerationService moderationService) {
        this.moderationService = moderationService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.OK)
    public ModerationOutputDTO moderate(@RequestBody ModerationInputDTO moderationInputDTO) {
        // teste do timeout
//        try {
//            Thread.sleep(Duration.ofSeconds(10));
//        } catch (InterruptedException e) {
//            throw new RuntimeException(e);
//        }
        if (this.moderationService.moderate(moderationInputDTO)) {
            log.warn("Comment blocked: {}", moderationInputDTO);
            return ModerationOutputDTO.builder()
                    .approved(false)
                    .reason("Palavras proibidas")
                    .build();
        } else {
            return ModerationOutputDTO.builder()
                    .approved(true)
                    .reason("Comentário válido")
                    .build();
        }
    }
}
