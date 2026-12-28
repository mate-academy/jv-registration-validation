package core.basesyntax.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import core.basesyntax.dao.StorageDao;
import core.basesyntax.dao.StorageDaoImpl;
import core.basesyntax.db.Storage;
import core.basesyntax.exception.RegistrationException;
import core.basesyntax.model.User;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class RegistrationServiceImplTest {
    private static final String MIN_LOGIN = "123456";
    private static final String MIN_PASSWORD = "123456";
    private static final int MIN_AGE = 18;
    private static final String SHORT_LOGIN = "12345";
    private static final String SHORT_PASSWORD = "12345";
    private static final int UNDERAGE = 17;
    private static final String LOGIN_EIGHT_CHARS = "12345678";
    private static final String PASSWORD_EIGHT_CHARS = "12345678";
    private static final String THREE_CHAR_LOGIN = "123";
    private static final String THREE_CHAR_PASSWORD = "123";
    private static final int ZERO_AGE = 0;
    private static final int NEGATIVE_AGE = -1;
    private static final String VALID_LOGIN = "Aura12345";
    private static final String VALID_PASSWORD = "1234567";
    private static final int VALID_AGE = 23;

    private static RegistrationServiceImpl registrationService;
    private final StorageDao storageDao = new StorageDaoImpl();

    @BeforeAll
    static void beforeAll() {
        registrationService = new RegistrationServiceImpl();
    }

    @BeforeEach
    void clearStorage() {
        Storage.people.clear();
    }

    @Test
    void register_validUser_returnsRegisteredUser() {
        User user = createValidUser();
        User actual = registrationService.register(user);
        /*
        - user — те, що ми передали методу (очікувані дані);
        - actual — те, що метод фактично повернув.
         */
        assertNotNull(actual);
        assertEquals(user, actual); // Ти повернула правильного користувача?
        assertEquals(user, storageDao.get(user.getLogin()));
        // перевіряємо, що користувач не просто повернувся з методу, а дійсно потрапив у сховище
    }

    @Test
    void register_eightCharLogin_ok() {
        User user = createValidUser();
        user.setLogin(LOGIN_EIGHT_CHARS);
        User actual = registrationService.register(user);
        assertNotNull(actual);
        assertEquals(user, actual);
        assertEquals(user, storageDao.get(user.getLogin()));
    }

    @Test
    void register_eightCharPassword_ok() {
        User user = createValidUser();
        user.setPassword(PASSWORD_EIGHT_CHARS);
        User actual = registrationService.register(user);
        assertNotNull(actual);
        assertEquals(user, actual);
        assertEquals(user, storageDao.get(user.getLogin()));
    }

    @Test
    void register_minValues_ok() {
        User user = new User();
        user.setLogin(MIN_LOGIN);
        user.setPassword(MIN_PASSWORD);
        user.setAge(MIN_AGE);

        User actual = registrationService.register(user);
        assertNotNull(actual);
        assertEquals(user, actual);
        assertEquals(user, storageDao.get(user.getLogin()));
    }

    @Test
    void register_minAge_ok() {
        User user = createValidUser();
        user.setAge(MIN_AGE);
        User actual = registrationService.register(user);
        assertNotNull(actual);
        assertEquals(user, actual);
        assertEquals(user, storageDao.get(user.getLogin()));
    }

    @Test
    void register_minLogin_ok() {
        User user = createValidUser();
        user.setLogin(MIN_LOGIN);
        User actual = registrationService.register(user);
        assertNotNull(actual);
        assertEquals(user, actual);
        assertEquals(user, storageDao.get(user.getLogin()));
    }

    @Test
    void register_minPassword_ok() {
        User user = createValidUser();
        user.setPassword(MIN_PASSWORD);
        User actual = registrationService.register(user);
        assertNotNull(actual);
        assertEquals(user, actual);
        assertEquals(user, storageDao.get(user.getLogin()));
    }


    // RegistrationExceptions

    @Test
    void register_threeCharLogin_notOk() {
        User user = createValidUser();
        user.setLogin(THREE_CHAR_LOGIN);
        assertThrows(RegistrationException.class,
                () -> registrationService.register(user));
    }

    @Test
    void register_threeCharPassword_notOk() {
        User user = createValidUser();
        user.setPassword(THREE_CHAR_PASSWORD);
        assertThrows(RegistrationException.class,
                () -> registrationService.register(user));
    }

    @Test
    void register_existingLogin_notOk() {
        User existingUser = createValidUser();
        User newUser = createValidUser();
        storageDao.add(existingUser);
        // кладемо користувача у сховище, не запускаючи логіку реєстрації
        assertEquals(existingUser, storageDao.get(newUser.getLogin()));

        assertThrows(RegistrationException.class,
                () -> registrationService.register(newUser));
    }

    @Test
    void register_nullUser_notOk() {
        assertThrows(RegistrationException.class,
                () -> registrationService.register(null));
    }

    @Test
    void register_nullLogin_notOk() {
        User user = createValidUser();
        user.setLogin(null);
        assertThrows(RegistrationException.class,
                () -> registrationService.register(user));
    }

    @Test
    void register_nullPassword_notOk() {
        User user = createValidUser();
        user.setPassword(null);
        assertThrows(RegistrationException.class,
                () -> registrationService.register(user));
    }

    @Test
    void register_nullAge_notOk() {
        User user = createValidUser();
        user.setAge(null);
        assertThrows(RegistrationException.class,
                () -> registrationService.register(user));
    }

    @Test
    void register_emptyLogin_notOk() {
        User user = createValidUser();
        user.setLogin("");
        assertThrows(RegistrationException.class,
                () -> registrationService.register(user));
    }

    @Test
    void register_emptyPassword_notOk() {
        User user = createValidUser();
        user.setPassword("");
        assertThrows(RegistrationException.class,
                () -> registrationService.register(user));
    }

    @Test
    void register_zeroAge_notOk() {
        User user = createValidUser();
        user.setAge(ZERO_AGE);
        assertThrows(RegistrationException.class,
                () -> registrationService.register(user));
    }

    @Test
    void register_negativeAge_notOk() {
        User user = createValidUser();
        user.setAge(NEGATIVE_AGE);
        assertThrows(RegistrationException.class,
                () -> registrationService.register(user));
    }

    @Test
    void register_underAge_notOk() {
        User user = createValidUser();
        user.setAge(UNDERAGE);
        assertThrows(RegistrationException.class,
                () -> registrationService.register(user));
    }

    @Test
    void register_shortPassword_notOk() {
        User user = createValidUser();
        user.setPassword(SHORT_PASSWORD);
        assertThrows(RegistrationException.class,
                () -> registrationService.register(user));
    }

    @Test
    void register_shortLogin_notOk() {
        User user = createValidUser();
        user.setLogin(SHORT_LOGIN);
        assertThrows(RegistrationException.class,
                () -> registrationService.register(user));
    }

    private User createValidUser() {
        User user = new User();
        user.setLogin(VALID_LOGIN);
        user.setPassword(VALID_PASSWORD);
        user.setAge(VALID_AGE);

        return user;
    }

}

