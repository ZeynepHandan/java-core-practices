public class IntegerSet {

    public static void main(String[] args) {
        IntegerSet a = new IntegerSet();
        IntegerSet b = new IntegerSet();
        a.addNumber(45);
        b.addNumber(65);
        System.out.println("Birleşim:" + union(a, b));
        System.out.println("Kesişim:" + intersection(a, b));
        System.out.println("İki küme aynı mı?:" + isEqualTo(a, b));
    }

    boolean[] array = new boolean[101];// indeks 0 dan başladığı için 101
                                       // javada içini özellikle boş doldurmasak
                                       // bile kendi bütün değerleri false olarak başlatıyor

    public void addNumber(int i) {
        if (i >= 0 && i <= 100) {
            array[i] = true;
        }
    }

    public void removeNumber(int i) {
        if (i >= 0 && i <= 100) {// burda java soyutlama mantığı için
                                 // çıkarma fonksiyonu önemli,bir işe yaramıyomuş
                                 // gibi görünse de aslında add ve remove birbirlerini
                                 // tamamlıyor
            array[i] = false;
        }
    }

    public boolean contains(int i) {
        if (i >= 0 && i <= 100 && array[i]) {
            return true;
        }
        return false;
    }

    public static IntegerSet union(IntegerSet A, IntegerSet B) {
        IntegerSet result = new IntegerSet();// boş bir sonuç nesnesi oluşturuyoruz
        for (int i = 0; i < 101; i++) {
            if (A.contains(i) || B.contains(i)) {// normalde statik bir metod
                                                 // statik olmayan bir metoda erişemez
                                                 // ama nesneyle erişebilir.nesne burda A ve B
                result.addNumber(i);
            }
        }
        return result;
    }

    public static IntegerSet intersection(IntegerSet A, IntegerSet B) {
        IntegerSet result = new IntegerSet();
        for (int i = 0; i < 101; i++) {
            if (A.contains(i) && B.contains(i)) {
                result.addNumber(i);
            }
        }
        return result;
    }

    public static boolean isEqualTo(IntegerSet A, IntegerSet B) {
        for (int i = 0; i < 101; i++) {
            if (A.contains(i) != B.contains(i)) {
                return false;
            }
        }
        return true;
    }

    // Override(çünkü Javanın object sınıfında zaten toString metodu var ama biz
    // yeni bir toString yazınca program bizim yazdığımız toString i kullanıyor)
    public String toString() {
        String myString = "";
        for (int i = 0; i < 101; i++) {
            if (this.contains(i)) {
                myString = myString + i + ",";
            }
        }
        myString = "{" + myString + "}";
        return myString;
    }
}
