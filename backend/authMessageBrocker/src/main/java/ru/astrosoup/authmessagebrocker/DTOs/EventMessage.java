package ru.astrosoup.authmessagebrocker.DTOs;

import lombok.Data;

@Data
public class EventMessage {

    // Other types can be added if needed, but for now one will suffice
    public enum EventType {
        USER_ACCESS_REVOKED,
    }

    EventType type;
    String message;

}
