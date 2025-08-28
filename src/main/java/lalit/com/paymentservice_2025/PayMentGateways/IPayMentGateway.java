package lalit.com.paymentservice_2025.PayMentGateways;

import com.razorpay.RazorpayException;

public interface IPayMentGateway {
    public String generatePayMentLink(Long ammount, String orderid , String phoneNo,String Name ,String Email) ;
}
