package warungkopimalam;

import java.util.List;

class MenuNode {
    String nama;
    int harga;
    MenuNode next;

    MenuNode(String nama, int harga) {
        this.nama = nama;
        this.harga = harga;
    }
}

class MenuSingleList {
    MenuNode head;

    void tambah(String nama, int harga) {
        MenuNode baru = new MenuNode(nama, harga);
        if (head == null) head = baru;
        else {
            MenuNode t = head;
            while (t.next != null) t = t.next;
            t.next = baru;
        }
    }

    String tampilkan() {
        StringBuilder sb = new StringBuilder();
        MenuNode t = head;
        int no = 1;
        while (t != null) {
            sb.append(no++).append(". ").append(t.nama).append(" - Rp ").append(t.harga).append("\n");
            t = t.next;
        }
        return sb.toString();
    }
}

class UlasanNode {
    String teks;
    UlasanNode prev, next;

    UlasanNode(String teks) { this.teks = teks; }
}

class UlasanDoubleList {
    UlasanNode head, tail, cursor;

    void tambah(String teks) {
        UlasanNode baru = new UlasanNode(teks);
        if (head == null) head = tail = cursor = baru;
        else {
            tail.next = baru;
            baru.prev = tail;
            tail = cursor = baru;
        }
    }

    void prev() { if (cursor != null && cursor.prev != null) cursor = cursor.prev; }
    void next() { if (cursor != null && cursor.next != null) cursor = cursor.next; }
    String baca() { return cursor != null ? cursor.teks : "Belum ada ulasan."; }
}

class MemberHashTable {
    private final String[] kode = new String[7];
    private final String[] nama = new String[7];
    private final int[] bonus = new int[7];

    private int hash(String k) {
        int sum = 0;
        for (char c : k.toUpperCase().toCharArray()) sum += c;
        return sum % 7;
    }

    void daftar(String k, String n, int tip) {
        int i = hash(k);
        while (kode[i] != null) i = (i + 1) % 7;
        kode[i] = k.toUpperCase();
        nama[i] = n;
        bonus[i] = tip;
    }

    String cek(String k) {
        int i = hash(k);
        for (int c = 0; c < 7; c++) {
            if (kode[i] != null && kode[i].equalsIgnoreCase(k)) {
                return "Member Valid: " + nama[i] + " (Bonus +" + bonus[i] + " Poin)";
            }
            i = (i + 1) % 7;
        }
        return null;
    }
}

class BahanKopi {
    String nama;
    int ml, stok;

    BahanKopi(String nama, int ml, int stok) {
        this.nama = nama;
        this.ml = ml;
        this.stok = stok;
    }
}

public class KopiData {
    public static void sortBahan(BahanKopi[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = 0; j < arr.length - i - 1; j++) {
                if (arr[j].ml > arr[j + 1].ml) {
                    BahanKopi tmp = arr[j]; arr[j] = arr[j + 1]; arr[j + 1] = tmp;
                }
            }
        }
    }

    public static void sortSkorDesc(List<Integer> skorList) {
        for (int i = 0; i < skorList.size() - 1; i++) {
            int maxIdx = i;
            for (int j = i + 1; j < skorList.size(); j++) {
                if (skorList.get(j) > skorList.get(maxIdx)) maxIdx = j;
            }
            int tmp = skorList.get(i);
            skorList.set(i, skorList.get(maxIdx));
            skorList.set(maxIdx, tmp);
        }
    }

    public static BahanKopi linearSearch(BahanKopi[] arr, String nama) {
        for (BahanKopi b : arr) if (b.nama.equalsIgnoreCase(nama.trim())) return b;
        return null;
    }

    public static BahanKopi binarySearch(BahanKopi[] arr, int ml) {
        int low = 0, high = arr.length - 1;
        while (low <= high) {
            int mid = (low + high) / 2;
            if (arr[mid].ml == ml) return arr[mid];
            if (arr[mid].ml < ml) low = mid + 1;
            else high = mid - 1;
        }
        return null;
    }
}