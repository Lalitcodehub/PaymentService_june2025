package lalit.com.paymentservice_2025.PayMentGateways;

import com.razorpay.RazorpayException;
import org.springframework.stereotype.Component;

@Component
public class StripeGateWay implements  IPayMentGateway{

    @Override
    public String generatePayMentLink(Long ammount, String orderid, String phoneNo, String Name, String Email)  {
        return "";
    }
}
