 import java.util.Stack;
import java.util.Scanner;

    public class BrowserHistory {

        static Stack<String> history = new Stack<>();


        public static void view() {
            if (history.isEmpty()) {
                System.out.println(" history kosong wak ");
            } else {
                System.out.println("History Browser (terbaru ke terlama):");
                for (int i = history.size() - 1; i >= 0; i--) {
                    System.out.println("- " + history.get(i));
                }
            }
        }

    
        public static void browse(String website) {
            history.push(website);
            System.out.println("Membuka website: " + website);
        }

   
        public static void back() {
            if (history.isEmpty()) {
                System.out.println(" history kosong untuk kembali.");
            } else {
                String last = history.pop();
                System.out.println("Kembali dari: " + last);

                if (!history.isEmpty()) {
                    System.out.println("Sekarang di: " + history.peek());
                } else {
                    System.out.println("Tidak ada website yang dibuka.");
                }
            }
        }

        public static void main(String[] args) {
            Scanner input = new Scanner(System.in);
            int pilihan;

            do {
                System.out.println("\n=== Browser History ===");
                System.out.println("1. Browse Website");
                System.out.println("2. Back");
                System.out.println("3. View History");
                System.out.println("0. Exit");
                System.out.print("Pilih: ");
                pilihan = input.nextInt();
                input.nextLine(); 

                switch (pilihan) {
                    case 1:
                        System.out.print("Masukkan nama website: ");
                        String web = input.nextLine();
                        browse(web);
                        break;
                    case 2:
                        back();
                        break;
                    case 3:
                        view();
                        break;
                    case 0:
                        System.out.println("Program selesai.");
                        break;
                    default:
                        System.out.println("Pilihan tidak valid.");
                }
            } while (pilihan != 0);

            input.close();
        }
    }


