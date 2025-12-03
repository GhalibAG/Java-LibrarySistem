package com.perpus.main;

import com.perpus.dao.BookDAO;
import com.perpus.model.Book;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== SISTEM MANAJEMEN PERPUSTAKAAN (Minggu 2) ===");
        
        BookDAO dao = new BookDAO();

        // 1. Tes Insert Data
        System.out.println("\n[Menambah Data Buku...]");
        Book buku1 = new Book("Java untuk Pemula", "Riza aqilah ", "Fakhir Assoffi ");
        Book buku2 = new Book("Belajar OOP", "Siti Aminah", "Elex Media");
        Book buku3 = new Book("Belajar Cara kaya di growtopia", "Seth hommel", "Ubisoft");
        
        dao.addBook(buku1);
        dao.addBook(buku2);
        dao.addBook(buku3);
        
        System.out.println("\n[Buku berhasil di tambahkan !]");
        // 2. Tes Read Data (Tampil di Console)
        System.out.println("\n[Daftar Buku di Database]");
        List<Book> listBuku = dao.getAllBooks();
        for (Book b : listBuku) {
            b.printInfo();
        }
    }
}