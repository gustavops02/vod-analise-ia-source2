package com.democs2ia.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Reúne campos genéricos que têm em todos os JSONS de evento
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class EventoGenericoDTO {

    @JsonProperty("type")
    private String tipo;

    private long tick;

    // jogadores
    @JsonProperty("attacker_steamid")
    private String atacanteSteamId;

    @JsonProperty("user_steamid")
    private String vitimaSteamId;

    @JsonProperty("attacker_name")
    private String nomeAtacante;

    // combate
    @JsonProperty("weapon")
    private String arma;

    @JsonProperty("hitgroup")
    private String parteDoCorpo;

    @JsonProperty("dmg_health")
    private Integer danoVida;

    @JsonProperty("health")
    private Integer vidaRestante;

    @JsonProperty("headshot")
    private Boolean foiHeadshot;

    @JsonProperty("distance")
    private Double distancia;

    // Round
    @JsonProperty("round")
    private Integer round;
}
