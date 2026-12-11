package easymeals.payments.http;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient("easymeals-orders")
public interface OrderClient {

    public record UpdateOrderStatusRequest(String status) {};
    
    @PatchMapping(value = "/orders/{id}/status")
    void updateOrderStatus(@PathVariable Long id, @RequestBody UpdateOrderStatusRequest request);
    // The request will return the order. What should I do with it?
}

