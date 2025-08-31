public class Main {
    public static void main(String[] args) {

        ComputerCase theCase = new ComputerCase("2208","Dell","240");
        Monitor theMonitor = new Monitor("27 inch beast","Acer",27,"25401440");
        Motherboard theMotherboard = new Motherboard("BJ-200", "Asus", 4, 6, "v2.44");
        PersonalCompuer thePC = new PersonalCompuer("2208","Dell", theCase, theMonitor, theMotherboard);

        thePC.powerUp();
//        thePC.getMonitor().drawPixelAt(10,10,"red");
//        thePC.getMotherboard().loadProgram("Windows OS");
//        thePC.getComputerCase().pressPowerButton();01970366446
    }
}
