
package core.basesyntax.service;

import core.basesyntax.dao.StorageDao;
import core.basesyntax.dao.StorageDaoImpl;
import core.basesyntax.exception.RegistrationException;
import core.basesyntax.model.User;

public class RegistrationServiceImpl implements RegistrationService {
    private static final int MIN_AGE = 18;
    private static final int MIN_LENGTH = 6;

    private final StorageDao storageDao = new StorageDaoImpl();

    @Override
    public User register(User user) {
        if (user == null) {
            throw new RegistrationException("User cannot be null");
        }

        if (user.getLogin() == null
                || user.getLogin().length() < MIN_LENGTH) {
            throw new RegistrationException(
                    "The login must be at least " + MIN_LENGTH
                            + " characters long");
        }

        if (user.getPassword() == null
                || user.getPassword().length() < MIN_LENGTH) {
            throw new RegistrationException(
                    "The password must be at least " + MIN_LENGTH
                            + " characters long");
        }

        if (user.getAge() == null || user.getAge() < MIN_AGE) {
            throw new RegistrationException(
                    "The user must be at least " + MIN_AGE + " years old.");
        }

        if (storageDao.get(user.getLogin()) != null) {
            throw new RegistrationException(
                    "A user with this login already exists");
        }

        storageDao.add(user);
        return user;
    }
}
