package com.example.myapplication;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.HashMap;

public class MainActivity extends AppCompatActivity {

    ListView listView;


    ArrayList< HashMap<String ,String> > arrayList = new ArrayList();

    Myadapter myadapter;

    HashMap<String ,String> hashMap;





    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });


        listView = findViewById(R.id.list);

       hashMap = new HashMap<>();
       hashMap.put("name","Bishal");
       arrayList.add(hashMap);



        myadapter = new Myadapter(this);
        listView.setAdapter(myadapter);



    }

    public class Myadapter extends BaseAdapter{
        public Context context;

        public Myadapter(Context context){
            this.context = context;
        }

        @Override
        public int getCount() {
            return arrayList.size();
        }

        @Override
        public Object getItem(int i) {
            return arrayList.get(i);
        }

        @Override
        public long getItemId(int i) {
            return 1;
        }

        @Override
        public View getView(int i, View view, ViewGroup viewGroup) {

            if (view==null){
               view = getLayoutInflater().from(context).inflate(R.layout.set_adapter,viewGroup,false);
            }



            HashMap<String,String> hashMap = arrayList.get(i);
            String myName = hashMap.get("name");


            TextView name = view.findViewById(R.id.name);
            name.setText(myName);




            return view;
        }
    }

}