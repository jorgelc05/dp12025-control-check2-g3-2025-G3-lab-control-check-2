package es.us.dp1.chess.tournament.analysis;

import es.us.dp1.chess.tournament.match.ChessMatch;
import es.us.dp1.chess.tournament.match.Federation;
import es.us.dp1.chess.tournament.user.User;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.Set;

public interface GameAnalysisRepository extends CrudRepository<ChessMatch, Integer> {

    @Query("""
        SELECT u
        FROM Federation f
        JOIN f.organizedEvents e
        JOIN e.matches m,
        User u
        WHERE f IN :federations
          AND m.start >= :from
          AND m.finish IS NOT NULL
          AND m.winner IS NOT NULL
          AND (
              (m.whitePlayer = u AND m.winner = m.blackPlayer)
              OR (m.blackPlayer = u AND m.winner = m.whitePlayer)
          )
        GROUP BY u
        HAVING COUNT(DISTINCT m) >= :numberOfMatchesLost
        ORDER BY COUNT(DISTINCT m) DESC
        """)

    Set<User> findPlayersLosingMatches(
            @Param("federations") Set<Federation> federations,
            @Param("from") LocalDateTime from,
            @Param("numberOfMatchesLost") int numberOfMatchesLost
        );
}
