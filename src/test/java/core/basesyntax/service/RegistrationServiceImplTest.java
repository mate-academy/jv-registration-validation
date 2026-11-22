package core.basesyntax.service;

import org.junit.jupiter.api.Test;
import core.basesyntax.exception.RegistrationException;
import static org.junit.jupiter.api.Assertions.*;

class RegistrationServiceImplTest {
    @Test
    void register_nullUser_notOk() {
        RegistrationService service = new RegistrationServiceImpl();
        assertThrows(
                RegistrationException.class,
                () -> service.register(null)
        );
    }



}
