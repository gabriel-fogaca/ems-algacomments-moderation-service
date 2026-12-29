package com.algaworks.algacomments.moderation.domain.service;

import com.algaworks.algacomments.moderation.api.model.ModerationInput;
import com.algaworks.algacomments.moderation.api.model.ModerationOutput;
import org.springframework.stereotype.Service;

import java.util.Locale;
import java.util.Set;

@Service
public class ModerationService {

    private static final Set<String> PROHIBITED_WORDS = Set.of("ódio", "xingamento");

    public ModerationOutput checkMessage(ModerationInput moderationInput) {

        if(!hasProhibitedWords(moderationInput.getText())) {
            return ModerationOutput.builder()
                    .approved(true)
                    .reason("Comentário aprovado pela moderação.")
                    .build();
        }
        else {
            return ModerationOutput.builder()
                    .approved(false)
                    .reason("O comentário contém palavras proibidas.")
                    .build();
        }
    }

    private boolean hasProhibitedWords(String text) {
        String textNormalized = text.toLowerCase(Locale.ROOT);

        return PROHIBITED_WORDS.stream()
               .anyMatch(textNormalized::contains);
    }
}
