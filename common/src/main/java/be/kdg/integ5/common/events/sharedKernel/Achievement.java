package be.kdg.integ5.common.events.sharedKernel;
import lombok.Data;
import java.util.UUID;

@Data
public class Achievement {
    private final UUID id;
    private final String name;

    public Achievement(UUID id, String name) {
        this.id = id;
        this.name = name;
    }
}
