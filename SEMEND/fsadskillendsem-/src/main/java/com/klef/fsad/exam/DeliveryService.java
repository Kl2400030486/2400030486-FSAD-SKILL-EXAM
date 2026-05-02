package com.klef.fsad.exam;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DeliveryService {

    @Autowired
    private DeliveryRepository deliveryRepository;

    public String addDelivery(Delivery delivery) {
        deliveryRepository.save(delivery);
        return "Delivery Added Successfully";
    }

    public String deleteDelivery(int id) {
        if (deliveryRepository.existsById(id)) {
            deliveryRepository.deleteById(id);
            return "Delivery Deleted Successfully";
        } else {
            return "Delivery ID Not Found";
        }
    }
}