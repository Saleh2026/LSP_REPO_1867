package org.howard.edu.lsp.project.model;

import java.time.LocalDateTime;
import org.howard.edu.lsp.project.exception.InvalidOperationException;

/**
 * Represents a university-sponsored event in the Howard University Event Registration System.
 * Encapsulates event metadata, capacity, and lifecycle status (OPEN, CLOSED, CANCELED).
 *
 * @author Saleh
 */
public class Event {
    private final String eventId;
    private String name;
    private String description;
    private String location;
    private LocalDateTime dateTime;
    private int capacity;
    private EventStatus status;

    /**
     * Constructs a new Event with the specified attributes. New events start with status OPEN.
     *
     * @param eventId     the unique event identifier (must be non-null and non-blank)
     * @param name        the event name (must be non-null and non-blank)
     * @param description the event description (must be non-null)
     * @param location    the event location (must be non-null and non-blank)
     * @param dateTime    the scheduled date and time of the event (must be non-null)
     * @param capacity    the maximum attendee capacity (must be greater than 0)
     * @throws InvalidOperationException if any parameter is invalid
     */
    public Event(String eventId, String name, String description, String location,
                 LocalDateTime dateTime, int capacity) {
        validateText(eventId, "Event ID");
        validateText(name, "Event name");
        if (description == null) {
            throw new InvalidOperationException("Event description cannot be null.");
        }
        validateText(location, "Event location");
        if (dateTime == null) {
            throw new InvalidOperationException("Event date and time cannot be null.");
        }
        if (capacity <= 0) {
            throw new InvalidOperationException("Event capacity must be greater than zero.");
        }

        this.eventId = eventId.trim();
        this.name = name.trim();
        this.description = description.trim();
        this.location = location.trim();
        this.dateTime = dateTime;
        this.capacity = capacity;
        this.status = EventStatus.OPEN;
    }

    /**
     * Validates that a required text field is non-null and not blank.
     *
     * @param value     the string value to validate
     * @param fieldName the name of the field for error reporting
     * @throws InvalidOperationException if the string is null or blank
     */
    private void validateText(String value, String fieldName) {
        if (value == null || value.trim().isEmpty()) {
            throw new InvalidOperationException(fieldName + " cannot be null or blank.");
        }
    }

    /**
     * Returns the unique identifier of this event.
     *
     * @return the event ID
     */
    public String getEventId() {
        return eventId;
    }

    /**
     * Returns the name of this event.
     *
     * @return the event name
     */
    public String getName() {
        return name;
    }

    /**
     * Returns the description of this event.
     *
     * @return the event description
     */
    public String getDescription() {
        return description;
    }

    /**
     * Returns the location of this event.
     *
     * @return the event location
     */
    public String getLocation() {
        return location;
    }

    /**
     * Returns the scheduled date and time of this event.
     *
     * @return the event date and time
     */
    public LocalDateTime getDateTime() {
        return dateTime;
    }

    /**
     * Returns the maximum attendee capacity of this event.
     *
     * @return the maximum capacity
     */
    public int getCapacity() {
        return capacity;
    }

    /**
     * Returns the current status of this event (OPEN, CLOSED, or CANCELED).
     *
     * @return the event status
     */
    public EventStatus getStatus() {
        return status;
    }

    /**
     * Updates mutable details of the event.
     *
     * @param name        the updated event name
     * @param description the updated event description
     * @param location    the updated event location
     * @param dateTime    the updated event date and time
     * @param capacity    the updated maximum capacity
     * @throws InvalidOperationException if any parameter is invalid
     */
    public void updateDetails(String name, String description, String location,
                              LocalDateTime dateTime, int capacity) {
        validateText(name, "Event name");
        if (description == null) {
            throw new InvalidOperationException("Event description cannot be null.");
        }
        validateText(location, "Event location");
        if (dateTime == null) {
            throw new InvalidOperationException("Event date and time cannot be null.");
        }
        if (capacity <= 0) {
            throw new InvalidOperationException("Event capacity must be greater than zero.");
        }
        this.name = name.trim();
        this.description = description.trim();
        this.location = location.trim();
        this.dateTime = dateTime;
        this.capacity = capacity;
    }

    /**
     * Closes the event, preventing additional registrations.
     *
     * @throws InvalidOperationException if the event is already canceled
     */
    public void close() {
        if (status == EventStatus.CANCELED) {
            throw new InvalidOperationException("Cannot close a canceled event.");
        }
        this.status = EventStatus.CLOSED;
    }

    /**
     * Cancels the event.
     */
    public void cancel() {
        this.status = EventStatus.CANCELED;
    }
}
