public class PopCornMachine {
    private int qte;
//    private String flavor;

    public PopCornMachine(int qte){
        this.qte=qte;
    }



    public void Order(String flavor){
//        this.flavor=flavor;
        System.out.println("Your order " + qte  + flavor + " PopCorn is ready");
    }
}





