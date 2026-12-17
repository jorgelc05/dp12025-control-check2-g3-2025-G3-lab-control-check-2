package es.us.dp1.chess.tournament.analysis;
//GET /api/v1/games/{gameId}/analysis

import org.springframework.web.bind.annotation.GetMapping;

public class GameAnalysisController {

    /*
    HABRÁ QUE USAR DTOS PARA DEVOLVER LOS DATOS DE LA PARTIDA, LOS COMENTARIOS Y LAS EVALUACIONES DEL MOTOR DE AJEDREZ.
    El controlador debe usar GameAnalysisService para obtener todos los dato necesarios (de la 
    partida, de los comentarios, evaluaciones y el evento al que está asociada la partida), 
    y debe devolver datos con siguiente formato en JSON:
{
  "gameId": 5,
  "event": "European Rapid Championship 2025",
  "players": ["player3", "player12"],
  "commentaries": [
    {"title":"a title","text": "...", "toPlayer": "playerUserName", "createdAt": "..."},
    ...
  ],
  "evaluations": [
    {"depth": 32, "mateIn": 4, "move": 23},
    ...
  ]
}

Nótese que en el atributo event aparece el nombre del evento al que pertenece la partida (o null
 en su defecto). En el array players aparecen los nombre de usuario de los jugadores de la partida (primero el jugador con blancas y después el jugador con negras). */
    @GetMapping("/api/v1/games/{gameId}/analysis")
    public void getGameAnalysis() {
        // Implementation for getting game analysis
        

    }

    private final GameAnalysisService gameAnalysisService;
    public GameAnalysisController(GameAnalysisService gameAnalysisService) {
        this.gameAnalysisService = gameAnalysisService;
    }
    
}
