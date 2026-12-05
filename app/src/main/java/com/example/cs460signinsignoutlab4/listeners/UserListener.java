package com.example.cs460signinsignoutlab4.listeners;

import com.example.cs460signinsignoutlab4.models.User;

/**
 * Defines the callback for choosing a chat partner.
 */
public interface UserListener {
    /**
     * Handles selection of a registered user.
     *
     * @param user selected user
     */
    void onUserClicked(User user);
}
