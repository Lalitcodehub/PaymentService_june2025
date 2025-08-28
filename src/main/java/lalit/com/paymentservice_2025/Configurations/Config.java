package lalit.com.paymentservice_2025.Configurations;

import com.razorpay.RazorpayClient;
import com.razorpay.RazorpayException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class Config {

    @Value("${razpay.id}")
    private String razorpayid;
    @Value("${razpay.secret}")
    private String razorpaySecret;
    @Bean
    RazorpayClient razorpayClient() throws RazorpayException {
        return new RazorpayClient(razorpayid,razorpaySecret);
    }
}
