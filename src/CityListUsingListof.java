import java.util.List;

public class CityListUsingListof {
    public static void main(String[] args) {
     
     List<String> list = List.of("Hyderabad", "Chennai", "Pune");
     CityList cl=new CityList(list);
     cl.displayCities();
     String newCiti=IO.readln();
     if(!newCiti.isEmpty()){
        cl.addCity(newCiti);
     }
     else{
        IO.println("Invalid name to add in the list");
     }
       
    }
}
class CityList{
    List<String> cities;
    
    public CityList(List<String> cities)
    {
        this.cities=cities;
    }

    public void displayCities()
    {
        IO.println("Cities: "+cities);
    }
    public void addCity(String city)
    {
        try{
            cities.add(city);
        }
        catch(UnsupportedOperationException e){
            IO.println("Cannot modify the list");
        }
       
    }
}

