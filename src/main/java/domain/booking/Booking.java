package domain.booking;

import client.PetAdministrator;
import client.ServicePicker;
import domain.groomer.Groomer;
import domain.owner.Owner;
import domain.pet.Note;
import domain.pet.Pet;
import domain.service.Service;
import strategy.FirstTimePricingStrategy;
import strategy.PricingStrategy;

import java.time.LocalDateTime;
import java.util.List;

public class Booking {
    private final int id;
    private static int nextId = 1;
    private final Owner owner;
    private final Pet pet;
    private Groomer groomer;
    private LocalDateTime appointmentStart;
    private LocalDateTime appointmentEnd;
    private List<Service> services;
    private double price;
    //private final int duration;

    public Booking(Owner owner, Pet pet, Groomer groomer, LocalDateTime appointmentStart, List<Service> services, double price) {
        this.id = generateNextId();
        this.owner = owner;
        this.pet = pet;
        this.groomer = groomer;
        this.appointmentStart = appointmentStart;
        this.appointmentEnd = appointmentEnd;
        this.services = services;
        this.price = price;
        //this.status = status;
        //this.duration = calcDuration(ServicePicker.selectServices, PetAdministrator.petnotes, PetAdministrator.readPet() );
    }
    public Owner getOwner() { return owner; }
    public int getBookingId() { return id; }
    public Pet getPet() { return pet; }
    public Groomer getGroomer() { return groomer; }
    public LocalDateTime getAppointment() { return appointmentStart; }
    public List<Service> getId() { return services; }
    public double getPrice() {return price; }

    private synchronized int generateNextId() {
        return nextId++;
    }
    /*
    private double calculatePrice(int num) {
        if (num > 8) {
            return FirstTimePricingStrategy.calculatePrice(services, domain.pet, domain.pet.getNotes(), domain.groomer);
        }
    }

     */

/*
    private static int calcDuration(List<Service> services, List<Note> notes, Pet domain.pet) {
        int total = domain.pet.getBaseDuration();

        for (Service domain.service : ServicePicker.selectedServices) {
            total += Service.getServiceDuration();
        }

        for (Note note : PetAdministrator.askNotes().size()) {
            total+= Note.getDurationExtra();
        }

        total += domain.pet.estimateExtraDuration();
        return  total;
    }
    */
}
