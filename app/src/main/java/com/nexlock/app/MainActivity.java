package com.nexlock.app;

import android.app.*;
import android.os.*;
import android.content.*;
import android.provider.Settings;
import android.view.*;
import android.widget.*;
import android.graphics.Color;
import android.graphics.Typeface;
import java.util.*;

public class MainActivity extends Activity {
    LinearLayout root, list;
    EditText pin;
    String[] names = {"WhatsApp","Instagram","TikTok","Galeri","Pesan","Pengaturan"};
    String[] pkgs = {"com.whatsapp","com.instagram.android","com.zhiliaoapp.musically","com.google.android.apps.photos","com.google.android.apps.messaging","com.android.settings"};
    int cyan=Color.rgb(0,210,255);
    public void onCreate(Bundle b){ super.onCreate(b); build(); }
    TextView text(String s,int size,int color){ TextView t=new TextView(this); t.setText(s); t.setTextSize(size); t.setTextColor(color); return t; }
    void build(){
        root=new LinearLayout(this); root.setOrientation(1); root.setPadding(24,28,24,24); root.setBackgroundColor(Color.rgb(5,9,20));
        TextView logo=text("NEXLOCK",30,cyan); logo.setTypeface(null,Typeface.BOLD); root.addView(logo);
        TextView sub=text("YOUR APPS. YOUR PRIVACY.",11,Color.LTGRAY); root.addView(sub);
        TextView heading=text("Buat PIN keamanan",19,Color.WHITE); heading.setPadding(0,28,0,8); root.addView(heading);
        pin=new EditText(this); pin.setSingleLine(); pin.setInputType(129); pin.setHint("PIN baru (4–6 digit)"); pin.setTextColor(Color.WHITE); pin.setHintTextColor(Color.GRAY); root.addView(pin);
        Button save=button("SIMPAN PIN"); save.setOnClickListener(v->{String p=pin.getText().toString(); if(p.length()<4||p.length()>6||!p.matches("\\d+")){toast("PIN harus 4–6 digit");return;} getSharedPreferences("nex",0).edit().putString("pin",p).apply(); toast("PIN tersimpan");}); root.addView(save);
        TextView apps=text("PILIH APLIKASI YANG DIKUNCI",14,cyan); apps.setPadding(0,26,0,10); root.addView(apps);
        list=new LinearLayout(this); list.setOrientation(1); root.addView(list);
        for(int i=0;i<names.length;i++){ final String pkg=pkgs[i]; CheckBox cb=new CheckBox(this); cb.setText(names[i]); cb.setTextColor(Color.WHITE); cb.setButtonTintList(android.content.res.ColorStateList.valueOf(cyan)); cb.setChecked(getSharedPreferences("nex",0).getBoolean(pkg,false)); cb.setOnCheckedChangeListener((v,c)->getSharedPreferences("nex",0).edit().putBoolean(pkg,c).apply()); list.addView(cb); }
        Button access=button("AKTIFKAN IZIN PENGUNCI"); access.setOnClickListener(v->{startActivity(new Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS));}); root.addView(access);
        TextView note=text("Aktifkan layanan NEXLOCK pada menu Aksesibilitas Android. Izin ini diperlukan agar aplikasi dapat mendeteksi aplikasi pilihan yang dibuka.",12,Color.LTGRAY); note.setPadding(0,12,0,0); root.addView(note);
        setContentView(root);
    }
    Button button(String s){ Button b=new Button(this); b.setText(s); b.setTextColor(Color.WHITE); b.setBackgroundTintList(android.content.res.ColorStateList.valueOf(Color.rgb(15,65,125))); return b; }
    void toast(String s){Toast.makeText(this,s,Toast.LENGTH_SHORT).show();}
}
