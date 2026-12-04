package core.basesyntax.service;

import core.basesyntax.db.Storage;
import core.basesyntax.model.User;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import core.basesyntax.exception.RegistrationException;
import static org.junit.jupiter.api.Assertions.*;

class RegistrationServiceImplTest {
    private static RegistrationService registrationService;

    @BeforeAll
    static void beforeAll() {
        registrationService = new RegistrationServiceImpl();
    }

    @Test
    void register_nullUser_notOk() {
        assertThrows(
                RegistrationException.class,
                () -> registrationService.register(null)
        );
    }

    @Test
    void register_passwordTooShort_notOk() {
        User user = new User();
        user.setPassword("asdfg");
        user.setAge(18);
        user.setLogin("gusial");

        RegistrationException exception = assertThrows(
                RegistrationException.class,
                () -> registrationService.register(user)
        );

        assertEquals("The password must be at least 6 characters long", exception.getMessage());
    }

    @Test
    void register_passwordEmpty_notOk() {
        User user = new User();
        user.setPassword("");
        user.setAge(18);
        user.setLogin("gusial");

        RegistrationException exception = assertThrows(
                RegistrationException.class,
                () -> registrationService.register(user)
        );

        assertEquals("The password must be at least 6 characters long", exception.getMessage());
    }

    @Test
    void register_loginTooShort_notOk() {
        User user = new User();
        user.setPassword("asdfgg");
        user.setAge(18);
        user.setLogin("gusi");

        RegistrationException exception = assertThrows(
                RegistrationException.class,
                () -> registrationService.register(user)
        );

        assertEquals("The login must be at least 6 characters long", exception.getMessage());
    }

    @Test
    void register_loginEmpty_notOk() {
        User user = new User();
        user.setPassword("asdfgg");
        user.setAge(18);
        user.setLogin("");

        RegistrationException exception = assertThrows(
                RegistrationException.class,
                () -> registrationService.register(user)
        );

        assertEquals("The login must be at least 6 characters long", exception.getMessage());
    }

    @Test
    void register_userUnderage_notOk() {
        User user = new User();
        user.setPassword("asdfgg");
        user.setAge(17);
        user.setLogin("gusidsdsds");

        RegistrationException exception = assertThrows(
                RegistrationException.class,
                () -> registrationService.register(user)
        );

        assertEquals("The user must be at least 18 years old.", exception.getMessage());
    }

    @Test
    void register_userValid_ok() {
        User user = new User();
        user.setPassword("asdfgg");
        user.setAge(18);
        user.setLogin("gusidsdsds");

        User registeredUser = registrationService.register(user);
        assertEquals(user, registeredUser);
    }

    @Test
    void register_userAlreadyExists_notOk() {
        User user = new User();
        user.setPassword("asdfgg");
        user.setAge(18);
        user.setLogin("duplicate");

        Storage.people.add(user);

        RegistrationException exception = assertThrows(
                RegistrationException.class,
                () -> registrationService.register(user)
        );

        assertEquals(
                "A user with this login already exists",
                exception.getMessage()
        );
    }
}