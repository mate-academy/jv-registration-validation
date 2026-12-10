package core.basesyntax;

import core.basesyntax.dao.StorageDao;
import core.basesyntax.dao.StorageDaoImpl;
import core.basesyntax.db.Storage;
import core.basesyntax.exceptions.ValidationException;
import core.basesyntax.model.User;
import core.basesyntax.service.RegistrationService;
import core.basesyntax.service.RegistrationServiceImpl;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class RegistrationServiceTest {
    private RegistrationService registrationService = new RegistrationServiceImpl();
    private final long userId = 0L;
    private final String validLogin = "userLogin";
    private final String minLengthLogin = "123456";
    private final String shortLogin5 = "12345";
    private final String validPassword = "userPassword";
    private final String shortPassword0 = "";
    private final String shortPassword3 = "123";
    private final String shortPassword5 = "12345";
    private final String minLengthPassword = "123456";
    private final String lengthPassword8 = "12345678";
    private final int averageAge = 50;
    private final int minAge = 18;
    private final int underage = 17;
    private final int negativeAge = -20;

    @Test
    void register_validUser_ok() {
        Storage.people.clear();
        StorageDao storageDao = new StorageDaoImpl();
        User user = new User();
        user.setId(userId);
        user.setLogin(validLogin);
        user.setPassword(validPassword);
        user.setAge(averageAge);
        User actual = registrationService.register(user);
        User expected = storageDao.get(user.getLogin());
        Assertions.assertEquals(user, actual,
                "Test failed! Method register(user) should return correct value");
        Assertions.assertEquals(user, expected,
                "Test failed! Method get(user) should return correct value");
    }

    @Test
    void register_loginAlreadyExists_notOk() {
        Storage.people.clear();
        User user1 = new User();
        user1.setId(userId);
        user1.setLogin(validLogin);
        user1.setPassword(validPassword);
        user1.setAge(averageAge);
        User user2 = new User();
        user2.setId(userId);
        user2.setLogin(user1.getLogin());
        user2.setPassword(validPassword);
        user2.setAge(averageAge);
        Storage.people.add(user2);
        Assertions.assertThrows(ValidationException.class,
                () -> registrationService.register(user1), "Test failed!");
    }

    @Test
    void register_nullUser_notOk() {
        Storage.people.clear();
        Assertions.assertThrows(ValidationException.class, () -> registrationService.register(null),
                "Test failed! User value is null");
    }

    @Test
    void register_nullLogin_notOk() {
        Storage.people.clear();
        User user = new User();
        user.setId(userId);
        user.setLogin(null);
        user.setPassword(validPassword);
        user.setAge(averageAge);
        Assertions.assertThrows(ValidationException.class, () -> registrationService.register(user),
                "Test failed! Login value is null");
    }

    @Test
    void register_shortLogin_notOk() {
        Storage.people.clear();
        User user = new User();
        user.setId(userId);
        user.setLogin(shortLogin5);
        user.setPassword(validPassword);
        user.setAge(averageAge);
        Assertions.assertThrows(ValidationException.class, () -> registrationService.register(user),
                "Test failed! Login length is wrong");
    }

    @Test
    void register_minLengthLogin_ok() {
        Storage.people.clear();
        StorageDao storageDao = new StorageDaoImpl();
        User user = new User();
        user.setId(userId);
        user.setLogin(minLengthLogin);
        user.setPassword(validPassword);
        user.setAge(averageAge);
        User actual = registrationService.register(user);
        User expected = storageDao.get(user.getLogin());
        Assertions.assertEquals(expected, actual,
                "Test failed! Min login length value is wrong");
    }

    @Test
    void register_nullPassword_notOk() {
        Storage.people.clear();
        User user = new User();
        user.setId(userId);
        user.setLogin(validLogin);
        user.setPassword(null);
        user.setAge(averageAge);
        Assertions.assertThrows(ValidationException.class, () -> registrationService.register(user),
                "Test failed! Password value is null");
    }

    @Test
    void register_shortPassword_notOk() {
        Storage.people.clear();
        User user = new User();
        user.setId(userId);
        user.setLogin(validLogin);
        user.setPassword(shortPassword0);
        user.setAge(averageAge);
        Assertions.assertThrows(ValidationException.class, () -> registrationService.register(user),
                "Test failed! Login Password is (0), it is wrong");
        user.setPassword(shortPassword3);
        Assertions.assertThrows(ValidationException.class, () -> registrationService.register(user),
                "Test failed! Login Password is (3), it is wrong");
        user.setPassword(shortPassword5);
        Assertions.assertThrows(ValidationException.class, () -> registrationService.register(user),
                "Test failed! Login Password is (5), it is wrong");
    }

    @Test
    void register_minAndMorLengthPassword_ok() {
        Storage.people.clear();
        StorageDao storageDao = new StorageDaoImpl();
        User user = new User();
        user.setId(userId);
        user.setLogin(validLogin);
        user.setPassword(minLengthPassword);
        user.setAge(averageAge);
        User actual = registrationService.register(user);
        User expected = storageDao.get(user.getLogin());
        Assertions.assertEquals(expected, actual,
                "Test failed! Min password length value is wrong");
        user.setPassword(lengthPassword8);
        Assertions.assertEquals(expected, actual,
                "Test failed! The registered user does not meet expectations");
    }

    @Test
    void register_greaterLengthPassword_ok() {
        Storage.people.clear();
        StorageDao storageDao = new StorageDaoImpl();
        User user = new User();
        user.setId(userId);
        user.setLogin(validLogin);
        user.setPassword(lengthPassword8);
        user.setAge(averageAge);
        String actual = registrationService.register(user).getPassword();
        String expected = storageDao.get(user.getLogin()).getPassword();
        Assertions.assertEquals(user.getPassword(), actual,
                "Test failed! Greater actual password length value is wrong");
        Assertions.assertEquals(user.getPassword(), expected,
                "Test failed! Greater expected password length value is wrong");
    }

    @Test
    void register_underAgeUser_notOk() {
        Storage.people.clear();
        User user = new User();
        user.setId(userId);
        user.setLogin(validLogin);
        user.setPassword(validPassword);
        user.setAge(underage);
        Assertions.assertThrows(ValidationException.class, () -> registrationService.register(user),
                "Test failed! Age value is wrong");
    }

    @Test
    void register_nullAgeUser_notOk() {
        Storage.people.clear();
        User user = new User();
        user.setId(userId);
        user.setLogin(validLogin);
        user.setPassword(validPassword);
        user.setAge(null);
        Assertions.assertThrows(ValidationException.class, () -> registrationService.register(user),
                "Test failed! Age value is null");
    }

    @Test
    void register_negativeAgeUser_notOk() {
        Storage.people.clear();
        User user = new User();
        user.setId(userId);
        user.setLogin(validLogin);
        user.setPassword(validPassword);
        user.setAge(negativeAge);
        Assertions.assertThrows(ValidationException.class, () -> registrationService.register(user),
                "Test failed! Age value is negative");
    }

    @Test
    void register_minAgeUser_ok() {
        Storage.people.clear();
        StorageDao storageDao = new StorageDaoImpl();
        User user = new User();
        user.setId(userId);
        user.setLogin(validLogin);
        user.setPassword(validPassword);
        user.setAge(minAge);
        User actual = registrationService.register(user);
        User expected = storageDao.get(user.getLogin());
        Assertions.assertEquals(expected, actual,
                "Test failed! Min age value is wrong");
    }

    @Test
    void register_overAgeUser_ok() {
        Storage.people.clear();
        StorageDao storageDao = new StorageDaoImpl();
        User user = new User();
        user.setId(userId);
        user.setLogin(validLogin);
        user.setPassword(validPassword);
        user.setAge(averageAge);
        User actual = registrationService.register(user);
        User expected = storageDao.get(user.getLogin());
        Assertions.assertEquals(expected, actual,
                "Test failed! Over age value is wrong");
    }

}
