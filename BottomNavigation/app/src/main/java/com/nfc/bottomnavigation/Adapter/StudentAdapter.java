package com.nfc.bottomnavigation.Adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.nfc.bottomnavigation.Interface.StudentInterface;
import com.nfc.bottomnavigation.Model.Student;
import com.nfc.bottomnavigation.R;

import java.util.List;

public class StudentAdapter  extends RecyclerView.Adapter<StudentAdapter.MyViewHolder>{


    List<Student> list;
    Context context;

    StudentInterface studentInterface;


    public StudentAdapter(Context context, List<Student> list, StudentInterface studentInterface) {
        this.context = context;
        this.list = list;
        this.studentInterface = studentInterface;
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

//        View view = LayoutInflater.from(context).inflate(R.layout.custom_student_card_layout,parent,false);
      return new MyViewHolder(LayoutInflater.from(context).inflate(R.layout.custom_student_card_layout,parent,false));
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {

        Student item = list.get(position);

        holder.imageView.setImageResource(item.getProfile());
        holder.student_name.setText(item.getName());
        holder.student_index.setText(item.getStudent_id());
        holder.imageView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

               studentInterface.OnItemClick(item);
            }
        });


    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public  static  class MyViewHolder extends  RecyclerView.ViewHolder{
     ImageView imageView;
     TextView student_name,student_index;

        public MyViewHolder(@NonNull View itemView) {
            super(itemView);

            imageView = itemView.findViewById(R.id.profile);
            student_name = itemView.findViewById(R.id.student_name);
            student_index = itemView.findViewById(R.id.student_index);
        }
    }



}
