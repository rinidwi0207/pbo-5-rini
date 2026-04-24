public class Handphone {
    String jenis_hp;
    int tahun_pembuatan;

    // Setter
    public void setDataHP(String jenis_hp, int tahun_pembuatan) {
        this.jenis_hp = jenis_hp;
        this.tahun_pembuatan = tahun_pembuatan;
    }

    // Getter jenis HP
    public String getJenisHP() {
        return jenis_hp;
    }

    // Getter tahun pembuatan
    public int getTahunPembuatan() {
        return tahun_pembuatan;
    }

    public static void main(String[] args) {
        Handphone hp = new Handphone();

        hp.setDataHP("Android", 2023);

        System.out.println(hp.getJenisHP());
        System.out.println(hp.getTahunPembuatan());
    }
}