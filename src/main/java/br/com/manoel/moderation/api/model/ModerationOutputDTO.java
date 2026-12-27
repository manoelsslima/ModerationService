package br.com.manoel.moderation.api.model;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class ModerationOutputDTO {
    private Boolean approved;
    private String reason;
}
