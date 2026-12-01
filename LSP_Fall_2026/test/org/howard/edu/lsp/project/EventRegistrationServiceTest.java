package org.howard.edu.lsp.project;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDateTime;
import java.util.List;

import org.howard.edu.lsp.project.exception.DuplicateIdentifierException;
import org.howard.edu.lsp.project.exception.EntityNotFoundException;
import org.howard.edu.lsp.project.exception.InvalidOperationException;
import org.howard.edu.lsp.project.model.Attendee;
import org.howard.edu.lsp.project.model.Event;
import org.howard.edu.lsp.project.model.EventStatus;
import org.howard.edu.lsp.project.model.Registration;
import org.howard.edu.lsp.project.model.RegistrationStatus;
import org.howard.edu.lsp.project.service.EventRegistrationService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Comprehensive JUnit 5 test suite for the Howard University Event Registration System.
 * Verifies all functional requirements, business rules, edge cases, and custom exceptions.
 *
 * @author Student
 */
public class EventRegistrationServiceTest {
    private EventRegistrationService service;
    private LocalDateTime futureDate;
    private LocalDateTime currentTime;

    /**
     * Initializes a fresh EventRegistrationService and reference timestamps before each test.
     */
    @BeforeEach
    public void setUp() {
        service = new EventRegistrationService();
        currentTime = LocalDateTime.of(2026, 11, 1, 10, 0);
        futureDate = LocalDateTime.of(2026, 12, 15, 14, 0);
    }

    /**
     * Verifies creating and retrieving an event with valid parameters.
     */
    @Test
    public void testCreateAndGetEventSuccess() {
        Event event = service.createEvent("EVT-101", "Homecoming Gala",
                "Annual university celebration", "Cramton Auditorium", futureDate, 200);
        assertNotNull(event);
        assertEquals("EVT-101", event.getEventId());
        assertEquals("Homecoming Gala", event.getName());
        assertEquals(EventStatus.OPEN, event.getStatus());
        assertEquals(200, event.getCapacity());

        Event retrieved = service.getEvent("EVT-101");
        assertSame(event, retrieved);
    }

    /**
     * Verifies duplicate event identifiers throw DuplicateIdentifierException.
     */
    @Test
    public void testCreateDuplicateEventThrowsException() {
        service.createEvent("EVT-101", "Tech Talk", "AI Seminar", "Mackey", futureDate, 50);
        assertThrows(DuplicateIdentifierException.class, () ->
                service.createEvent("EVT-101", "Other Event", "Desc", "LKD", futureDate, 30));
    }

    /**
     * Verifies creating an event with invalid capacity or blank ID throws InvalidOperationException.
     */
    @Test
    public void testCreateEventInvalidInputsThrowException() {
        assertThrows(InvalidOperationException.class, () ->
                service.createEvent("EVT-102", "Zero Cap", "Desc", "Hall", futureDate, 0));
        assertThrows(InvalidOperationException.class, () ->
                service.createEvent("   ", "Blank ID", "Desc", "Hall", futureDate, 10));
    }

    /**
     * Verifies retrieving a nonexistent event throws EntityNotFoundException.
     */
    @Test
    public void testGetMissingEventThrowsException() {
        assertThrows(EntityNotFoundException.class, () -> service.getEvent("EVT-999"));
    }

    /**
     * Verifies updating event details prior to the event date succeeds.
     */
    @Test
    public void testUpdateEventBeforeEventDateSuccess() {
        service.createEvent("EVT-101", "Old Name", "Old Desc", "Room 101", futureDate, 50);
        LocalDateTime newDate = futureDate.plusDays(2);
        Event updated = service.updateEvent("EVT-101", "New Name", "New Desc",
                "Room 202", newDate, 75, currentTime);

        assertEquals("New Name", updated.getName());
        assertEquals("Room 202", updated.getLocation());
        assertEquals(75, updated.getCapacity());
        assertEquals(newDate, updated.getDateTime());
    }

    /**
     * Verifies modifying an event on or after its scheduled date throws InvalidOperationException.
     */
    @Test
    public void testUpdateEventAfterEventDateThrowsException() {
        service.createEvent("EVT-101", "Workshop", "Desc", "Lab", futureDate, 30);
        LocalDateTime afterEvent = futureDate.plusHours(1);
        assertThrows(InvalidOperationException.class, () ->
                service.updateEvent("EVT-101", "Updated", "Desc", "Lab",
                        futureDate.plusDays(1), 30, afterEvent));
    }

