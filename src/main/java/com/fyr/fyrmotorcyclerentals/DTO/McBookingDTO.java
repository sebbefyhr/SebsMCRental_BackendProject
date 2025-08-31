package com.fyr.fyrmotorcyclerentals.DTO;

import com.fyr.fyrmotorcyclerentals.entities.Customer;
import com.fyr.fyrmotorcyclerentals.entities.Motorcycle;
import jakarta.persistence.*;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.time.LocalDate;


/**
 * Den här klassen är skapad i frontendkursen
 */
public class McBookingDTO implements Serializable {

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate startDate;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate endDate;

    private int totalPriceInSEK;

    private String customer;

    private int mc;

    public McBookingDTO(){

    }

    public McBookingDTO(LocalDate startDate, LocalDate endDate, int totalPriceInSEK, String customer, int mc) {
        this.startDate = startDate;
        this.endDate = endDate;
        this.totalPriceInSEK = totalPriceInSEK;
        this.customer = customer;
        this.mc = mc;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public int getTotalPriceInSEK() {
        return totalPriceInSEK;
    }

    public void setTotalPriceInSEK(int totalPriceInSEK) {
        this.totalPriceInSEK = totalPriceInSEK;
    }

    public String getCustomer() {
        return customer;
    }

    public void setCustomer(String customer) {
        this.customer = customer;
    }

    public int getMc() {
        return mc;
    }

    public void setMc(int mc) {
        this.mc = mc;
    }

    @Override
    public String toString() {
        return "McBookingDTO{" +
                "startDate=" + startDate +
                ", endDate=" + endDate +
                ", totalPriceInSEK=" + totalPriceInSEK +
                ", customer='" + customer + '\'' +
                ", mc=" + mc +
                '}';
    }
}
