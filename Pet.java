public class Pet {

    protected String name;
    protected int age;
    protected Owner owner;

    public Pet(String name, int age, Owner owner)
    {
        this.name = name;
        this.age = age;
        this.owner = owner;
    }

    public void ChangeName(String newName)
    {
        this.name = newName;
    }

    public String GetName()
    {
        return this.name;
    }

    public void ChangeAge(int newAge)
    {
        this.age = newAge;
    }

    public int GetAge()
    {
        return this.age;
    } 
    
    public void TakeABath()
    {
        System.err.println("Not Defined for Generic Pet");
    }

    
}
