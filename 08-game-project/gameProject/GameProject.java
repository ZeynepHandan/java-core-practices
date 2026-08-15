package gameProject;

import java.util.Scanner;

// Adım 1: Herhangi bir sınıf hiyerarşisi (extends) olmadan sadece Interface kullanımı
interface Game {
    String whoAmI();

    boolean isGorunmez();

    void setGorunmez(boolean gorunmez);
}

class Cup implements Game {
    private boolean gorunmez = true;

    public boolean isGorunmez() {
        return gorunmez;
    }

    public void setGorunmez(boolean gorunmez) {
        this.gorunmez = gorunmez;
    }

    public String whoAmI() {
        return gorunmez ? "X" : "C";
    }
}

class Ball implements Game {
    private boolean gorunmez = true;

    public boolean isGorunmez() {
        return gorunmez;
    }

    public void setGorunmez(boolean gorunmez) {
        this.gorunmez = gorunmez;
    }

    public String whoAmI() {
        return gorunmez ? "X" : "B";
    }
}

class Hat implements Game {
    private boolean gorunmez = true;

    public boolean isGorunmez() {
        return gorunmez;
    }

    public void setGorunmez(boolean gorunmez) {
        this.gorunmez = gorunmez;
    }

    public String whoAmI() {
        return gorunmez ? "X" : "H";
    }
}

class Pen implements Game {
    private boolean gorunmez = true;

    public boolean isGorunmez() {
        return gorunmez;
    }

    public void setGorunmez(boolean gorunmez) {
        this.gorunmez = gorunmez;
    }

    public String whoAmI() {
        return gorunmez ? "X" : "P";
    }
}

class U implements Game {
    private boolean gorunmez = true;

    public boolean isGorunmez() {
        return gorunmez;
    }

    public void setGorunmez(boolean gorunmez) {
        this.gorunmez = gorunmez;
    }

    public String whoAmI() {
        return gorunmez ? "X" : "U";
    }
}

public class GameProject {

    public static void main(String[] args) {
        // Adım 2: Sıralamayı belirleyen String dizisi
        String dizilim = "CPCHPBUBH";
        Game[][] grid = new Game[3][3];

        // Adım 3: Nesneleri gride yerleştiren fonksiyonun çağrılması
        gridYerlestir(grid, dizilim);

        // Adım 5 & 6: Oyunun başlatılması
        playGame(grid, dizilim);
    }

    // Adım 3: Verilen String dizilimine göre ilgili nesneleri oluşturup gride
    // atayan fonksiyon
    public static void gridYerlestir(Game[][] grid, String dizilim) {
        int charIndex = 0;
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                char ch = dizilim.charAt(charIndex++);
                switch (ch) {
                    case 'C':
                        grid[row][col] = new Cup();
                        break;
                    case 'B':
                        grid[row][col] = new Ball();
                        break;
                    case 'H':
                        grid[row][col] = new Hat();
                        break;
                    case 'P':
                        grid[row][col] = new Pen();
                        break;
                    case 'U':
                        grid[row][col] = new U();
                        break;
                }
            }
        }
    }

    // Adım 4: Gridi ekrana yazdıran fonksiyon
    public static void gridYazdir(Game[][] grid) {
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                System.out.print(grid[row][col].whoAmI() + " ");
            }
            System.out.println();
        }
    }

    // Adım 5 ve 6: Kullanıcı etkileşimi ve tahmin kontrolü
    public static void playGame(Game[][] grid, String gercekDizilim) {
        Scanner scanner = new Scanner(System.in);

        // Başlangıçta tüm hücreler kapalı (X) olarak basılır
        System.out.println("--- BASLANGIC TAHTASI ---");
        gridYazdir(grid);

        // Adım 5: Kullanıcıya 9 defa açılacak konumu sorma döngüsü
        for (int step = 1; step <= 9; step++) {
            System.out.println("\nPlease enter row-col location to show (Ornek: 0 0): ");
            int row = scanner.nextInt();
            int col = scanner.nextInt();

            // İlgili kutuyu aç
            grid[row][col].setGorunmez(false);
            gridYazdir(grid);
        }

        // 9 kutu da açıldıktan sonra tekrar örtme isteği
        System.out.print("\nGridleri tekrar kapatmak ister misiniz? (evet/hayir): ");
        String cevap = scanner.next();

        if (cevap.equalsIgnoreCase("evet")) {
            for (int r = 0; r < 3; r++) {
                for (int c = 0; c < 3; c++) {
                    grid[r][c].setGorunmez(true);
                }
            }
            gridYazdir(grid);
        }

        // Adım 6: Tahmin alma ve doğruluk kontrolü (En az 4 doğru şartı)
        System.out.print("\nHatirladiginiz 9 harfli diziyi girin: ");
        String tahmin = scanner.next();

        int dogruSayisi = 0;
        for (int i = 0; i < gercekDizilim.length() && i < tahmin.length(); i++) {
            if (gercekDizilim.charAt(i) == tahmin.charAt(i)) {
                dogruSayisi++;
            }
        }

        System.out.println("Dogru Tahmin Sayisi: " + dogruSayisi);
        if (dogruSayisi >= 4) {
            System.out.println("Tebrikler, Kazandiniz!");
        } else {
            System.out.println("Maalesef, Kaybettiniz.");
        }

        scanner.close();
    }
}