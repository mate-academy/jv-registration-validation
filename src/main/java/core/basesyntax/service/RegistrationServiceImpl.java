package core.basesyntax.service;

import core.basesyntax.dao.StorageDao;
import core.basesyntax.dao.StorageDaoImpl;
import core.basesyntax.exception.RegistrationException;
import core.basesyntax.model.User;

public class RegistrationServiceImpl implements RegistrationService {

    private final StorageDao storageDao = new StorageDaoImpl();

    private static final int MIN_AGE = 18;
    private static final int MIN_LENGTH = 6;

    @Override
    public User register(User user) {

        if (user == null) {
            throw new RegistrationException("User nie może być null");
        }

        if (user.getLogin() == null || user.getLogin().length() < MIN_LENGTH) {
            throw new RegistrationException("Login musi mieć przynajmniej 6 znaków");
        }

        if (user.getPassword() == null || user.getPassword().length() < MIN_LENGTH) {
            throw new RegistrationException("Hasło musi mieć przynajmniej 6 znaków");
        }

        if (user.getAge() == null || user.getAge() < MIN_AGE) {
            throw new RegistrationException("Wiek użytkownika musi wynosić przynajmniej 18 lat");
        }

        if (storageDao.get(user.getLogin()) != null) {
            throw new RegistrationException("Użytkownik o takim loginie już istnieje");
        }

        storageDao.add(user);
        return user;
    }
}