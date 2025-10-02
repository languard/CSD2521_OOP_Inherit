public class Cat extends Pet {

    //yes, cats get two properties because I like cats more than dogs
    //even if both are adorable.
    protected String breed;
    protected String colorPattern;

    public Cat(String name, int age, Owner owner)
    {
        super(name, age, owner);
        this.breed = "unknown";
        this.colorPattern = "unknown";
    }

    public Cat(String name, String breed, String colorPattern, int age, Owner owner)
    {
        super(name, age, owner);
        this.breed = breed;
        this.colorPattern = colorPattern;
    }

    public void SetBreed(String breed)
    {
        this.breed = breed;
    }

    public String GetBreed()
    {
        return this.breed;
    }

    public void SetColorPattern(String colorPattern)
    {
        this.colorPattern = colorPattern;
    }

    public String GetColorPattern()
    {
        return this.colorPattern;
    }

    public void TakeABath()
    {
        if(this.breed.equalsIgnoreCase("maine coon"))
        {
            System.err.println(this.name + " looks annoyed but otherwise is calm.");
        }
        else
        {
            System.err.println(this.name + " deploys the murder mittens and attempts escape.");
        }
    }

    public String toString()
    {
        return this.name + " is a cat and a " + this.breed + " and is " + this.age + " years old. They have " + this.colorPattern + " fur.";
    }

    public void Meow()
    {
        System.out.println("Meow!");
    }
}

