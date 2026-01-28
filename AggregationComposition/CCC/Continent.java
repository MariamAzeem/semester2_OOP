import java.util.ArrayList;

public class Continent {
    String name;
    Double area;
    Double population = 0.0;
    ArrayList <Country> countries = new ArrayList<Country>();
    
    Continent(String name, Double area){
        this.name = name;
        this.area = area;
    }

    void calcPopulation(){
        for(int i = 0; i < countries.size(); i++){
            countries.get(i).calcPopulation();
        }

        for(int i = 0; i < countries.size(); i++){
            population += countries.get(i).population;
        }
    }

    void addCountry(Country C){
        countries.add(C);
        C.LocatedIn = this;
    }

    Country getCountry(String name){
        for(int i = 0; i < countries.size(); i++){
            if(countries.get(i).name == name){
                return countries.get(i);
            }
        }
        return null;
    }

    public String toString(){
        StringBuffer countryBuf = new StringBuffer();
        for(int i = 0; i < countries.size(); i++){
        countryBuf.append(countries.get(i).toString());
        }
        return ("Name " + name + ", Area " + area + " km(sq), Population " + population + "\n" + countryBuf);
    }



}
