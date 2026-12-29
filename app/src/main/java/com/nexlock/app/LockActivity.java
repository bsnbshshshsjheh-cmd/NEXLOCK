package com.nexlock.app;

import android.app.*;
import android.os.*;
import android.content.*;
import android.view.*;
import android.widget.*;
import android.graphics.Color;
import android.graphics.Typeface;

public class LockActivity extends Activity {
    EditText entry;
    String target;
    public void onCreate(Bundle b){super.onCreate(b); target=getIntent().getStringExtra("locked_package"); getWindow().setStatusBarColor(Color.rgb(5,9,20)); getWindow().setNavigationBarColor(Color.rgb(5,9,20));
        LinearLayout box=new LinearLayout(this); box.setOrientation(1); box.setGravity(Gravity.CENTER); box.setPadding(30,30,30,30); box.setBackgroundColor(Color.rgb(5,9,20));
        TextView title=new TextView(this); title.setText("NEXLOCK"); title.setTextColor(Color.rgb(0,210,255)); title.setTextSize(30); title.setTypeface(null,Typeface.BOLD); title.setGravity(Gravity.CENTER); box.addView(title);
        TextView msg=new TextView(this); msg.setText("Aplikasi ini terkunci"); msg.setTextColor(Color.WHITE); msg.setTextSize(19); msg.setGravity(Gravity.CENTER); msg.setPadding(0,20,0,18); box.addView(msg);
        entry=new EditText(this); entry.setHint("Masukkan PIN"); entry.setInputType(129); entry.setTextColor(Color.WHITE); entry.setHintTextColor(Color.GRAY); entry.setGravity(Gravity.CENTER); box.addView(entry);
        Button unlock=new Button(this); unlock.setText("BUKA KUNCI"); unlock.setOnClickListener(v->{String saved=getSharedPreferences("nex",0).getString("pin",""); if(saved.length()>0 && saved.equals(entry.getText().toString())) finish(); else Toast.makeText(this,"PIN salah",Toast.LENGTH_SHORT).show();}); box.addView(unlock);
        setContentView(box);
    }
    @Override public void onBackPressed() { /* keep lock screen visible */ }
}
