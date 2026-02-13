package service;

import model.Transaksi;
import java.util.ArrayList;
import java.io.*;
import java.lang.reflect.Type;

public class TransaksiService {

    private ArrayList<Transaksi> daftar = new ArrayList<>();

    public void tambah(Transaksi t) {
        daftar.add(t);
    }

    public void update(int index, Transaksi t) {
        daftar.set(index, t);
    }

    public void hapus(int index) {
        daftar.remove(index);
    }

    public ArrayList<Transaksi> getAll() {
        return daftar;
    }

    public void exportJSON(String path) throws IOException {
        Gson gson = new Gson();
        FileWriter writer = new FileWriter(path);
        gson.toJson(daftar, writer);
        writer.close();
    }

    public void importJSON(String path) throws IOException {
        Gson gson = new Gson();
        FileReader reader = new FileReader(path);
        Type type = new TypeToken<ArrayList<Transaksi>>(){}.getType();
        daftar = gson.fromJson(reader, type);
        reader.close();
    }
}
