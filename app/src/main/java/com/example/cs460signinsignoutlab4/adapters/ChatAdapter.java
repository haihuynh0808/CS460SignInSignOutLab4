package com.example.cs460signinsignoutlab4.adapters;

import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.cs460signinsignoutlab4.models.ChatMessage;
import com.example.cs460signinsignoutlab4.databinding.ItemContainerSentMessageBinding;
import com.example.cs460signinsignoutlab4.databinding.ItemContainerReceivedMessageBinding;

import java.util.List;

/**
 * Binds sent and received messages to their respective RecyclerView layouts.
 */
public class ChatAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    private Bitmap receiverProfileImage;
    private final List<ChatMessage> chatMessages;
    private final String sendId;
    public static final int VIEW_TYPE_SENT = 1;
    public static final int VIEW_TYPE_RECEIVE = 2;

    /**
     * Initializes the adapter with messages, receiver image and sender identifier.
     *
     * @param chatMessages messages to display
     * @param receiverProfileImage receiver profile bitmap
     * @param sendId current sender identifier
     */
    public ChatAdapter(List<ChatMessage> chatMessages, Bitmap receiverProfileImage, String sendId) {
        this.chatMessages = chatMessages;
        this.receiverProfileImage = receiverProfileImage;
        this.sendId = sendId;
    }

    /**
     * Inflates the row layout for the requested message type.
     *
     * @param parent parent RecyclerView container
     * @param viewType sent or received row type
     * @return created view holder
     */
    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        if(viewType == VIEW_TYPE_SENT) {
            return new SentMessageViewHolder(ItemContainerSentMessageBinding
                    .inflate(LayoutInflater.from(parent.getContext()),parent,false));
        }
        else {
            return new ReceiverMessageViewHolder(ItemContainerReceivedMessageBinding
                    .inflate(LayoutInflater.from(parent.getContext()),parent,false));
        }
    }

    /**
     * Binds the message at the given position to its row.
     *
     * @param holder row view holder
     * @param position message list position
     */
    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        if(getItemViewType(position) == VIEW_TYPE_SENT) {
            ((SentMessageViewHolder)holder).setData(chatMessages.get(position));
        }
        else {
            ((ReceiverMessageViewHolder)holder).setData(chatMessages.get(position),receiverProfileImage);
        }
    }


    /**
     * Returns the number of messages.
     *
     * @return message count
     */
    @Override
    public int getItemCount() {
        return chatMessages.size();
    }

    /**
     * Chooses the row type based on the message sender.
     *
     * @param position message list position
     * @return sent or received view type
     */
    @Override
    public int getItemViewType (int position) {
        if(chatMessages.get(position).senderId.equals(sendId)) {
            return VIEW_TYPE_SENT;
        }
        else {
            return VIEW_TYPE_RECEIVE;
        }
    }

    /**
     * Holds the views for a sent message.
     */
    static class SentMessageViewHolder extends RecyclerView.ViewHolder {
        private final ItemContainerSentMessageBinding binding;

        /**
         * Initializes the sent-message row binding.
         *
         * @param itemContainerSentMessageBinding binding for the sent row
         */
        public SentMessageViewHolder(ItemContainerSentMessageBinding itemContainerSentMessageBinding) {
            super(itemContainerSentMessageBinding.getRoot());
            binding = itemContainerSentMessageBinding;
        }

        /**
         * Displays the message content and timestamp.
         *
         * @param chatMessage message to display
         */
        void setData (ChatMessage chatMessage) {
            binding.textMessage.setText(chatMessage.message);
            binding.textDateTime.setText(chatMessage.dateTime);
        }
    }

    /**
     * Holds the views for a received message.
     */
    static class ReceiverMessageViewHolder extends RecyclerView.ViewHolder {
        private final ItemContainerReceivedMessageBinding binding;

        /**
         * Initializes the received-message row binding.
         *
         * @param itemContainerReceivedMessageBinding binding for the received row
         */
        public ReceiverMessageViewHolder(ItemContainerReceivedMessageBinding itemContainerReceivedMessageBinding) {
            super(itemContainerReceivedMessageBinding.getRoot());
            binding = itemContainerReceivedMessageBinding;
        }

        /**
         * Displays the message content and timestamp with the receiver profile image.
         *
         * @param chatMessage message to display
         * @param receiverProfileImage receiver profile bitmap
         */
        void setData (ChatMessage chatMessage, Bitmap receiverProfileImage) {
            binding.textMessage.setText(chatMessage.message);
            binding.textDateTime.setText(chatMessage.dateTime);
            binding.imageProfile.setImageBitmap(receiverProfileImage);
        }
    }
}
