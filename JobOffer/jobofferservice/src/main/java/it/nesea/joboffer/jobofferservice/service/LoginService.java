package it.nesea.joboffer.jobofferservice.service;

import it.nesea.joboffer.jobofferservice.database.model.User;

import java.util.Optional;

public interface LoginService {

    Optional<User> login(String username, String password);
}
