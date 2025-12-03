package com.perpus.dao;

import com.perpus.model.Book;
import com.perpus.util.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BookDAO {

    // 1. CREATE (Insert Data)
    public void addBook(Book book) {
        String sql = "INSERT INTO books (title, author, publisher_name) VALUES (?, ?, ?)";
        
        // Try-with-resources (otomatis menutup koneksi)
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, book.getTitle());
            stmt.setString(2, book.getAuthor());
            stmt.setString(3, book.getPublisherName());
            
            stmt.executeUpdate();
            System.out.println("Buku berhasil ditambahkan!");
            
        } catch (SQLException e) {
            System.out.println("Error Insert: " + e.getMessage());
        }
    }

    // 2. READ (Ambil Semua Data)
    public List<Book> getAllBooks() {
        List<Book> bookList = new ArrayList<>();
        String sql = "SELECT * FROM books";
        
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Book book = new Book();
                book.setId(rs.getInt("id"));
                book.setTitle(rs.getString("title"));
                book.setAuthor(rs.getString("author"));
                book.setPublisherName(rs.getString("publisher_name"));
                
                bookList.add(book);
            }
        } catch (SQLException e) {
            System.out.println("Error Read: " + e.getMessage());
        }
        return bookList;
    }
    
    // UPDATE dan DELETE bisa kamu tambahkan nanti dengan pola yang sama
}