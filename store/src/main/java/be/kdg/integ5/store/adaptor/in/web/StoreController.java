package be.kdg.integ5.store.adaptor.in.web;
import be.kdg.integ5.store.commands.AddGameCommand;
import be.kdg.integ5.store.commands.SellGameCommand;
import be.kdg.integ5.store.domain.Game;
import be.kdg.integ5.store.ports.in.StoreAddGameUseCase;
import be.kdg.integ5.store.ports.in.StoreGamesInforQuery;
import be.kdg.integ5.store.ports.in.StoreSellGameUseCase;
import lombok.Getter;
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
    private final StoreSellGameUseCase storeSellGameUseCase;
    private final StoreGamesInforQuery storeGamesInforQuery;

    public StoreController(StoreAddGameUseCase storeAddGameUseCase,
                           StoreSellGameUseCase storeSellGameUseCase, StoreGamesInforQuery storeGamesInforQuery) {
        this.storeAddGameUseCase = storeAddGameUseCase;
        this.storeSellGameUseCase = storeSellGameUseCase;
        this.storeGamesInforQuery = storeGamesInforQuery;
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
        storeSellGameUseCase.sellThisGame(command);
        return new ResponseEntity<>(HttpStatus.CREATED);
    }


    @GetMapping("/all-games")
    public ResponseEntity<String> getAllGames() {
        List<Game> games = storeGamesInforQuery.getGamesInfo();
        games.forEach(game -> log.info("Game: {}", game));
        return ResponseEntity.ok("All games");
    }







}