package org.howard.edu.lsp.project.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import org.howard.edu.lsp.project.exception.DuplicateIdentifierException;
import org.howard.edu.lsp.project.exception.EntityNotFoundException;
import org.howard.edu.lsp.project.exception.InvalidOperationException;
import org.howard.edu.lsp.project.model.Attendee;
import org.howard.edu.lsp.project.model.Event;
import org.howard.edu.lsp.project.model.EventStatus;
import org.howard.edu.lsp.project.model.Registration;
import org.howard.edu.lsp.project.model.RegistrationStatus;

/**
 * Coordinates all core operations for the Howard University Event Registration System.
 * Manages events, attendees, registrations, and enforces all domain business rules.
 *
 * @author Saleh
 */
public class EventRegistrationService {
    private final Map<String, Event> events;
    private final Map<String, Attendee> attendees;
    private final Map<String, Registration> registrations;

    /**
     * Constructs a new EventRegistrationService with empty event, attendee, and registration stores.
     */
    public EventRegistrationService() {
        this.events = new LinkedHashMap<>();
        this.attendees = new LinkedHashMap<>();
        this.registrations = new LinkedHashMap<>();
    }

    /**
     * Creates a new university-sponsored event.
     *
     * @param eventId     the unique event identifier
     * @param name        the event name
     * @param description the event description
     * @param location    the event location
     * @param dateTime    the scheduled event date and time
     * @param capacity    the maximum attendee capacity
     * @return the newly created Event
     * @throws DuplicateIdentifierException if an event with the same ID already exists
     * @throws InvalidOperationException    if any event field is invalid
     */
    public Event createEvent(String eventId, String name, String description, String location,
                             LocalDateTime dateTime, int capacity) {
        if (eventId != null && events.containsKey(eventId.trim())) {
            throw new DuplicateIdentifierException("Event with ID '" + eventId + "' already exists.");
        }
        Event event = new Event(eventId, name, description, location, dateTime, capacity);
        events.put(event.getEventId(), event);
        return event;
    }

    /**
     * Retrieves an event by its unique identifier.
     *
     * @param eventId the event ID to look up
     * @return the matching Event
     * @throws EntityNotFoundException if no event exists with the given ID
     */
    public Event getEvent(String eventId) {
        Event event = findEventOrNull(eventId);
        if (event == null) {
            throw new EntityNotFoundException("Event with ID '" + eventId + "' not found.");
        }
        return event;
    }

    /**
     * Modifies event details prior to the event's scheduled date and time.
     *
     * @param eventId     the ID of the event to update
     * @param name        the updated event name
     * @param description the updated event description
     * @param location    the updated event location
     * @param newDateTime the updated event date and time
     * @param newCapacity the updated maximum capacity
     * @param currentTime the current timestamp used to verify the event has not yet occurred
     * @return the updated Event
     * @throws EntityNotFoundException   if the event does not exist
     * @throws InvalidOperationException if the event date has already passed, the event is canceled,
     *                                   or newCapacity is less than active registrations
     */
    public Event updateEvent(String eventId, String name, String description, String location,
                             LocalDateTime newDateTime, int newCapacity, LocalDateTime currentTime) {
        Event event = getEvent(eventId);
        if (currentTime == null) {
            throw new InvalidOperationException("Current time cannot be null.");
        }
        if (!currentTime.isBefore(event.getDateTime())) {
            throw new InvalidOperationException("Cannot modify event '" + eventId + "' on or after its scheduled date.");
        }
        if (event.getStatus() == EventStatus.CANCELED) {
            throw new InvalidOperationException("Cannot modify a canceled event.");
        }
        int activeCount = getActiveRegistrationCount(event.getEventId());
        if (newCapacity < activeCount) {
            throw new InvalidOperationException("New capacity (" + newCapacity
                    + ") cannot be less than current active registrations (" + activeCount + ").");
        }
        event.updateDetails(name, description, location, newDateTime, newCapacity);
        return event;
    }

    /**
     * Closes an event, preventing any further registrations.
     *
     * @param eventId the ID of the event to close
     * @throws EntityNotFoundException   if the event does not exist
     * @throws InvalidOperationException if the event is canceled
     */
    public void closeEvent(String eventId) {
        Event event = getEvent(eventId);
        event.close();
    }

    /**
     * Cancels an event.
     *
     * @param eventId the ID of the event to cancel
     * @throws EntityNotFoundException if the event does not exist
     */
    public void cancelEvent(String eventId) {
        Event event = getEvent(eventId);
        event.cancel();
    }

    /**
     * Creates a new attendee record.
     *
     * @param attendeeId the unique attendee identifier
     * @param firstName  the attendee's first name
     * @param lastName   the attendee's last name
     * @param email      the attendee's email address
     * @return the newly created Attendee
     * @throws DuplicateIdentifierException if an attendee with the same ID already exists
     * @throws InvalidOperationException    if any attendee field is invalid
     */
    public Attendee createAttendee(String attendeeId, String firstName, String lastName, String email) {
        if (attendeeId != null && attendees.containsKey(attendeeId.trim())) {
            throw new DuplicateIdentifierException("Attendee with ID '" + attendeeId + "' already exists.");
        }
        Attendee attendee = new Attendee(attendeeId, firstName, lastName, email);
        attendees.put(attendee.getAttendeeId(), attendee);
        return attendee;
    }

    /**
     * Retrieves an attendee by their unique identifier.
     *
     * @param attendeeId the attendee ID to look up
     * @return the matching Attendee
     * @throws EntityNotFoundException if no attendee exists with the given ID
     */
    public Attendee getAttendee(String attendeeId) {
        Attendee attendee = findAttendeeOrNull(attendeeId);
        if (attendee == null) {
            throw new EntityNotFoundException("Attendee with ID '" + attendeeId + "' not found.");
        }
        return attendee;
    }

