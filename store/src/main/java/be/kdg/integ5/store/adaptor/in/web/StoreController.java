package be.kdg.integ5.store.adaptor.in.web;
import be.kdg.integ5.store.commands.AddGameCommand;
import be.kdg.integ5.store.commands.SellGameCommand;
import be.kdg.integ5.store.domain.Game;
import be.kdg.integ5.store.ports.in.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.UUID;
@Slf4j
@RestController
@RequestMapping("/store")
public class StoreController {

    private final StoreAddGameUseCase storeAddGameUseCase;
    private final StoreSellGameToUserUseCase storeSellGameToUserUseCase;
    private final StoreAllGamesInforQuery storeAllGamesInforQuery;
    private final StoreSingleGameInfoQuery storeSingleGameInforQuery;
    private final StoreRemoveGameUseCase storeRemoveGameUseCase;

    public StoreController(StoreAddGameUseCase storeAddGameUseCase, StoreSellGameToUserUseCase storeSellGameToUserUseCase, StoreAllGamesInforQuery storeAllGamesInforQuery, StoreSingleGameInfoQuery storeSingleGameInforQuery, StoreRemoveGameUseCase storeRemoveGameUseCase) {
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


    @GetMapping("/all-games")
    public ResponseEntity<String> getAllGamesInfo() {
        List<Game> games = storeAllGamesInforQuery.getGamesInfo();
        games.forEach(game -> log.info("Game: {}", game));
        return ResponseEntity.ok("All games");
    }


    @GetMapping("/single-games/{gameName}")
    public ResponseEntity<String> getSingleGameInfo(@PathVariable String gameName) {
        Game game = storeSingleGameInforQuery.showGameDetail(gameName);
        log.info("Game: {}", game);
        return ResponseEntity.ok("Game: " + game);
    }



    @DeleteMapping("/single-game/{gameId}")
    public ResponseEntity<String> singleGameRemovedByAdmin(@PathVariable UUID gameId) {
        log.info("Game removed: {}", gameId);
        storeRemoveGameUseCase.removeGame(gameId);
        return ResponseEntity.ok("Game removed");
    }










}