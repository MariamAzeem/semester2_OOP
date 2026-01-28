public class City{
    String name;
    Double population;
    Country LocatedIn;
     
    City(String name){
        this.name = name;
    }

    City(String name, Double population){
        this.name = name;
        this.population = population;
    }

    void setPopulation(Double population){
        this.population = population;
    }

    // Double getPopulation(){
    //     return population;
    // }

    public String toString(){
        return ("Name " + name + ", Population " + population + ", Located in " + LocatedIn.name + "\n");
    }
}