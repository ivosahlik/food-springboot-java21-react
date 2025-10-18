package cz.ivosahlik.foodapp.payment.services;

import cz.ivosahlik.foodapp.payment.dtos.PaymentDTO;
import cz.ivosahlik.foodapp.response.Response;

import java.util.List;

public interface PaymentService {

    Response<?> initializePayment(PaymentDTO paymentDTO);
    void updatePaymentForOrder(PaymentDTO paymentDTO);
    Response<List<PaymentDTO>> getAllPayments();
    Response<PaymentDTO> getPaymentById(Long paymentId);

}
