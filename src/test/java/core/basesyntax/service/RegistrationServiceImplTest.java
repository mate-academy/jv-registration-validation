
package core.basesyntax.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import core.basesyntax.db.Storage;
import core.basesyntax.exception.RegistrationException;
import core.basesyntax.model.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class RegistrationServiceImplTest {
    private static final int VALID_AGE = 18;
    private static final int UNDERAGE = 17;
    private static final int NEGATIVE_AGE = -1;
    private static final int OVER_18_AGE = 19;

    private static final String VALID_LOGIN = "abc123";
    private static final String EMPTY_LOGIN = "";
    private static final String SHORT_LOGIN = "abcde";
    private static final String NULL_PASSWORD_LOGIN = "nullPassword";
    private static final String EMPTY_PASSWORD_LOGIN = "emptyPassword";
    private static final String SHORT_PASSWORD_LOGIN = "shortPassword";
    private static final String ABC_PASSWORD_LOGIN = "abcPassword";
    private static final String NULL_AGE_LOGIN = "nullAge";
    private static final String NEGATIVE_AGE_LOGIN = "negativeAge";
    private static final String UNDERAGE_LOGIN = "underageUser";
    private static final String OVER_18_LOGIN = "over18User";
    private static final String SIX_CHAR_PASSWORD_LOGIN = "sixCharPassword";
    private static final String EIGHT_CHAR_PASSWORD_LOGIN = "eightCharPassword";
    private static final String DUPLICATE_LOGIN = "duplicateUser";

    private static final String VALID_PASSWORD = "abcdefgh";
    private static final String SIX_CHAR_PASSWORD = "abcdef";
    private static final String FIVE_CHAR_PASSWORD = "abcde";
    private static final String THREE_CHAR_PASSWORD = "abc";
    private static final String EMPTY_PASSWORD = "";

    private static final String NULL_USER_MESSAGE = "User cannot be null";
    private static final String INVALID_LOGIN_MESSAGE =
            "The login must be at least 6 characters long";
    private static final String INVALID_PASSWORD_MESSAGE =
            "The password must be at least 6 characters long";
    private static final String INVALID_AGE_MESSAGE =
            "The user must be at least 18 years old.";
    private static final String DUPLICATE_LOGIN_MESSAGE =
            "A user with this login already exists";

    private RegistrationService registrationService;

    @BeforeEach
    void setUp() {
        Storage.people.clear();
        registrationService = new RegistrationServiceImpl();
    }

    @Test
    void register_nullUser_notOk() {
        RegistrationException exception = assertThrows(
                RegistrationException.class,
                () -> registrationService.register(null)
        );

        assertEquals(NULL_USER_MESSAGE, exception.getMessage());
    }

    @Test
    void register_nullLogin_notOk() {
        User user = createUser(null, VALID_PASSWORD, VALID_AGE);

        RegistrationException exception = assertThrows(
                RegistrationException.class,
                () -> registrationService.register(user)
        );

        assertEquals(INVALID_LOGIN_MESSAGE, exception.getMessage());
    }

    @Test
    void register_emptyLogin_notOk() {
        User user = createUser(EMPTY_LOGIN, VALID_PASSWORD, VALID_AGE);

        RegistrationException exception = assertThrows(
                RegistrationException.class,
                () -> registrationService.register(user)
        );

        assertEquals(INVALID_LOGIN_MESSAGE, exception.getMessage());
    }

    @Test
    void register_loginTooShort_notOk() {
        User user = createUser(SHORT_LOGIN, VALID_PASSWORD, VALID_AGE);

        RegistrationException exception = assertThrows(
                RegistrationException.class,
                () -> registrationService.register(user)
        );

        assertEquals(INVALID_LOGIN_MESSAGE, exception.getMessage());
    }

    @Test
    void register_nullPassword_notOk() {
        User user = createUser(NULL_PASSWORD_LOGIN, null, VALID_AGE);

        RegistrationException exception = assertThrows(
                RegistrationException.class,
                () -> registrationService.register(user)
        );

        assertEquals(INVALID_PASSWORD_MESSAGE, exception.getMessage());
    }

    @Test
    void register_emptyPassword_notOk() {
        User user = createUser(
                EMPTY_PASSWORD_LOGIN, EMPTY_PASSWORD, VALID_AGE);

        RegistrationException exception = assertThrows(
                RegistrationException.class,
                () -> registrationService.register(user)
        );

        assertEquals(INVALID_PASSWORD_MESSAGE, exception.getMessage());
    }

    @Test
    void register_passwordTooShort_notOk() {
        User user = createUser(
                SHORT_PASSWORD_LOGIN, FIVE_CHAR_PASSWORD, VALID_AGE);

        RegistrationException exception = assertThrows(
                RegistrationException.class,
                () -> registrationService.register(user)
        );

        assertEquals(INVALID_PASSWORD_MESSAGE, exception.getMessage());
    }

    @Test
    void register_passwordAbc_notOk() {
        User user = createUser(
                ABC_PASSWORD_LOGIN, THREE_CHAR_PASSWORD, VALID_AGE);

        RegistrationException exception = assertThrows(
                RegistrationException.class,
                () -> registrationService.register(user)
        );

        assertEquals(INVALID_PASSWORD_MESSAGE, exception.getMessage());
    }

    @Test
    void register_nullAge_notOk() {
        User user = createUser(NULL_AGE_LOGIN, VALID_PASSWORD, null);

        RegistrationException exception = assertThrows(
                RegistrationException.class,
                () -> registrationService.register(user)
        );

        assertEquals(INVALID_AGE_MESSAGE, exception.getMessage());
    }

    @Test
    void register_negativeAge_notOk() {
        User user = createUser(
                NEGATIVE_AGE_LOGIN, VALID_PASSWORD, NEGATIVE_AGE);

        RegistrationException exception = assertThrows(
                RegistrationException.class,
                () -> registrationService.register(user)
        );

        assertEquals(INVALID_AGE_MESSAGE, exception.getMessage());
    }

    @Test
    void register_userUnderage_notOk() {
        User user = createUser(
                UNDERAGE_LOGIN, VALID_PASSWORD, UNDERAGE);

        RegistrationException exception = assertThrows(
                RegistrationException.class,
                () -> registrationService.register(user)
        );

        assertEquals(INVALID_AGE_MESSAGE, exception.getMessage());
    }

    @Test
    void register_userValid_ok() {
        User user = createUser(VALID_LOGIN, VALID_PASSWORD, VALID_AGE);

        User registeredUser = registrationService.register(user);

        assertEquals(user, registeredUser);
        assertTrue(Storage.people.contains(user));
    }

    @Test
    void register_userOver18_ok() {
        User user = createUser(
                OVER_18_LOGIN, VALID_PASSWORD, OVER_18_AGE);

        User registeredUser = registrationService.register(user);

        assertEquals(user, registeredUser);
        assertTrue(Storage.people.contains(user));
    }

    @Test
    void register_passwordSixCharacters_ok() {
        User user = createUser(
                SIX_CHAR_PASSWORD_LOGIN, SIX_CHAR_PASSWORD, VALID_AGE);

        User registeredUser = registrationService.register(user);

        assertEquals(user, registeredUser);
        assertTrue(Storage.people.contains(user));
    }

    @Test
    void register_passwordEightCharacters_ok() {
        User user = createUser(
                EIGHT_CHAR_PASSWORD_LOGIN, VALID_PASSWORD, VALID_AGE);

        User registeredUser = registrationService.register(user);

        assertEquals(user, registeredUser);
        assertTrue(Storage.people.contains(user));
    }

    @Test
    void register_userAlreadyExists_notOk() {
        User existingUser = createUser(
                DUPLICATE_LOGIN, VALID_PASSWORD, VALID_AGE);
        Storage.people.add(existingUser);

        User newUser = createUser(
                DUPLICATE_LOGIN, VALID_PASSWORD, VALID_AGE);

        RegistrationException exception = assertThrows(
                RegistrationException.class,
                () -> registrationService.register(newUser)
        );

        assertEquals(DUPLICATE_LOGIN_MESSAGE, exception.getMessage());
    }

    private User createUser(String login, String password, Integer age) {
        User user = new User();
        user.setLogin(login);
        user.setPassword(password);
        user.setAge(age);
        return user;
    }
}
