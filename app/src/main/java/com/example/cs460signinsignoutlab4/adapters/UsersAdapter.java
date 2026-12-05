package com.example.cs460signinsignoutlab4.adapters;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.cs460signinsignoutlab4.databinding.ItemContainerUserBinding;
import com.example.cs460signinsignoutlab4.listeners.UserListener;
import com.example.cs460signinsignoutlab4.models.User;

import android.util.Base64;
import java.util.List;

/**
 * Displays registered chat partners and forwards selection events.
 */
public class UsersAdapter extends RecyclerView.Adapter<UsersAdapter.UserViewHolder> {

    private final List<User> users;
    private final UserListener userListener;

    /**
     * Inflates a user row layout.
     *
     * @param parent parent RecyclerView container
     * @param viewType requested row type
     * @return created user view holder
     */
    @NonNull
    @Override
    public UserViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemContainerUserBinding itemContainerUserBinding = ItemContainerUserBinding
                .inflate(LayoutInflater.from(parent.getContext()),parent,false);
        return new UserViewHolder(itemContainerUserBinding);
    }

    /**
     * Displays the user at the requested position.
     *
     * @param holder user row holder
     * @param position user list position
     */
    @Override
    public void onBindViewHolder(@NonNull UserViewHolder holder, int position) {
        holder.setUserData(users.get(position));
    }

    /**
     * Returns the number of users.
     *
     * @return user count
     */
    @Override
    public int getItemCount() {
        return users.size();
    }

    /**
     * Initializes the adapter with user profiles and a selection callback.
     *
     * @param users profiles to display
     * @param userListener callback for selected users
     */
    public UsersAdapter(List<User> users, UserListener userListener) {
        this.users = users;
        this.userListener = userListener;
    }

    /**
     * Holds the views and selection handler for one user row.
     */
    class UserViewHolder extends RecyclerView.ViewHolder {
        ItemContainerUserBinding binding;

        /**
         * Initializes the user row binding.
         *
         * @param itemContainerUserBinding binding for the user row
         */
        public UserViewHolder(ItemContainerUserBinding itemContainerUserBinding) {
            super (itemContainerUserBinding.getRoot());
            binding = itemContainerUserBinding;
        }

        /**
         * Displays the user name, email and image and connects the selection callback.
         *
         * @param user profile to display
         */
        void setUserData(User user) {
            String fullName = user.firstname + " " + user.lastname;
            binding.textName.setText(fullName.trim());
            binding.textEmail.setText(user.email);
            binding.imageProfile.setImageBitmap(getUserImage(user.image));
            binding.getRoot().setOnClickListener(v -> userListener.onUserClicked(user));
        }
    }

    /**
     * Decodes a Base64 user image.
     *
     * @param encodedImage Base64 profile image
     * @return decoded bitmap
     */
    private Bitmap getUserImage(String encodedImage) {
        byte[] bytes = Base64.decode(encodedImage,Base64.DEFAULT);
        return BitmapFactory.decodeByteArray(bytes,0,bytes.length);
    }
}
