public class Main {
    public static void main(String[] args) {
        //create the instances of each vehicle
        Tesla car1 = new Tesla(5, "Model S", "Red");
        Toyota car2 = new Toyota(4, "Prius", "Blue");
        GM car3 = new GM(3, "Cruise", "White", "robotaxi");

        //test the final_direction method
        car1.final_direction(new String[]{"L", "L", "L"});
        car2.final_direction(new String[]{"R", "R", "R", "L"});
        car3.final_direction(new String[]{"R", "R", "R", "R"});

        //output results
        System.out.println(car1);
        System.out.println(car2);
        System.out.println(car3);
    }
}