/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Natalie
 */
public class ParticipantFullData {
    private int participantId;
    private String fullName;
    private String phone;
    private String email;
    private String paymentSystemName;
    private String bankName;
    private String accountNumber;
    private String beginDate;
    private String pan;
    private String expirationDate;

    public ParticipantFullData() {
    }

    public ParticipantFullData(int participantId, String fullName, String phone, String email,
                                String paymentSystemName, String bankName, String accountNumber,
                                String beginDate, String pan, String expirationDate) {
        this.participantId = participantId;
        this.fullName = fullName;
        this.phone = phone;
        this.email = email;
        this.paymentSystemName = paymentSystemName;
        this.bankName = bankName;
        this.accountNumber = accountNumber;
        this.beginDate = beginDate;
        this.pan = pan;
        this.expirationDate = expirationDate;
    }

    public int getParticipantId() {
        return participantId;
    }

    public void setParticipantId(int participantId) {
        this.participantId = participantId;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPaymentSystemName() {
        return paymentSystemName;
    }

    public void setPaymentSystemName(String paymentSystemName) {
        this.paymentSystemName = paymentSystemName;
    }

    public String getBankName() {
        return bankName;
    }

    public void setBankName(String bankName) {
        this.bankName = bankName;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public String getBeginDate() {
        return beginDate;
    }

    public void setBeginDate(String beginDate) {
        this.beginDate = beginDate;
    }

    public String getPan() {
        return pan;
    }

    public void setPan(String pan) {
        this.pan = pan;
    }

    public String getExpirationDate() {
        return expirationDate;
    }

    public void setExpirationDate(String expirationDate) {
        this.expirationDate = expirationDate;
    }

    @Override
    public String toString() {
        return "ParticipantFullData{" +
                "participantId=" + participantId +
                ", fullName='" + fullName + '\'' +
                ", phone='" + phone + '\'' +
                ", email='" + email + '\'' +
                ", paymentSystemName='" + paymentSystemName + '\'' +
                ", bankName='" + bankName + '\'' +
                ", accountNumber='" + accountNumber + '\'' +
                ", beginDate='" + beginDate + '\'' +
                ", pan='" + pan + '\'' +
                ", expirationDate='" + expirationDate + '\'' +
                '}';
    }
}