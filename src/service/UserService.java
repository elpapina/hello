package service;

import model.User;

import java.util.*;
import java.util.stream.Collectors;

public class UserService {

    public List<String> getEmailsSortedForUsersOlderThan25(List<User> users) {
        return users.stream()
                .filter(user -> user.getAge() > 25)
                .map(User::getEmail)
                .sorted()
                .collect(Collectors.toList());
    }

    public Optional<User> findOldestUser(List<User> users) {
        return users.stream()
                .max(Comparator.comparingInt(User::getAge));
    }

    public boolean hasAdmin(List<User> users) {
        return users.stream()
                .anyMatch(user -> "ADMIN".equalsIgnoreCase(user.getRole()));
    }

    public Map<String, List<User>> groupByRole(List<User> users) {
        return users.stream()
                .collect(Collectors.groupingBy(User::getRole));
    }

    public String joinNames(List<User> users) {
        return users.stream()
                .map(User::getName)
                .collect(Collectors.joining(", "));
    }
}