    /**
     * Verifies updating event capacity below current active registrations throws InvalidOperationException.
     */
    @Test
    public void testUpdateEventCapacityBelowActiveRegistrationsThrowsException() {
        service.createEvent("EVT-101", "Seminar", "Desc", "Room 1", futureDate, 5);
        service.createAttendee("ATT-1", "Alice", "Smith", "alice@howard.edu");
        service.createAttendee("ATT-2", "Bob", "Jones", "bob@howard.edu");
        service.registerAttendee("ATT-1", "EVT-101");
        service.registerAttendee("ATT-2", "EVT-101");

        assertThrows(InvalidOperationException.class, () ->
                service.updateEvent("EVT-101", "Seminar", "Desc", "Room 1",
                        futureDate, 1, currentTime));
    }

    /**
     * Verifies closing an event changes its status to CLOSED and prevents new registrations.
     */
    @Test
    public void testCloseEventPreventsNewRegistrations() {
        service.createEvent("EVT-101", "Career Fair", "Desc", "Blackburn", futureDate, 100);
        service.createAttendee("ATT-1", "Alice", "Smith", "alice@howard.edu");
        service.closeEvent("EVT-101");

        assertEquals(EventStatus.CLOSED, service.getEvent("EVT-101").getStatus());
        assertThrows(InvalidOperationException.class, () ->
                service.registerAttendee("ATT-1", "EVT-101"));
    }

    /**
     * Verifies canceling an event changes its status to CANCELED and prevents new registrations.
     */
    @Test
    public void testCancelEventPreventsNewRegistrations() {
        service.createEvent("EVT-101", "Concert", "Desc", "Quad", futureDate, 500);
        service.createAttendee("ATT-1", "Alice", "Smith", "alice@howard.edu");
        service.cancelEvent("EVT-101");

        assertEquals(EventStatus.CANCELED, service.getEvent("EVT-101").getStatus());
        assertThrows(InvalidOperationException.class, () ->
                service.registerAttendee("ATT-1", "EVT-101"));
    }

    /**
     * Verifies creating and retrieving an attendee record.
     */
    @Test
    public void testCreateAndGetAttendeeSuccess() {
        Attendee attendee = service.createAttendee("ATT-1", "Maya", "Lin", "maya.lin@howard.edu");
        assertEquals("ATT-1", attendee.getAttendeeId());
        assertEquals("Maya", attendee.getFirstName());
        assertEquals("Lin", attendee.getLastName());
        assertEquals("maya.lin@howard.edu", attendee.getEmail());
        assertSame(attendee, service.getAttendee("ATT-1"));
    }

    /**
     * Verifies duplicate attendee identifiers throw DuplicateIdentifierException.
     */
    @Test
    public void testCreateDuplicateAttendeeThrowsException() {
        service.createAttendee("ATT-1", "Maya", "Lin", "maya@howard.edu");
        assertThrows(DuplicateIdentifierException.class, () ->
                service.createAttendee("ATT-1", "Other", "Person", "other@howard.edu"));
    }

    /**
     * Verifies retrieving a nonexistent attendee throws EntityNotFoundException.
     */
    @Test
    public void testGetMissingAttendeeThrowsException() {
        assertThrows(EntityNotFoundException.class, () -> service.getAttendee("ATT-999"));
    }

    /**
     * Verifies valid registration succeeds and creates an ACTIVE registration with timestamp.
     */
    @Test
    public void testRegisterAttendeeSuccess() {
        service.createEvent("EVT-101", "Hackathon", "Coding", "LKD", futureDate, 2);
        service.createAttendee("ATT-1", "Jordan", "Lee", "jordan@howard.edu");

        Registration reg = service.registerAttendee("ATT-1", "EVT-101");
        assertNotNull(reg.getRegistrationId());
        assertNotNull(reg.getTimestamp());
        assertEquals(RegistrationStatus.ACTIVE, reg.getStatus());
        assertEquals(1, service.getActiveRegistrationCount("EVT-101"));
    }

    /**
     * Verifies an attendee cannot register twice for the same event.
     */
    @Test
    public void testDuplicateRegistrationThrowsException() {
        service.createEvent("EVT-101", "Hackathon", "Coding", "LKD", futureDate, 5);
        service.createAttendee("ATT-1", "Jordan", "Lee", "jordan@howard.edu");
        service.registerAttendee("ATT-1", "EVT-101");

        assertThrows(InvalidOperationException.class, () ->
                service.registerAttendee("ATT-1", "EVT-101"));
    }

