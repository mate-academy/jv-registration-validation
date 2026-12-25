package core.basesyntax.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import core.basesyntax.db.Storage;
import core.basesyntax.exception.RegistrationException;
import core.basesyntax.model.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class RegistrationServiceImplTest {
    private static final String VALID_LOGIN = "validLogin";
    private static final String VALID_PASSWORD = "validPassword";
    private static final int VALID_AGE = 25;
    private static final String EMPTY = "";
    private static final String THREE_CHARS = "abc";
    private static final String FIVE_CHARS = "abcde";
    private static final String SIX_CHARS = "abcdef";
    private static final String EIGHT_CHARS = "abcdefgh";
    private static final int NEGATIVE_AGE = -1;
    private static final int ZERO_AGE = 0;
    private static final int UNDER_MIN_AGE = 17;
    private static final int MIN_AGE = 18;
    private static final int OVER_MIN_AGE = 19;

    private RegistrationService registrationService;

    @BeforeEach
    void setUp() {
        Storage.people.clear();
        registrationService = new RegistrationServiceImpl();
    }

    @Test
    void register_validUser_ok() {
        assertRegistered(createUser(VALID_LOGIN, VALID_PASSWORD, VALID_AGE));
    }

    @Test
    void register_severalUsersWithDifferentLogins_ok() {
        assertRegistered(createUser(SIX_CHARS, VALID_PASSWORD, VALID_AGE));
        assertRegistered(createUser(EIGHT_CHARS, VALID_PASSWORD, VALID_AGE));
        assertEquals(2, Storage.people.size());
    }

    @Test
    void register_nullUser_notOk() {
        assertRejected(null);
    }

    @Test
    void register_existingLogin_notOk() {
        Storage.people.add(createUser(VALID_LOGIN, VALID_PASSWORD, VALID_AGE));
        User duplicate = createUser(VALID_LOGIN, EIGHT_CHARS, MIN_AGE);
        assertThrows(RegistrationException.class,
                () -> registrationService.register(duplicate));
        assertEquals(1, Storage.people.size());
    }

    @Test
    void register_nullLogin_notOk() {
        assertRejected(createUser(null, VALID_PASSWORD, VALID_AGE));
    }

    @Test
    void register_shortLogin_notOk() {
        assertRejected(createUser(EMPTY, VALID_PASSWORD, VALID_AGE));
        assertRejected(createUser(THREE_CHARS, VALID_PASSWORD, VALID_AGE));
        assertRejected(createUser(FIVE_CHARS, VALID_PASSWORD, VALID_AGE));
    }

    @Test
    void register_minLengthLogin_ok() {
        assertRegistered(createUser(SIX_CHARS, VALID_PASSWORD, VALID_AGE));
    }

    @Test
    void register_longLogin_ok() {
        assertRegistered(createUser(EIGHT_CHARS, VALID_PASSWORD, VALID_AGE));
    }

    @Test
    void register_nullPassword_notOk() {
        assertRejected(createUser(VALID_LOGIN, null, VALID_AGE));
    }

    @Test
    void register_shortPassword_notOk() {
        assertRejected(createUser(VALID_LOGIN, EMPTY, VALID_AGE));
        assertRejected(createUser(VALID_LOGIN, THREE_CHARS, VALID_AGE));
        assertRejected(createUser(VALID_LOGIN, FIVE_CHARS, VALID_AGE));
    }

    @Test
    void register_minLengthPassword_ok() {
        assertRegistered(createUser(VALID_LOGIN, SIX_CHARS, VALID_AGE));
    }

    @Test
    void register_longPassword_ok() {
        assertRegistered(createUser(VALID_LOGIN, EIGHT_CHARS, VALID_AGE));
    }

    @Test
    void register_nullAge_notOk() {
        assertRejected(createUser(VALID_LOGIN, VALID_PASSWORD, null));
    }

    @Test
    void register_underMinAge_notOk() {
        assertRejected(createUser(VALID_LOGIN, VALID_PASSWORD, NEGATIVE_AGE));
        assertRejected(createUser(VALID_LOGIN, VALID_PASSWORD, ZERO_AGE));
        assertRejected(createUser(VALID_LOGIN, VALID_PASSWORD, UNDER_MIN_AGE));
    }

    @Test
    void register_minAge_ok() {
        assertRegistered(createUser(VALID_LOGIN, VALID_PASSWORD, MIN_AGE));
    }

    @Test
    void register_overMinAge_ok() {
        assertRegistered(createUser(VALID_LOGIN, VALID_PASSWORD, OVER_MIN_AGE));
    }

    private User createUser(String login, String password, Integer age) {
        User user = new User();
        user.setLogin(login);
        user.setPassword(password);
        user.setAge(age);
        return user;
    }

    private void assertRegistered(User user) {
        User actual = registrationService.register(user);
        assertEquals(user, actual);
        assertNotNull(actual.getId());
        assertTrue(Storage.people.contains(user));
    }

    private void assertRejected(User user) {
        assertThrows(RegistrationException.class,
                () -> registrationService.register(user));
        assertTrue(Storage.people.isEmpty());
    }
}
