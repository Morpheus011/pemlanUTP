package UTS;

import java.util.*;

abstract class Member {
    protected String id;
    protected String nama;
    protected int saldo;

    public Member(String id, String nama) {
        this.id = id;
        this.nama = nama;
        this.saldo = 0;
    }

    public void topUp(int jumlah) {
        this.saldo += jumlah;
    }

    public int getSaldo() {
        return saldo;
    }

    public String getInfo() {
        String tipe = (this instanceof VIP) ? "VIP" : "Reguler";
        return id + " | " + nama + " | " + tipe + " | saldo: " + saldo;
    }

    public int buy(String layanan, int sesi) {
        int harga;
        if (layanan.equals("cardio"))
            harga = 20000;
        else if (layanan.equals("yoga"))
            harga = 25000;
        else if (layanan.equals("personal_training"))
            harga = 40000;
        else
            return -1;

        int hargaDasar = harga * sesi;
        int total = hitungPembayaran(hargaDasar, sesi);
        return total;
    }

    public abstract int hitungPembayaran(int hargaDasar, int sesi);
}

class Reguler extends Member {
    public Reguler(String id, String nama) {
        super(id, nama);
    }

    @Override
    public int hitungPembayaran(int hargaDasar, int sesi) {
        int subtotal = hargaDasar;
        if (sesi > 5) {
            subtotal -= (int) (hargaDasar * 0.10);
        }
        int pajak = (int) (subtotal * 0.05);
        int total = subtotal + pajak;
        return Math.max(total, 0);
    }
}

class VIP extends Member {
    public VIP(String id, String nama) {
        super(id, nama);
    }

    @Override
    public int hitungPembayaran(int hargaDasar, int sesi) {
        int subtotal = hargaDasar;
        if (sesi > 5) {
            subtotal -= (int) (hargaDasar * 0.10);
        }
        subtotal -= (int) (hargaDasar * 0.15);
        int pajak = (int) (subtotal * 0.05);
        int total = subtotal + pajak;
        return Math.max(total, 0);
    }
}

class GymSystem {
    private List<Member> members = new ArrayList<>();

    public void addMember(String tipe, String id, String nama) {
        if (findMember(id) != null) {
            System.out.println("Member sudah terdaftar");
            return;
        }
        if (tipe.equalsIgnoreCase("REGULER")) {
            members.add(new Reguler(id, nama));
            System.out.println("Reguler " + id + " berhasil ditambahkan");
        } else if (tipe.equalsIgnoreCase("VIP")) {
            members.add(new VIP(id, nama));
            System.out.println("VIP " + id + " berhasil ditambahkan");
        }
    }

    public void topUp(String id, int jumlah) {
        Member m = findMember(id);
        if (m == null) {
            System.out.println("Member tidak ditemukan");
            return;
        }
        m.topUp(jumlah);
        System.out.println("Saldo " + id + ": " + m.getSaldo());
    }

    public void buy(String id, String layanan, int sesi) {

        Member m = findMember(id);
        if (m == null) {
            System.out.println("Member tidak ditemukan");
            return;
        }

        if (!layanan.equals("cardio") && !layanan.equals("yoga") && !layanan.equals("personal_training")) {
            System.out.println("Layanan tidak valid");
            return;
        }

        int total = m.buy(layanan, sesi);

        if (m.getSaldo() < total) {
            System.out.println("Saldo " + id + " tidak cukup");
            return;
        }
        m.saldo -= total;
        System.out.println("Total bayar " + id + ": " + total);
        System.out.println("Saldo " + id + ": " + m.getSaldo());
    }

    public void check(String id) {
        Member m = findMember(id);
        if (m == null) {
            System.out.println("Member tidak ditemukan");
            return;
        }
        System.out.println(m.getInfo());
    }

    public int count() {
        return members.size();
    }

    public Member findMember(String id) {
        for (Member m : members) {
            if (m.id.equals(id))
                return m;
        }
        return null;
    }
}

// mainnn
public class Member_GYM {
    public static void main(String[] args) {
        Scanner lol = new Scanner(System.in);
        GymSystem gym = new GymSystem();

        int n = Integer.parseInt(lol.nextLine().trim());
        for (int i = 0; i < n; i++) {
            String line = lol.nextLine().trim();
            String[] parts = line.split(" ");
            String cmd = parts[0];

            if (cmd.equals("ADD")) {
                gym.addMember(parts[1], parts[2], parts[3]);
            } else if (cmd.equals("TOPUP")) {
                gym.topUp(parts[1], Integer.parseInt(parts[2]));
            } else if (cmd.equals("BUY")) {
                gym.buy(parts[1], parts[2], Integer.parseInt(parts[3]));
            } else if (cmd.equals("CHECK")) {
                gym.check(parts[1]);
            } else if (cmd.equals("COUNT")) {
                System.out.println("Total member: " + gym.count());
            }
        }
        lol.close();
    }
}