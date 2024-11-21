package be.kdg.integ5.store.adaptor.in.web;
import be.kdg.integ5.store.commands.AddGameCommand;
import be.kdg.integ5.store.commands.SellGameCommand;
import be.kdg.integ5.store.ports.in.AddGameToStoreUseCase;
import be.kdg.integ5.store.ports.in.SellGameUseCase;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.util.UUID;
@Slf4j
@RestController
@RequestMapping("/store")
public class StoreController {

    private final AddGameToStoreUseCase addGameToStoreUseCase;
    private final SellGameUseCase sellGameUseCase;

    public StoreController(be.kdg.integ5.store.ports.in.AddGameToStoreUseCase addGameToStoreUseCase,
                           SellGameUseCase sellGameUseCase) {
        this.addGameToStoreUseCase = addGameToStoreUseCase;
        this.sellGameUseCase = sellGameUseCase;
    }

    @PostMapping("/uploadGameMetadata")
    public ResponseEntity<UUID> uploadGameMetadata(@RequestBody AddGameCommand command) {
        log.info("Received game metadata: {}", command);
        addGameToStoreUseCase.saveGameMetaData(command);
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


    public ResponseEntity<UUID> sell(@RequestBody SellGameCommand command) {
        sellGameUseCase.sellThisGame(command);

        return new ResponseEntity<>(HttpStatus.CREATED);
    }}