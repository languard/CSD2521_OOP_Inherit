import java.util.*;

public class Owner {

    private String name;
    private String address;
    private ArrayList<Pet> pets;

    public Owner(String name, String address)
    {
        this.name = name;
        this.address = address;
        this.pets = new ArrayList<Pet>();
    }

    public void ChangeName(String newName)
    {
        this.name = newName;
    }

    public String GetName()
    {
        return this.name;
    }

    public String GetAddress()
    {
        return this.address;
    }

    public void ChangeAddress(String newAddress)
    {
        this.address = newAddress;
    }

    public ArrayList<Pet> GetAllPets()
    {
        return pets;
    }

    public Pet GetPetByName(String petName)
    {
        Pet result = null;

        for(int i=0; i<pets.size(); i++)
        {
            if(pets.get(i).GetName().equals(petName))
            {
                result = pets.get(i);
                break;
            }
        }
        return result;
    }

    public void AddPet(Pet newPet)
    {
        Pet existing = GetPetByName(newPet.name);
        if(existing == null)
        {
            pets.add(newPet);
        }
        else
        {
            System.out.println("Pet already added");
        }
    }

    public void ReportAllPets()
    {
        System.out.println("The owner is " + this.name);
        System.out.println("They have " + pets.size() + " pets.");

        for(int i=0; i<this.pets.size(); i++)
        {
            System.out.println(pets.get(i).toString());
        }
    }
}