    /**
     * Verifies registration fails when event capacity is reached.
     */
    @Test
    public void testRegistrationExceedingCapacityThrowsException() {
        service.createEvent("EVT-101", "VIP Dinner", "Dining", "Lounge", futureDate, 1);
        service.createAttendee("ATT-1", "Jordan", "Lee", "jordan@howard.edu");
        service.createAttendee("ATT-2", "Taylor", "Ray", "taylor@howard.edu");

        service.registerAttendee("ATT-1", "EVT-101");
        assertThrows(InvalidOperationException.class, () ->
                service.registerAttendee("ATT-2", "EVT-101"));
    }

    /**
     * Verifies canceling a registration updates status to CANCELED and restores capacity.
     */
    @Test
    public void testCancelRegistrationRestoresCapacity() {
        service.createEvent("EVT-101", "VIP Dinner", "Dining", "Lounge", futureDate, 1);
        service.createAttendee("ATT-1", "Jordan", "Lee", "jordan@howard.edu");
        service.createAttendee("ATT-2", "Taylor", "Ray", "taylor@howard.edu");

        Registration reg1 = service.registerAttendee("ATT-1", "EVT-101");
        assertEquals(1, service.getActiveRegistrationCount("EVT-101"));

        service.cancelRegistration(reg1.getRegistrationId());
        assertEquals(RegistrationStatus.CANCELED, reg1.getStatus());
        assertEquals(0, service.getActiveRegistrationCount("EVT-101"));

        Registration reg2 = service.registerAttendee("ATT-2", "EVT-101");
        assertEquals(RegistrationStatus.ACTIVE, reg2.getStatus());
        assertEquals(1, service.getActiveRegistrationCount("EVT-101"));
    }

    /**
     * Verifies canceling an already canceled registration throws InvalidOperationException.
     */
    @Test
    public void testCancelAlreadyCanceledRegistrationThrowsException() {
        service.createEvent("EVT-101", "Seminar", "Desc", "Room", futureDate, 10);
        service.createAttendee("ATT-1", "Jordan", "Lee", "jordan@howard.edu");
        Registration reg = service.registerAttendee("ATT-1", "EVT-101");
        service.cancelRegistration(reg.getRegistrationId());

        assertThrows(InvalidOperationException.class, () ->
                service.cancelRegistration(reg.getRegistrationId()));
    }

    /**
     * Verifies querying registered attendees for an event returns only active registrations.
     */
    @Test
    public void testGetRegisteredAttendeesForEvent() {
        service.createEvent("EVT-101", "Panel", "Desc", "Auditorium", futureDate, 10);
        service.createAttendee("ATT-1", "Alice", "A", "a@howard.edu");
        service.createAttendee("ATT-2", "Bob", "B", "b@howard.edu");
        service.createAttendee("ATT-3", "Cara", "C", "c@howard.edu");

        Registration r1 = service.registerAttendee("ATT-1", "EVT-101");
        service.registerAttendee("ATT-2", "EVT-101");
        service.registerAttendee("ATT-3", "EVT-101");
        service.cancelRegistration(r1.getRegistrationId());

        List<Attendee> attendees = service.getRegisteredAttendeesForEvent("EVT-101");
        assertEquals(2, attendees.size());
        assertFalse(attendees.stream().anyMatch(a -> a.getAttendeeId().equals("ATT-1")));
    }

    /**
     * Verifies querying registered events for an attendee returns only active registrations.
     */
    @Test
    public void testGetEventsForAttendee() {
        service.createEvent("EVT-101", "Event 1", "Desc", "Loc 1", futureDate, 10);
        service.createEvent("EVT-102", "Event 2", "Desc", "Loc 2", futureDate.plusDays(1), 10);
        service.createEvent("EVT-103", "Event 3", "Desc", "Loc 3", futureDate.plusDays(2), 10);
        service.createAttendee("ATT-1", "Alice", "A", "a@howard.edu");

        service.registerAttendee("ATT-1", "EVT-101");
        Registration r2 = service.registerAttendee("ATT-1", "EVT-102");
        service.cancelRegistration(r2.getRegistrationId());

        List<Event> events = service.getEventsForAttendee("ATT-1");
        assertEquals(1, events.size());
        assertEquals("EVT-101", events.get(0).getEventId());
    }
}
