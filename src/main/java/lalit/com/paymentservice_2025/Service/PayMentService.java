package lalit.com.paymentservice_2025.Service;


import lalit.com.paymentservice_2025.DTOs.InitiatePayMentDTO;
import lalit.com.paymentservice_2025.PayMentGateways.IPayMentGateway;
import lalit.com.paymentservice_2025.PayMentGateways.PayMentGateWayChooserStrategy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PayMentService implements PayMentServiceIn{
   @Autowired
   private PayMentGateWayChooserStrategy payMentGateWayChooserStrategy;


    @Override
    public String initiatePayMent(InitiatePayMentDTO initiatePayMentDTO) {
       IPayMentGateway payMentGateway =  payMentGateWayChooserStrategy.getBestPayMentGateway();
       return payMentGateway.generatePayMentLink(initiatePayMentDTO.getAmmount(),
                   initiatePayMentDTO.getOrderid(),initiatePayMentDTO
               .getPhoneNo(),initiatePayMentDTO.getName(),initiatePayMentDTO.getEmail());
    }
}
