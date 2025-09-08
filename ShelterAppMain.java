package assignment1;
import java.util.*;

public class ShelterAppMain {

    // === Animal Base Class ===
    static abstract class Animal {
        protected int animalId;
        protected String name;
        protected String species;
        protected int age;
        protected String healthStatus;
        protected boolean adopted;
        protected boolean vaccinated;

        public Animal(int animalId, String name, String species, int age, String healthStatus) {
            this.animalId = animalId;
            this.name = name;
            this.species = species;
            this.age = age;
            this.healthStatus = healthStatus;
            this.adopted = false;
            this.vaccinated = false;
        }

        public int getAnimalId() { return animalId; }
        public String getName() { return name; }
        public String getSpecies() { return species; }
        public int getAge() { return age; }
        public String getHealthStatus() { return healthStatus; }
        public boolean isAdopted() { return adopted; }
        public boolean isVaccinated() { return vaccinated; }

        public void setHealthStatus(String healthStatus) { this.healthStatus = healthStatus; }
        public void setVaccinated(boolean vaccinated) { this.vaccinated = vaccinated; }
        public void setAdopted(boolean adopted) { this.adopted = adopted; }

        public abstract void displayProfile();
    }

    // === Dog Subclass ===
    static class Dog extends Animal {
        private String breed;
        private String behavior;

        public Dog(int animalId, String name, int age, String healthStatus, String breed, String behavior) {
            super(animalId, name, "Dog", age, healthStatus);
            this.breed = breed;
            this.behavior = behavior;
        }

        public String getBreed() { return breed; }
        public String getBehavior() { return behavior; }

        @Override
        public void displayProfile() {
            System.out.println("Dog Profile -> ID: " + animalId + " | Name: " + name + " | Breed: " + breed +
                    " | Age: " + age + " | Behavior: " + behavior + " | Health: " + healthStatus +
                    " | Vaccinated: " + vaccinated + " | Adopted: " + adopted);
        }
    }

    // === Cat Subclass ===
    static class Cat extends Animal {
        private String breed;
        private String temperament;

        public Cat(int animalId, String name, int age, String healthStatus, String breed, String temperament) {
            super(animalId, name, "Cat", age, healthStatus);
            this.breed = breed;
            this.temperament = temperament;
        }

        public String getBreed() { return breed; }
        public String getTemperament() { return temperament; }

        @Override
        public void displayProfile() {
            System.out.println("Cat Profile -> ID: " + animalId + " | Name: " + name + " | Breed: " + breed +
                    " | Age: " + age + " | Temperament: " + temperament + " | Health: " + healthStatus +
                    " | Vaccinated: " + vaccinated + " | Adopted: " + adopted);
        }
    }

    // === Adopter Class ===
    static class Adopter {
        private int adopterId;
        private String name;
        private String phone;
        private String preferences;
        private boolean approved;

        public Adopter(int adopterId, String name, String phone, String preferences) {
            this.adopterId = adopterId;
            this.name = name;
            this.phone = phone;
            this.preferences = preferences;
            this.approved = false;
        }

        public int getAdopterId() { return adopterId; }
        public String getName() { return name; }
        public String getPhone() { return phone; }
        public String getPreferences() { return preferences; }
        public boolean isApproved() { return approved; }

        public void setApproved(boolean approved) { this.approved = approved; }

        public void displayAdopter() {
            System.out.println("Adopter -> ID: " + adopterId + " | Name: " + name +
                    " | Phone: " + phone + " | Preferences: " + preferences + " | Approved: " + approved);
        }
    }

    // === ShelterService Class ===
    static class ShelterService {
        private List<Animal> animals = new ArrayList<>();
        private List<Adopter> adopters = new ArrayList<>();
        private List<String> adoptionLogs = new ArrayList<>();

        // Intake
        public void intakeAnimal(Animal animal) {
            animals.add(animal);
            System.out.println("Intake successful: " + animal.getName());
        }

        // Register adopter
        public void registerAdopter(Adopter adopter) {
            adopters.add(adopter);
            System.out.println("Adopter registered: " + adopter.getName());
        }

