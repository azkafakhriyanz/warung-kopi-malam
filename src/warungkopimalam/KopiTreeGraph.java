package warungkopimalam;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

class ResepNode {
    int kafein;
    String nama, bahan;
    ResepNode left, right;

    ResepNode(int kafein, String nama, String bahan) {
        this.kafein = kafein;
        this.nama = nama;
        this.bahan = bahan;
    }
}

class ResepBST {
    ResepNode root;

    void tambah(int kafein, String nama, String bahan) {
        root = insertRec(root, kafein, nama, bahan);
    }

    private ResepNode insertRec(ResepNode n, int k, String nama, String bahan) {
        if (n == null) return new ResepNode(k, nama, bahan);
        if (k < n.kafein) n.left = insertRec(n.left, k, nama, bahan);
        else if (k > n.kafein) n.right = insertRec(n.right, k, nama, bahan);
        return n;
    }

    String getInOrder() {
        return inOrderRec(root);
    }

    private String inOrderRec(ResepNode n) {
        if (n == null) return "";
        return inOrderRec(n.left)
             + "- [Kafein " + n.kafein + "%] " + n.nama + " (" + n.bahan + ")\n"
             + inOrderRec(n.right);
    }

    int hitungResepPostOrder(ResepNode n) {
        if (n == null) return 0;
        return hitungResepPostOrder(n.left) + hitungResepPostOrder(n.right) + 1;
    }
}

class LokasiAntar {
    String nama;
    int biaya;

    LokasiAntar(String nama, int biaya) {
        this.nama = nama;
        this.biaya = biaya;
    }
}

class JalurKurir {
    LokasiAntar asal, tujuan;
    int jarakKm;

    JalurKurir(LokasiAntar asal, LokasiAntar tujuan, int jarakKm) {
        this.asal = asal;
        this.tujuan = tujuan;
        this.jarakKm = jarakKm;
    }
}

public class KopiTreeGraph {
    List<LokasiAntar> titik = new ArrayList<>();
    List<JalurKurir> jalur = new ArrayList<>();

    void tambahLokasi(LokasiAntar l) { titik.add(l); }

    void tambahJalur(LokasiAntar a, LokasiAntar b, int km) {
        jalur.add(new JalurKurir(a, b, km));
        jalur.add(new JalurKurir(b, a, km));
    }

    List<JalurKurir> getJalurDari(LokasiAntar l) {
        List<JalurKurir> hasil = new ArrayList<>();
        for (JalurKurir j : jalur) if (j.asal == l) hasil.add(j);
        return hasil;
    }

    String scanWilayahDFS(LokasiAntar curr, Set<String> visited, int level) {
        visited.add(curr.nama);
        String spasi = "   ".repeat(level);
        String out = spasi + "- " + curr.nama + " (Biaya -" + curr.biaya + " Poin)\n";
        for (JalurKurir j : getJalurDari(curr)) {
            if (!visited.contains(j.tujuan.nama)) {
                out += scanWilayahDFS(j.tujuan, visited, level + 1);
            }
        }
        return out;
    }
}