package br.com.manoel.moderation.api.service;

import br.com.manoel.moderation.api.model.ModerationInputDTO;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;

@Service
public class ModerationService {

    private final List<String> forbiddenWords = Arrays.asList("ódio", "xingamento");

    /**
     * Return true if comment was moderated.
     *
     * @param moderationInputDTO comment to evaluate
     * @return true if the comment contains forbidden words or false otherwise.
     */
    public Boolean moderate(ModerationInputDTO moderationInputDTO) {
        for (String word : forbiddenWords) {
            if (moderationInputDTO.text().toLowerCase().contains(word.toLowerCase())) {
                return Boolean.TRUE;
            }
        }
        return Boolean.FALSE;
    }
}
