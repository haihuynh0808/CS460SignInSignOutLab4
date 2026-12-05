package com.example.cs460signinsignoutlab4.models;

import java.io.Serializable;

/**
 * Represents a user profile that can be passed between activities using serialization.
 */
public class User implements Serializable {
    public String firstname, lastname, image, email, token, id;
}
