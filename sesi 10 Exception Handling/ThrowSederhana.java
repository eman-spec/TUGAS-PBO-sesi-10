public class ThrowSederhana {
    
    public static void main(String[] args) {
        
        int umur = 30;

        if (umur < 17) {

            throw new ArithmeticException("Umur belum cukup");

        }

        System.out.println("Boleh membuat sim");
    }
}
