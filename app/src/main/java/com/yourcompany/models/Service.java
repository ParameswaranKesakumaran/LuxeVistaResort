package com.yourcompany.luxevistaresort.models;

public class Service {
    private String serviceId;
    private String serviceName;
    private String serviceImage;
    private String servicePrice;  // 🔹 change double → String
    private String serviceDescription;

    public Service() {}

    public Service(String serviceId, String serviceName, String serviceImage, String servicePrice, String serviceDescription) {
        this.serviceId = serviceId;
        this.serviceName = serviceName;
        this.serviceImage = serviceImage;
        this.servicePrice = servicePrice;
        this.serviceDescription = serviceDescription;
    }

    public String getServiceId() { return serviceId; }
    public String getServiceName() { return serviceName; }
    public String getServiceImage() { return serviceImage; }
    public String getServicePrice() { return servicePrice; }
    public String getServiceDescription() { return serviceDescription; }

    public void setServiceId(String serviceId) { this.serviceId = serviceId; }
    public void setServiceName(String serviceName) { this.serviceName = serviceName; }
    public void setServiceImage(String serviceImage) { this.serviceImage = serviceImage; }
    public void setServicePrice(String servicePrice) { this.servicePrice = servicePrice; }
    public void setServiceDescription(String serviceDescription) { this.serviceDescription = serviceDescription; }
}
