import java.util.ArrayList;

// Абстракт класс
abstract class Livestock {
    String name;
    int age;

    public Livestock(String name, int age) {
        this.name = name;
        this.age = age;
    }

    abstract String makeSound();

    void graze() {
        System.out.println(name + " талбайд бэлчинэ.");
    }

    void graze(String food) {
        System.out.println(name + " " + food + " идэж байна.");
    }
}

// Интерфейс
interface WorkRole {
    String performTask();
}

// Морь
class Horse extends Livestock implements WorkRole {
    public Horse(String name, int age) {
        super(name, age);
    }

    @Override
    String makeSound() {
        return "Янцгаана!";
    }

    @Override
    public String performTask() {
        return "Морь уналгад ашиглагдана.";
    }
}

// Хонь
class Sheep extends Livestock {
    public Sheep(String name, int age) {
        super(name, age);
    }

    @Override
    String makeSound() {
        return "Маа!";
    }
}

// Тэмээ
class Camel extends Livestock implements WorkRole {
    public Camel(String name, int age) {
        super(name, age);
    }

    @Override
    String makeSound() {
        return "Буйлна!";
    }

    @Override
    public String performTask() {
        return "Тэмээ ачаа тээвэрлэнэ.";
    }
}

// Ямаа
class Goat extends Livestock {
    public Goat(String name, int age) {
        super(name, age);
    }

    @Override
    String makeSound() {
        return "Май!";
    }
}

// Үхэр
class Cow extends Livestock implements WorkRole {
    public Cow(String name, int age) {
        super(name, age);
    }

    @Override
    String makeSound() {
        return "Мөөрнө!";
    }

    @Override
    public String performTask() {
        return "Үхэр сүү, махны зориулалтаар ашиглагдана.";
    }
}

// Сарлаг
class Yak extends Livestock implements WorkRole {
    public Yak(String name, int age) {
        super(name, age);
    }

    @Override
    String makeSound() {
        return "Хүрхэрнэ!";
    }

    @Override
    public String performTask() {
        return "Сарлаг өндөр уулын бүсэд ачаа зөөдөг.";
    }
}

// Сүрэг
class Herd {
    ArrayList<Livestock> livestock = new ArrayList<>();

    void addLivestock(Livestock animal) {
        livestock.add(animal);
    }

    void dailyRoutine() {
        for (Livestock animal : livestock) {
            System.out.println(animal.name + ": " + animal.makeSound());

            if (animal instanceof WorkRole) {
                System.out.println(((WorkRole) animal).performTask());
            }

            animal.graze();
            System.out.println();
        }
    }
}

// Main class
public class lab7 {
    public static void main(String[] args) {
        Herd herd = new Herd();

        herd.addLivestock(new Horse("Шарга", 4));
        herd.addLivestock(new Sheep("Цагаан", 2));
        herd.addLivestock(new Camel("Ботго", 5));
        herd.addLivestock(new Goat("Бор ямаа", 3));
        herd.addLivestock(new Cow("Алаг үнээ", 6));
        herd.addLivestock(new Yak("Хар сарлаг", 7));

        herd.dailyRoutine();
    }
}