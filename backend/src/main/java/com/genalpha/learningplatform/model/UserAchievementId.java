package com.genalpha.learningplatform.model;

import java.io.Serializable;
import java.util.Objects;
import java.util.UUID;

public class UserAchievementId implements Serializable {
    
    private UUID user;
    private UUID achievement;

    public UserAchievementId() {
    }

    public UserAchievementId(UUID user, UUID achievement) {
        this.user = user;
        this.achievement = achievement;
    }

    public UUID getUser() {
        return user;
    }

    public void setUser(UUID user) {
        this.user = user;
    }

    public UUID getAchievement() {
        return achievement;
    }

    public void setAchievement(UUID achievement) {
        this.achievement = achievement;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (!(o instanceof UserAchievementId))
            return false;
        UserAchievementId that = (UserAchievementId) o;
        return Objects.equals(user, that.user) && Objects.equals(achievement, that.achievement);
    }

    @Override
    public int hashCode() {
        return Objects.hash(user, achievement);
    }
}


