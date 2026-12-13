public class main {

    public static void Main(String[] args) {

        BonusService service = new BonusService();

        long result = service.calculature(1000, true);

        System.out.println(result);
    }
}
