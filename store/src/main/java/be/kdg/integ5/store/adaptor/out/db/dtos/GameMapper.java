package be.kdg.integ5.store.adaptor.out.db.dtos;
import be.kdg.integ5.store.domain.Game;
import lombok.Data;
import org.springframework.stereotype.Component;
@Data
@Component
public class GameMapper {
    public static GameDto toDto(Game game) {
        GameDto gameDto = new GameDto();
        gameDto.setId(game.getId());
        gameDto.setName(game.getName());
        gameDto.setDescription(game.getDescription());
        gameDto.setGenre(game.getGenre());
        gameDto.setPrice(game.getPrice());
        gameDto.setReleaseDate(game.getReleaseDate());
        gameDto.setRating(game.getRating());
        gameDto.setAgeLimit(game.getAgeLimit());
        gameDto.setUrl(game.getUrl());
        return gameDto;
    }

    public static Game toEntity(GameDto gameDto) {
        Game game = new Game();
        game.setId(gameDto.getId());
        game.setName(gameDto.getName());
        game.setDescription(gameDto.getDescription());
        game.setGenre(gameDto.getGenre());
        game.setPrice(gameDto.getPrice());
        game.setReleaseDate(gameDto.getReleaseDate());
        game.setRating(gameDto.getRating());
        game.setAgeLimit(gameDto.getAgeLimit());
        game.setUrl(gameDto.getUrl());
        return game;
    }
}