        // Approve adopter
        public void approveAdopter(int adopterId) {
            for (Adopter a : adopters) {
                if (a.getAdopterId() == adopterId) {
                    a.setApproved(true);
                    System.out.println("Adopter approved: " + a.getName());
                }
            }
        }

        // Match by species
        public Animal matchAdopter(String species) {
            for (Animal a : animals) {
                if (a.getSpecies().equalsIgnoreCase(species) && !a.isAdopted()) {
                    return a;
                }
            }
            return null;
        }

        // Match by breed
        public Animal matchAdopterByBreed(String breed) {
            for (Animal a : animals) {
                if (!a.isAdopted()) {
                    if (a instanceof Dog && ((Dog) a).getBreed().equalsIgnoreCase(breed)) return a;
                    if (a instanceof Cat && ((Cat) a).getBreed().equalsIgnoreCase(breed)) return a;
                }
            }
            return null;
        }

        // Match by age
        public Animal matchAdopterByAge(int minAge, int maxAge) {
            for (Animal a : animals) {
                if (!a.isAdopted() && a.getAge() >= minAge && a.getAge() <= maxAge) {
                    return a;
                }
            }
            return null;
        }

        // Vaccinate
        public void vaccinate(int animalId) {
            for (Animal a : animals) {
                if (a.getAnimalId() == animalId) {
                    a.setVaccinated(true);
                    System.out.println(a.getName() + " has been vaccinated.");
                }
            }
        }

        // Adopt
        public void adoptAnimal(int adopterId, int animalId) {
            Adopter adopter = null;
            Animal animal = null;

            for (Adopter a : adopters) {
                if (a.getAdopterId() == adopterId && a.isApproved()) adopter = a;
            }

            for (Animal an : animals) {
                if (an.getAnimalId() == animalId && !an.isAdopted()) animal = an;
            }

            if (adopter != null && animal != null && animal.isVaccinated()) {
                animal.setAdopted(true);
                adoptionLogs.add("Adoption: " + adopter.getName() + " adopted " + animal.getName());
                System.out.println("Adoption successful!");
            } else {
                System.out.println("Adoption failed. Check approval or vaccination.");
            }
        }

        // Logs
        public void printAdoptionLogs() {
            System.out.println("=== Adoption Logs ===");
            for (String log : adoptionLogs) {
                System.out.println(log);
            }
        }

        public void printAnimalsAwaitingAdoption() {
            System.out.println("=== Animals Awaiting Adoption ===");
            for (Animal a : animals) {
                if (!a.isAdopted()) {
                    a.displayProfile();
                }
            }
        }
    }

    // === Main Method ===
    public static void main(String[] args) {
        ShelterService shelter = new ShelterService();

        // Intake animals
        Animal dog1 = new Dog(1, "Buddy", 3, "Healthy", "Labrador", "Friendly");
        Animal cat1 = new Cat(2, "Whiskers", 2, "Sick", "Persian", "Calm");
        Animal dog2 = new Dog(3, "Rocky", 5, "Healthy", "Beagle", "Energetic");

        shelter.intakeAnimal(dog1);
        shelter.intakeAnimal(cat1);
        shelter.intakeAnimal(dog2);

        // Register adopters
        Adopter adopter1 = new Adopter(100, "Alice", "555-1234", "Dog");
        Adopter adopter2 = new Adopter(101, "Bob", "555-5678", "Cat:Persian");

        shelter.registerAdopter(adopter1);
        shelter.registerAdopter(adopter2);

        // Approve adopters
        shelter.approveAdopter(100);
        shelter.approveAdopter(101);

        // Vaccinate animals
        shelter.vaccinate(1); // Buddy
        shelter.vaccinate(2); // Whiskers

        // Match and adopt
        Animal match1 = shelter.matchAdopter("Dog");
        if (match1 != null) {
            shelter.adoptAnimal(100, match1.getAnimalId());
        }

        Animal match2 = shelter.matchAdopterByBreed("Persian");
        if (match2 != null) {
            shelter.adoptAnimal(101, match2.getAnimalId());
        }

        // Reports
        System.out.println();
        shelter.printAdoptionLogs();
        System.out.println();
        shelter.printAnimalsAwaitingAdoption();
    }
}
