package be.kdg.integ5.store.adaptor.in.web;
import be.kdg.integ5.store.adaptor.out.db.dtos.GameDto;
import be.kdg.integ5.store.adaptor.out.db.dtos.GameMapper;
import be.kdg.integ5.store.commands.AddGameCommand;
import be.kdg.integ5.store.commands.SellGameCommand;
import be.kdg.integ5.store.domain.Game;
import be.kdg.integ5.store.ports.in.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;
@Slf4j
@RestController
@RequestMapping("/store")
//@CrossOrigin(origins = "*")
public class StoreController {

    private final StoreAddGameUseCase storeAddGameUseCase;
    private final StoreSellGameToUserUseCase storeSellGameToUserUseCase;
    private final StoreAllGamesInforQuery storeAllGamesInforQuery;
    private final StoreSingleGameInfoQuery storeSingleGameInforQuery;
    private final StoreRemoveGameUseCase storeRemoveGameUseCase;

    public StoreController(StoreAddGameUseCase storeAddGameUseCase,
                           StoreSellGameToUserUseCase storeSellGameToUserUseCase,
                           StoreAllGamesInforQuery storeAllGamesInforQuery,
                           StoreSingleGameInfoQuery storeSingleGameInforQuery,
                           StoreRemoveGameUseCase storeRemoveGameUseCase) {
        this.storeAddGameUseCase = storeAddGameUseCase;
        this.storeSellGameToUserUseCase = storeSellGameToUserUseCase;
        this.storeAllGamesInforQuery = storeAllGamesInforQuery;
        this.storeSingleGameInforQuery = storeSingleGameInforQuery;
        this.storeRemoveGameUseCase = storeRemoveGameUseCase;
    }



    @PostMapping("/uploadGameMetadata")
    public ResponseEntity<UUID> uploadGameMetadata(@RequestBody AddGameCommand command) {
        log.info("Received game metadata: {}", command);
        storeAddGameUseCase.saveGameMetaData(command);
        return new ResponseEntity<>(HttpStatus.CREATED);
    }



    @PostMapping(value = "/uploadGameJarFile", consumes = {"multipart/form-data"})
    public ResponseEntity<String> uploadGameJarFile(
            @RequestPart("file") MultipartFile jarFile) {
        String originalFileName = jarFile.getOriginalFilename();
        if (originalFileName == null || originalFileName.isEmpty()) {
            return ResponseEntity.badRequest().body("Invalid file.");
        }
        log.info("Received file: {}", originalFileName);
        return ResponseEntity.ok("Received file: " + originalFileName);
        }



    @PostMapping("/sell")
    public ResponseEntity<UUID> sell(@RequestBody SellGameCommand command) {
        storeSellGameToUserUseCase.sellThisGame(command);
        return new ResponseEntity<>(HttpStatus.CREATED);
    }


    @PreAuthorize("hasRole('normal-player')")
    @GetMapping("/all-games")
    public ResponseEntity<List<GameDto>> getAllGamesInfo() {
        final List<Game> games = storeAllGamesInforQuery.getGamesInfo();
        final List<GameDto> gameDtos = games.stream()
                .map(GameMapper::toDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(gameDtos);
    }




    @GetMapping("/single-games/name/{gameName}")
    public ResponseEntity<GameDto> getSingleGameInfoByName(@PathVariable String gameName) {
        final Game game = storeSingleGameInforQuery.getGameInfo(gameName);
        final GameDto gameDto = GameMapper.toDto(game);
        log.info("Game info: {}", gameDto);
        return ResponseEntity.ok(gameDto);
    }


    @GetMapping("/single-games/id/{gameId}")
    public ResponseEntity<GameDto> getSingleGameInfoById(@PathVariable UUID gameId) {
        final Game game = storeSingleGameInforQuery.getGameInfo(gameId);
        final GameDto gameDto = GameMapper.toDto(game);
        log.info("Game info: {}", gameDto);
        return ResponseEntity.ok(gameDto);
    }


    @DeleteMapping("/single-game/name/{gameId}")
    public ResponseEntity<String> singleGameRemovedByAdmin(@PathVariable UUID gameId) {
        log.info("Game removed: {}", gameId);
        storeRemoveGameUseCase.removeGame(gameId);
        return ResponseEntity.ok("Game removed");
    }
}