    /**
     * Registers an existing attendee for an existing OPEN event if capacity is available
     * and the attendee does not already have an active registration for that event.
     *
     * @param attendeeId the ID of the attendee
     * @param eventId    the ID of the event
     * @return the newly created active Registration
     * @throws EntityNotFoundException   if the attendee or event does not exist
     * @throws InvalidOperationException if the event is not OPEN, is at full capacity,
     *                                   or the attendee is already actively registered
     */
    public Registration registerAttendee(String attendeeId, String eventId) {
        Attendee attendee = getAttendee(attendeeId);
        Event event = getEvent(eventId);

        if (event.getStatus() != EventStatus.OPEN) {
            throw new InvalidOperationException("Cannot register for event '" + eventId
                    + "' because its status is " + event.getStatus() + ".");
        }
        if (hasActiveRegistration(attendee.getAttendeeId(), event.getEventId())) {
            throw new InvalidOperationException("Attendee '" + attendeeId
                    + "' is already registered for event '" + eventId + "'.");
        }
        if (getActiveRegistrationCount(event.getEventId()) >= event.getCapacity()) {
            throw new InvalidOperationException("Event '" + eventId + "' has reached maximum capacity.");
        }

        String regId = generateRegistrationId();
        Registration registration = new Registration(regId, attendee, event, LocalDateTime.now());
        registrations.put(regId, registration);
        return registration;
    }

    /**
     * Cancels an existing active registration, freeing up capacity for the event.
     *
     * @param registrationId the unique ID of the registration to cancel
     * @throws EntityNotFoundException   if the registration does not exist
     * @throws InvalidOperationException if the registration is already canceled
     */
    public void cancelRegistration(String registrationId) {
        Registration registration = findRegistrationOrNull(registrationId);
        if (registration == null) {
            throw new EntityNotFoundException("Registration with ID '" + registrationId + "' not found.");
        }
        registration.cancel();
    }

    /**
     * Returns a list of all attendees currently having an ACTIVE registration for the selected event.
     *
     * @param eventId the ID of the event
     * @return a List of registered Attendee objects
     * @throws EntityNotFoundException if the event does not exist
     */
    public List<Attendee> getRegisteredAttendeesForEvent(String eventId) {
        Event event = getEvent(eventId);
        List<Attendee> result = new ArrayList<>();
        for (Registration reg : registrations.values()) {
            if (reg.getStatus() == RegistrationStatus.ACTIVE
                    && reg.getEvent().getEventId().equals(event.getEventId())) {
                result.add(reg.getAttendee());
            }
        }
        return result;
    }

    /**
     * Returns a list of all events for which the selected attendee currently has an ACTIVE registration.
     *
     * @param attendeeId the ID of the attendee
     * @return a List of registered Event objects
     * @throws EntityNotFoundException if the attendee does not exist
     */
    public List<Event> getEventsForAttendee(String attendeeId) {
        Attendee attendee = getAttendee(attendeeId);
        List<Event> result = new ArrayList<>();
        for (Registration reg : registrations.values()) {
            if (reg.getStatus() == RegistrationStatus.ACTIVE
                    && reg.getAttendee().getAttendeeId().equals(attendee.getAttendeeId())) {
                result.add(reg.getEvent());
            }
        }
        return result;
    }

    /**
     * Returns the current number of ACTIVE registrations for a given event.
     *
     * @param eventId the event ID
     * @return the count of active registrations
     */
    public int getActiveRegistrationCount(String eventId) {
        int count = 0;
        for (Registration reg : registrations.values()) {
            if (reg.getStatus() == RegistrationStatus.ACTIVE
                    && reg.getEvent().getEventId().equals(eventId)) {
                count++;
            }
        }
        return count;
    }

    /**
     * Checks whether the attendee currently holds an ACTIVE registration for the specified event.
     *
     * @param attendeeId the attendee ID
     * @param eventId    the event ID
     * @return true if an active registration exists; false otherwise
     */
    private boolean hasActiveRegistration(String attendeeId, String eventId) {
        for (Registration reg : registrations.values()) {
            if (reg.getStatus() == RegistrationStatus.ACTIVE
                    && reg.getAttendee().getAttendeeId().equals(attendeeId)
                    && reg.getEvent().getEventId().equals(eventId)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Generates a unique registration identifier.
     *
     * @return a unique registration ID string
     */
    private String generateRegistrationId() {
        return "REG-" + UUID.randomUUID().toString();
    }

    /**
     * Finds an event by ID or returns null if absent or ID is null.
     *
     * @param eventId the event ID to look up
     * @return the Event if found, or null
     */
    private Event findEventOrNull(String eventId) {
        if (eventId == null) {
            return null;
        }
        return events.get(eventId.trim());
    }

    /**
     * Finds an attendee by ID or returns null if absent or ID is null.
     *
     * @param attendeeId the attendee ID to look up
     * @return the Attendee if found, or null
     */
    private Attendee findAttendeeOrNull(String attendeeId) {
        if (attendeeId == null) {
            return null;
        }
        return attendees.get(attendeeId.trim());
    }

    /**
     * Finds a registration by ID or returns null if absent or ID is null.
     *
     * @param registrationId the registration ID to look up
     * @return the Registration if found, or null
     */
    private Registration findRegistrationOrNull(String registrationId) {
        if (registrationId == null) {
            return null;
        }
        return registrations.get(registrationId.trim());
    }
}
