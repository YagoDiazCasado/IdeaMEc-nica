package Utils;

import java.util.ArrayList;
import java.util.List;

import Elements.User;

public class GeneralManager {
    public static final int MAX_SKILLS = 12;
    public static final double LEGENDARY_CHANCE = 0.01; // 1%
    public static final double EPIC_CHANCE = 0.05; // 5%
    public static final double RARE_CHANCE = 0.25; // 25%
    public static final double COMMON_CHANCE = 0.7; // 70%
    public static final double PULL_PRICE = 10;
    public static final double MULTI_PULL_PRICE = 90; // X10 pulls
    public static final List<User> USERS = new ArrayList<>();

    public static void addUser(User user) {
        USERS.add(user);
    }

    public static List<User> getUsers() {
        return USERS;
    }
}
