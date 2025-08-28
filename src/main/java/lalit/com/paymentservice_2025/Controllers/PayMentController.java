package lalit.com.paymentservice_2025.Controllers;

import lalit.com.paymentservice_2025.DTOs.InitiatePayMentDTO;
import lalit.com.paymentservice_2025.Service.PayMentServiceIn;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class PayMentController {

    @Autowired
    PayMentServiceIn payMentServiceIn;

    @PostMapping
    public String initiatePayment(@RequestBody InitiatePayMentDTO initiatePayMentDTO) {
       return payMentServiceIn.initiatePayMent(initiatePayMentDTO);
    }
}
