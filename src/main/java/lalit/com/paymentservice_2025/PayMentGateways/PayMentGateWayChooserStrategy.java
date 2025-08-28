package lalit.com.paymentservice_2025.PayMentGateways;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class PayMentGateWayChooserStrategy {
    @Autowired
    private RazorPayGateWay razorPayGateWay;
    @Autowired
    private StripeGateWay stripeGateWay;

    public IPayMentGateway getBestPayMentGateway() {
        return razorPayGateWay;
    }
}
