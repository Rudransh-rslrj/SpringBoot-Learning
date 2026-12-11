package in.rshekhar3;

public class PaymentService {

    OrderService orderService;
    public PaymentService(OrderService orderService) {
        this.orderService = orderService;
    }
    public void pay(){
        System.out.println("payed");

        orderService.oderDetails();
    }


}
