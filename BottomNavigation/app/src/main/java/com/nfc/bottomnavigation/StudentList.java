package com.nfc.bottomnavigation;

import android.content.Intent;
import android.os.Bundle;
import android.widget.SearchView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.nfc.bottomnavigation.Adapter.StudentAdapter;
import com.nfc.bottomnavigation.Interface.StudentInterface;
import com.nfc.bottomnavigation.Model.Student;

import java.util.ArrayList;
import java.util.List;

public class StudentList extends AppCompatActivity  implements StudentInterface {



    RecyclerView recyclerView;
    StudentAdapter studentAdapter,studentAdapter2;

    List<Student> MyStudentList;

    SearchView searchView;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_student_list);


        searchView  = findViewById(R.id.searchView);

        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextChange(String newText) {

                FilterdList(newText);
                return false;
            }

            @Override
            public boolean onQueryTextSubmit(String query) {

                FilterdList(query);
                return false;
            }
        });


        recyclerView = findViewById(R.id.MyRecyclerView);

        recyclerView.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.VERTICAL,false));

//        recyclerView.setLayoutManager(new GridLayoutManager(this,2,GridLayoutManager.HORIZONTAL,false));
        recyclerView.setHasFixedSize(true);


        MyStudentList = new ArrayList<Student>();

        MyStudentList.add(new Student("Mr Abass","986868",R.drawable.star));
        MyStudentList.add(new Student("Mr Max","986868",R.drawable.star));
        MyStudentList.add(new Student("Mr John","986868",R.drawable.star));
        MyStudentList.add(new Student("Mr Joe","986868",R.drawable.star));
        MyStudentList.add(new Student("Mr Mac","986868",R.drawable.star));


        studentAdapter = new StudentAdapter(StudentList.this,MyStudentList,this);

        recyclerView.setAdapter(studentAdapter);
        studentAdapter.notifyDataSetChanged();

    }

    private void FilterdList(String text) {

        List<Student> filterList = new ArrayList<>();

        for (Student student: MyStudentList){
            if (student.getName().toLowerCase().contains(text.toLowerCase())){

                filterList.add(student);
            }

        }

        if (filterList.isEmpty()){

            Toast.makeText(this, "No Record Found", Toast.LENGTH_SHORT).show();
        }else{

            studentAdapter2 = new StudentAdapter(StudentList.this,filterList,this);

            recyclerView.setAdapter(studentAdapter2);
            studentAdapter2.notifyDataSetChanged();


        }


    }


    @Override
    public void OnItemClick(Student student) {

        Intent intent = new Intent(this, StudentDetailPage.class);
        String[]  information = {student.getName(),student.getStudent_id(),String.valueOf(student.getProfile())};
        intent.putExtra("student",information);
        startActivity(intent);
        Toast.makeText(this, student.getStudent_id(), Toast.LENGTH_SHORT).show();

    }
}