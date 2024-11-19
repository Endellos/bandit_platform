package be.kdg.integ5;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "users")
public class Tester {

    @Id
    private Long id;
}
