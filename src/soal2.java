
public class soal2 {
    public static void main(String[] args) {

        String[] mobil = {"Tesla", "Suzuki", "Civic", "Mazda", "BMW"};

        int index = -1;
        for (int i = 0; i < mobil.length; i++) {
            if (mobil[i].equals("Suzuki")) {
                index = i;
                break;
            }
        }

        if (index != -1) {
            mobil[index] = "Toyota";   
            System.out.println("Nilai 'Suzuki' ditemukan pada indeks: " + index);
            System.out.println("Nilai baru pada indeks tersebut: " + mobil[index]);
        }

        System.out.print("\nIsi array mobil = ");
        for (int i = 0; i < mobil.length; i++) {
            System.out.print(mobil[i] + " ");
        }
    }

}
