class Animal {
    public void makeSound() {
        System.out.println("Động vật đang phát ra âm thanh...");
    }
}

class Dog extends Animal {
    @Override
    public void makeSound() {
        System.out.println("Chó sủa: Gâu gâu!");
    }

    public void fetch() {
        System.out.println("Chó đang chạy đi nhặt bóng mang về!");
    }
}

public class Main {
    public static void main(String[] args) {
        Animal animal = new Dog();

        System.out.println("--- GỌI PHƯƠNG THỨC CHUNG ---");
        animal.makeSound();

        System.out.println("\n--- KIỂM TRA VÀ ÉP KIỂU (DOWNCASTING) ---");
        if (animal instanceof Dog) {
            Dog myDog = (Dog) animal;
            myDog.fetch();
        } else {
            System.out.println("Đối tượng này không phải là Dog, không thể ép kiểu!");
        }
    }
}