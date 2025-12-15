package com.democs2ia.service.validacao;

import com.democs2ia.dto.EventoGenericoDTO;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;

@Service
public class ValidacaoRawEventosService {

    private static final Set<String> TIPOS_PERMITIDOS = Set.of(
            "player_hurt",
            "player_death",
            "round_start",
            "round_end"
    );

    public List<EventoGenericoDTO> validar(List<EventoGenericoDTO> eventos) {
        return eventos.stream()
                .filter(this::isEventoValido)
                .toList();
    }

    private boolean isEventoValido(EventoGenericoDTO evento) {
        if (!validacoesPartida(evento)) return false;

        if(!TIPOS_PERMITIDOS.contains(evento.getTipo())) return false;

        return validarPorTipo(evento);
    }

    private boolean validarPorTipo(EventoGenericoDTO evento) {
        return switch (evento.getTipo()) {

            case "player_hurt", "player_death" -> validacoesCombates(evento);
            case "round_start", "round_end" -> true;
            default -> false;
        };
    }
    private boolean validacoesCombates(EventoGenericoDTO evento) {
        return evento.getAtacanteSteamId() != null
                && evento.getVitimaSteamId() != null
                && evento.getArma() != null;
    }

    private boolean validacoesPartida(EventoGenericoDTO evento) {
        if(evento == null) return false;

        if(evento.getTipo() == null || evento.getTipo().isBlank()) return false;

        if(evento.getTick() <= 0) return false;

        return true;
    }
}
