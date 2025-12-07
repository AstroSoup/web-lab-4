package ru.astrosoup.authmessagebrocker.services;

import com.github.benmanes.caffeine.cache.Cache;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.sse.Sse;
import jakarta.ws.rs.sse.SseEventSink;
import ru.astrosoup.authmessagebrocker.DTOs.EventMessage;

import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

public class ConnectionManagementService {

    private Map<EventMessage.Type, Set<SseEventSink>> subscriptions = new ConcurrentHashMap<>();

    public void subscribe(SseEventSink sseEventSink, Set<EventMessage.Type> eventTypes) {
        for (EventMessage.Type eventType : eventTypes) {
            subscriptions.getOrDefault(eventType, new HashSet<>()).add(sseEventSink);
        }
    }

    public void unsubscribe(SseEventSink sseEventSink) {
        for (EventMessage.Type eventType : subscriptions.keySet()) {
            Set<SseEventSink> subscribers = getSubscribers(eventType);
            subscribers.remove(sseEventSink);
        };
    }

    public Set<SseEventSink> getSubscribers(EventMessage.Type eventType) {
        return subscriptions.getOrDefault(eventType, new HashSet<>());
    }



}
