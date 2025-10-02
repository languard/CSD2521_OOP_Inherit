public class Dog extends Pet{

    protected String breed;

    public Dog(String name, int age, Owner owner)
    {
        super(name, age, owner);
        this.breed = "Unknown";
    }

    public Dog(String name, String breed, int age, Owner owner)
    {
        super(name, age, owner);
        this.breed = breed;
    }

    public void TakeABath()
    {
        if(this.breed.toLowerCase().equals("husky"))
        {
            System.err.println(this.name + " howls the song of its people");
        }
        else
        {
            System.err.println(this.name + " pants and looks at you.");
        }
    }

    public void SetBreed(String breed)
    {
        this.breed = breed;
    }

    public String GetBreed()
    {
        return this.breed;
    }

    public String toString()
    {
        return this.name + " is a dog and a " + this.breed + " and is " + this.age + " years old.";
    }

}
