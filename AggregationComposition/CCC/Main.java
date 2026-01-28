public class Main {
    public static void main(String[] args) {
        Continent C1 = new Continent("Asia", 31033131.0);
        Continent C2 = new Continent("Africa", 29648481.0);
        Continent C3 = new Continent("Europe", 22134710.0);
        Continent C4 = new Continent("North America", 21329947.0);
        Continent C5 = new Continent("South America", 17461112.0);
        Continent C6 = new Continent("Australia", 8486460.0);
        Continent C7 = new Continent("Antarctica", 13720000.0);

        C1.addCountry(new Country("Pakistan", 907464.0));
        C1.getCountry("Pakistan").addCity(new City("Hyderabad", 1921275.0));
        C1.getCountry("Pakistan").addCity(new City("Karachi", 200000000.0));
        C1.getCountry("Pakistan").addCity(new City("Lahore",13004135.0));
        C1.getCountry("Pakistan").addCity(new City("Islamabad",1108872.0));
        C1.getCountry("Pakistan").addCity(new City("Multan", 5362305.0));

        C1.addCountry(new Country("China", 1411000000000.0));
        C1.getCountry("China").addCity(new City("Chongqing", 31910000.0));
        C1.getCountry("China").addCity(new City("Beijing", 21860000.0));
        C1.getCountry("China").addCity(new City("Shanghai",24870000.0));
        C1.getCountry("China").addCity(new City("Tianjin",13860000.0));
        C1.getCountry("China").addCity(new City("Guangzhou", 18827000.0));

        C2.addCountry(new Country("Algeria", 2381741.0));
        C2.getCountry("Algeria").addCity(new City("Algeris", 2854000.0));
        C2.getCountry("Algeria").addCity(new City("Oran", 922000.0));
        C2.getCountry("Algeria").addCity(new City("Constantine", 450000.0));
        C2.getCountry("Algeria").addCity(new City("Annaba", 4000000.0));
        C2.getCountry("Algeria").addCity(new City("Blida", 331779.0));
        
        C3.addCountry(new Country("France", 551695.0));
        C3.getCountry("France").addCity(new City("Paris", 11142000.0));
        C3.getCountry("France").addCity(new City("Marseille", 16050000.0));
        C3.getCountry("France").addCity(new City("Lyon", 1719000.0));
        C3.getCountry("France").addCity(new City("Toulouse", 1047000.0));
        C3.getCountry("France").addCity(new City("Nice", 942000.0));

        C4.addCountry(new Country("Canada", 9984670.0));
        C4.getCountry("Canada").addCity(new City("Toronto", 7038000.0));
        C4.getCountry("Canada").addCity(new City("Montreal", 4221000.0));
        C4.getCountry("Canada").addCity(new City("Vancouver", 2581000.0));
        C4.getCountry("Canada").addCity(new City("Calgary", 1581000.0));
        C4.getCountry("Canada").addCity(new City("Edmonton", 1491000.0));

        C5.addCountry(new Country("Brazil", 8515767.0));
        C5.getCountry("Brazil").addCity(new City("Sao Paulo", 22046000.0));
        C5.getCountry("Brazil").addCity(new City("Rio de janerio", 13293000.0));
        C5.getCountry("Brazil").addCity(new City("Brasilia", 4728000.0));
        C5.getCountry("Brazil").addCity(new City("Salvador", 3573000.0));
        C5.getCountry("Brazil").addCity(new City("Fortaleza", 399900.0));

        C6.addCountry(new Country("Australia", 7692024.0));
        C6.getCountry("Australia").addCity(new City("Melbourne", 523000.0));
        C6.getCountry("Australia").addCity(new City("Sydney", 5121000.0));
        C6.getCountry("Australia").addCity(new City("Brisbane", 2505000.0));
        C6.getCountry("Australia").addCity(new City("Peth", 2118000.0));
        C6.getCountry("Australia").addCity(new City("Adelaide", 1367000.0));

        C1.calcPopulation();
        C2.calcPopulation();
        C3.calcPopulation();
        C4.calcPopulation();
        C5.calcPopulation();
        C6.calcPopulation();
        C7.calcPopulation();

        System.out.println(C1);
        System.out.println(C2);
        System.out.println(C3);
        System.out.println(C4);
        System.out.println(C5);
        System.out.println(C6);
        System.out.println(C7);
    }
}