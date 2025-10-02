public class main {

    public static void main(String[] args) {

        Owner me = new Owner("Richard","Ohio");

        Cat oreo = new Cat("Oreo", 8, me);
        oreo.SetBreed(("Maine Coon"));
        oreo.SetColorPattern("black and grey");

        Cat frazzle = new Cat("Frazzle", 16, me);

        Dog oliver = new Dog("Oliver", "Snauzer", 13, me);

        Pet pet = new Pet("name", 6, me);

        System.out.println(oreo.toString());
        System.out.println(oliver.toString());
        System.out.println(pet.toString());
        System.out.println("****");
        oreo.TakeABath();
        oliver.TakeABath();
        pet.TakeABath();
        System.out.println("****");
        me.ReportAllPets();
        System.out.println("****");
        me.AddPet(oliver);
        me.AddPet(oreo);
        me.AddPet(frazzle);
        me.AddPet(pet);
        me.ReportAllPets();
        System.out.println("****");


        Pet demo = oreo;
        demo.name = "Oreo The Great";
        System.out.println(oreo.toString());
        System.out.println(demo.toString());
        oreo.Meow();
        //demo.Meow();


        /* Remove the comments on the code below when ready to do the assignment. 
        DO NOT ALTER ANY OF THE CODE OTHER THAN REMOVING THE COMMENT SYMBOLS.
        There should be no compile or runtime errors when running the code.
        Optionaly, you can delete all the code above this comment that is associated
        with the lecture to clean up your output.
        Follow the directions in PetSalon.java
        Your output does not need to match exactly. Feel free to use different names.
        Example output:
Salon Created
The owner is Alice Johnson
They have 2 pets.
Buddy is a dog and a Husky and is 5 years old.
Whiskers is a cat and a Persian and is 2 years old. They have Orange tabby fur.
{}{}{}{}{}{}{}{}
The owner is Bob Smith
They have 2 pets.
Rocky is a dog and a German Shepherd and is 4 years old.
Shadow is a cat and a Maine Coon and is 6 years old. They have Black fur.
{}{}{}{}{}{}{}{}
The owner is Carol Brown
They have 2 pets.
Cooper is a dog and a Husky and is 4 years old.
Mittens is a cat and a British Shorthair and is 1 years old. They have Gray fur.
{}{}{}{}{}{}{}{}
Buddy howls the song of its people
Whiskers deploys the murder mittens and attempts escape.
Rocky pants and looks at you.
Shadow looks annoyed but otherwise is calm.
Cooper howls the song of its people
Mittens deploys the murder mittens and attempts escape.
        */

        //This is code. Remove the comments. DO NOT CHANGE THESE LINES.
        // PetSalon salon = new PetSalon();
        // salon.SetupOwners();
        // salon.ReportAllOwners();
        // salon.BatheAllPets();

    }
}
