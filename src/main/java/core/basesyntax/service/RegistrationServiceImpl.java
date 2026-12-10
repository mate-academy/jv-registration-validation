package core.basesyntax.service;

import core.basesyntax.dao.StorageDao;
import core.basesyntax.dao.StorageDaoImpl;
import core.basesyntax.exceptions.ValidationException;
import core.basesyntax.model.User;

public class RegistrationServiceImpl implements RegistrationService {
    private final StorageDao storageDao = new StorageDaoImpl();
    private final int minLoginLength = 6;
    private final int minPasswordLength = 6;
    private final int minAge = 18;

    @Override
    public User register(User user) {
        if (user == null) {
            throw new ValidationException("Test failed! user value is null");
        }
        if (user.getLogin() == null || user.getLogin().length() < minLoginLength) {
            throw new ValidationException(
                    "The length of login contains less than 6 chars or login is null");
        }
        if (user.getPassword() == null || user.getPassword().length() < minPasswordLength) {
            throw new ValidationException(
                    "The length of password contains less than 6 chars or password is null");
        }
        if (user.getAge() == null || user.getAge() < minAge) {
            throw new ValidationException("The age is less than 18 age or age is null");
        }
        if (storageDao.get(user.getLogin()) != null) {
            throw new ValidationException(
                    "Login is wrong,there is user with  login in the Storage yet");
        }
        return storageDao.add(user);
    }
}
