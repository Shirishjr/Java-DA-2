package com.example.courseenrollment.bean;

import com.example.courseenrollment.model.Enrollment;
import com.example.courseenrollment.service.DataService;

import java.io.Serializable;
import java.util.Date;

import javax.faces.application.FacesMessage;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ManagedProperty;
import javax.faces.bean.SessionScoped;
import javax.faces.context.FacesContext;

@ManagedBean(name = "paymentBean")
@SessionScoped
public class PaymentBean implements Serializable {

    private String cardHolderName;
    private String cardNumber;
    private String expiryDate;
    private String cvv;

    @ManagedProperty(value = "#{registrationBean}")
    private RegistrationBean registrationBean;

    public String getCardHolderName() { 
        return cardHolderName; 
    }
    
    public void setCardHolderName(String cardHolderName) { 
        this.cardHolderName = cardHolderName; 
    }

    public String getCardNumber() { 
        return cardNumber; 
    }
    
    public void setCardNumber(String cardNumber) { 
        this.cardNumber = cardNumber; 
    }

    public String getExpiryDate() { 
        return expiryDate; 
    }
    
    public void setExpiryDate(String expiryDate) { 
        this.expiryDate = expiryDate; 
    }

    public String getCvv() { 
        return cvv; 
    }
    
    public void setCvv(String cvv) { 
        this.cvv = cvv; 
    }

    public RegistrationBean getRegistrationBean() {
        return registrationBean;
    }

    public void setRegistrationBean(RegistrationBean registrationBean) {
        this.registrationBean = registrationBean;
    }

    public String processPayment() {
        // Basic validation
        if (cardNumber != null && cardNumber.length() == 16 &&
            cvv != null && cvv.length() == 3 &&
            expiryDate != null && !expiryDate.isEmpty() &&
            cardHolderName != null && !cardHolderName.isEmpty()) {

            // Update enrollment status to PAID
            Enrollment enrollment = registrationBean.getCurrentEnrollment();
            enrollment.setStatus("PAID");
            enrollment.setEnrollmentDate(new Date());
            
            // Save enrollment using Hibernate
            DataService.addEnrollment(enrollment);
            
            // Decrease available seats and update course
            enrollment.getCourse().setAvailableSeats(
                enrollment.getCourse().getAvailableSeats() - 1
            );
            DataService.updateCourse(enrollment.getCourse());

            // Clear payment fields
            clearFields();

            return "confirmation.xhtml?faces-redirect=true";
        } else {
            FacesContext.getCurrentInstance().addMessage(null,
                new FacesMessage(FacesMessage.SEVERITY_ERROR,
                    "Payment Failed", "Please check all payment details"));
            return null;
        }
    }

    public String cancelPayment() {
        clearFields();
        registrationBean.setCurrentEnrollment(null);
        return "courses.xhtml?faces-redirect=true";
    }

    private void clearFields() {
        cardHolderName = null;
        cardNumber = null;
        expiryDate = null;
        cvv = null;
    }
}