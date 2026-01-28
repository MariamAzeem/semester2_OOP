import java.util.ArrayList;

public class Country {
    String name;
    Double area;
    Continent LocatedIn;
    Double population = 0.0;
    ArrayList <City> cities = new ArrayList<City>();

    Country(String name, Double area){
        this. name = name;
        this. area = area;
    }

    void calcPopulation(){
        for(int i = 0; i < cities.size(); i++){
            population += cities.get(i).population;
        }
    }

    void addCity(City C){
        cities.add(C);
        C.LocatedIn = this;
    }

//    City getCity(String name){
//         for(int i = 0; i < cities.size(); i++){
//             if(cities.get(i).name = )
//         }
//     }

    public String toString(){
        StringBuffer cityBuf = new StringBuffer();
        for(int i = 0; i < cities.size(); i++){
            cityBuf.append(cities.get(i).toString());
        }
        return ("Name " + name + ", Area " + area + " km(sq), Population " + population + "\n" + cityBuf + "\n");
    }
}
