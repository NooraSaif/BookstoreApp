package com.example.bookstoreapp;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class BooksHelper extends RecyclerView.Adapter<BooksHelper.MyViewHolder>
{
    Context context;
    ArrayList<Books> list;

    public BooksHelper(Context context, ArrayList<Books> list) {
        this.context = context;
        this.list = list;
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(context).inflate(R.layout.activity_books_row, parent, false);
        return new MyViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {
        Books s = list.get(position);

        holder.bookTitle.setText(s.getBookTitle());
        holder.author.setText("Author: " + s.getAuthor());
        holder.isbn.setText("ISBN: " + s.getIsbn());
        holder.description.setText("Description: " + s.getIsbn());

        holder.itemView.setOnClickListener(v -> {
            Intent i = new Intent(context, updateBooksActivity.class);
            i.putExtra("id", s.getId());
            i.putExtra("BookTitle", s.getBookTitle());
            i.putExtra("Author", s.getAuthor());
            i.putExtra("ISBN", s.getIsbn());
            i.putExtra("Description", s.getDescription());
            context.startActivity(i);
        });
    }

    @Override
    public int getItemCount() { return list.size(); }

    public static class MyViewHolder extends RecyclerView.ViewHolder {
        TextView bookTitle, author, isbn, description;

        public MyViewHolder(@NonNull View itemView) {
            super(itemView);

            bookTitle = itemView.findViewById(R.id.txtBook);
            author = itemView.findViewById(R.id.txtAuthor);
            isbn = itemView.findViewById(R.id.txtISBN);
            description = itemView.findViewById(R.id.txtDes);
        }
    }

}
