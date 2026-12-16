package com.lev2.repo.implementations;

import com.lev2.common.exception.InvalidOperationException;
import com.lev2.common.exception.NotFoundException;
import com.lev2.repo.base.JPQLRepoImpl;
import com.lev2.repo.repositories.BookRepo;
import com.lev2.entity.Book;
import com.lev2.entity.dto.BookDto;
import jakarta.persistence.EntityManager;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

@Repository
public class BookRepoImpl extends JPQLRepoImpl<Integer, Book, BookDto> implements BookRepo {
    private final DataSource dataSource;
    public BookRepoImpl(EntityManager entityManager, DataSource dataSource) {
        super(entityManager, Book.class);
        this.dataSource = dataSource;
    }


    @Override
    public BookDto insert(BookDto book) throws InvalidOperationException {
        var query = """
                    INSERT INTO books
                    (title, author, price)
                    VALUES(?, ?,?);
                """;
        try(Connection con = dataSource.getConnection(); PreparedStatement ps = con.prepareStatement(query, PreparedStatement.RETURN_GENERATED_KEYS);
        ){

            ps.setString(1 , book.getTitle());
            ps.setString(2 , book.getAuthor());
            ps.setDouble(3 , book.getPrice());

            int rowAffected = ps.executeUpdate();
            if(rowAffected > 0)
            {
                try(ResultSet keys = ps.getGeneratedKeys()){
                    if(keys.next()){
                        book.setId(keys.getInt(1));
                        return book;
                    }
                }
            }
            throw new InvalidOperationException("Failed to retrieve generated book ID");
        }catch (SQLException ex){
            throw new RuntimeException("There is sql exception  : " + ex.getMessage());
        }
    }
    @Override
    public void update(BookDto book) throws NotFoundException {
        var sql ="""
                UPDATE books
                SET title=?, author=?, price=?
                WHERE id=?;
                """;
        try(Connection con = dataSource.getConnection(); PreparedStatement ps = con.prepareStatement(sql)){

            ps.setString(1 , book.getTitle());
            ps.setString(2 , book.getAuthor());
            ps.setDouble(3 , book.getPrice());
            ps.setInt(4 , book.getId());

            int rowAffected = ps.executeUpdate();
            if(rowAffected <= 0)
            {
                throw new InvalidOperationException("Failed to update the book");
            }
        }catch (SQLException ex){
            throw new RuntimeException("There is sql exception  : " + ex.getMessage());
        }
    }


    @Override
    protected BookDto mapEntityToDto(Book item) {
        return new BookDto(item.getId() , item.getTitle() , item.getAuthor() , item.getPrice());
    }

    @Override
    protected Book mapDtoToEntity(BookDto item) {
        return new Book(item.getId(), item.getTitle() , item.getAuthor() , item.getPrice());
    }
}
