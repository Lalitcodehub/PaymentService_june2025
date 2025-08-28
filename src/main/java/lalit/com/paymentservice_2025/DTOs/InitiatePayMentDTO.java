package lalit.com.paymentservice_2025.DTOs;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class InitiatePayMentDTO{
   private  Long ammount;
   private String orderid ;
    private  String phoneNo;
    private String Name ;
    private String Email;
}
