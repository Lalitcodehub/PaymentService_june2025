package lalit.com.paymentservice_2025.PayMentGateways;
import com.razorpay.PaymentLink;
import org.json.JSONObject;

import com.razorpay.RazorpayClient;
import com.razorpay.RazorpayException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class RazorPayGateWay implements IPayMentGateway{

    @Autowired
    RazorpayClient razorpay;

    @Override
    public String generatePayMentLink(Long ammount, String orderid , String phoneNo,String Name ,String Email)  {
        try {
            JSONObject paymentLinkRequest = new JSONObject();
            paymentLinkRequest.put("amount", ammount);
            paymentLinkRequest.put("currency", "SGD");
            paymentLinkRequest.put("accept_partial", true);
            paymentLinkRequest.put("first_min_partial_amount", 100);
            paymentLinkRequest.put("expire_by", 1798761599);
            paymentLinkRequest.put("reference_id", orderid);
            paymentLinkRequest.put("description", "Payment for policy no #23456");
            JSONObject customer = new JSONObject();
            customer.put("name", phoneNo);
            customer.put("contact", Name);
            customer.put("email", Email);
            paymentLinkRequest.put("customer", customer);
            JSONObject notify = new JSONObject();
            notify.put("sms", true);
            notify.put("email", true);
            paymentLinkRequest.put("notify", notify);
            paymentLinkRequest.put("reminder_enable", true);
            JSONObject notes = new JSONObject();
            notes.put("policy_name", "Life Insurance Policy");
            paymentLinkRequest.put("notes", notes);
            paymentLinkRequest.put("callback_url", "https://example-callback-url.com/");
            paymentLinkRequest.put("callback_method", "get");

            PaymentLink payment = razorpay.paymentLink.create(paymentLinkRequest);
            return payment.get("short_url").toString();
        }catch (RazorpayException e) {
            throw new RuntimeException(e);
        }

    }
}
