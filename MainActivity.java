package com.pvcloudphones.app;

import android.app.*;
import android.os.Bundle;
import android.content.*;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.*;
import android.widget.*;
import org.json.*;
import java.util.*;

public class MainActivity extends Activity {
    final String PREF="pv_cloud_profiles";
    final int BG=Color.rgb(11,16,32), PANEL=Color.rgb(24,35,57), BLUE=Color.rgb(79,140,255);
    LinearLayout root, list;
    ArrayList<JSONObject> profiles=new ArrayList<>();

    int dp(float v){return (int)(v*getResources().getDisplayMetrics().density+.5f);}
    GradientDrawable shape(int color,int radius){
        GradientDrawable d=new GradientDrawable(); d.setColor(color); d.setCornerRadius(dp(radius)); return d;
    }
    TextView text(String s,int size,int color,boolean bold){
        TextView t=new TextView(this); t.setText(s); t.setTextSize(size); t.setTextColor(color);
        if(bold)t.setTypeface(Typeface.DEFAULT,Typeface.BOLD); return t;
    }
    LinearLayout vertical(){ LinearLayout l=new LinearLayout(this); l.setOrientation(1); return l; }
    void pad(View v,int a){v.setPadding(dp(a),dp(a),dp(a),dp(a));}
    @Override public void onCreate(Bundle b){super.onCreate(b); load(); showHome();}
    void load(){
        try{
            JSONArray a=new JSONArray(getSharedPreferences(PREF,0).getString("data","[]"));
            for(int i=0;i<a.length();i++)profiles.add(a.getJSONObject(i));
        }catch(Exception ignored){}
    }
    void save(){
        JSONArray a=new JSONArray(); for(JSONObject p:profiles)a.put(p);
        getSharedPreferences(PREF,0).edit().putString("data",a.toString()).apply();
    }
    void setup(String title){
        root=vertical(); root.setBackgroundColor(BG); root.setPadding(dp(18),dp(24),dp(18),dp(16));
        ScrollView scroll=new ScrollView(this); scroll.addView(root); setContentView(scroll);
        TextView brand=text("PV CLOUD PHONES",13,BLUE,true); root.addView(brand);
        TextView heading=text(title,27,Color.WHITE,true); LinearLayout.LayoutParams hp=new LinearLayout.LayoutParams(-1,-2); hp.topMargin=dp(8); root.addView(heading,hp);
    }
    TextView button(String label,Runnable action){
        TextView b=text(label,14,Color.WHITE,true); b.setGravity(17); b.setPadding(dp(14),dp(13),dp(14),dp(13)); b.setBackground(shape(BLUE,12)); b.setOnClickListener(v->action.run()); return b;
    }
    void showHome(){
        setup("Cloud Dashboard");
        TextView sub=text("Manage your independent Android test profiles",14,0xFFB8C7DA,false);
        root.addView(sub);
        LinearLayout stats=new LinearLayout(this); stats.setOrientation(0);
        stats.addView(stat(profiles.size()+"","Saved Profiles")); stats.addView(stat("2","Target Sessions"));
        LinearLayout.LayoutParams sp=new LinearLayout.LayoutParams(-1,-2); sp.topMargin=dp(18); root.addView(stats,sp);
        TextView note=text("LOCAL PROFILE MANAGER  •  CLOUD RUNTIME NOT CONNECTED",10,0xFFFFC66D,true);
        note.setPadding(0,dp(18),0,dp(12)); root.addView(note);
        LinearLayout actions=new LinearLayout(this); actions.setOrientation(0);
        TextView add=button("+  Add Profile",()->profileDialog(null,-1));
        actions.addView(add,new LinearLayout.LayoutParams(0,-2,1)); root.addView(actions);
        TextView section=text("Your device profiles",18,Color.WHITE,true); section.setPadding(0,dp(24),0,dp(10)); root.addView(section);
        list=vertical(); root.addView(list); renderProfiles();
        TextView footer=text("This app stores profile settings on this phone. It does not create real cloud devices, change your phone's IMEI, or assign independent public IP addresses.",12,0xFF91A0B8,false);
        footer.setPadding(0,dp(22),0,dp(12)); root.addView(footer);
    }
    View stat(String value,String label){
        LinearLayout c=vertical(); c.setBackground(shape(PANEL,14)); c.setPadding(dp(16),dp(14),dp(16),dp(14));
        TextView v=text(value,25,Color.WHITE,true); TextView l=text(label,12,0xFFB8C7DA,false); c.addView(v); c.addView(l);
        LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(0,-2,1); p.setMargins(0,dp(16),dp(8),0); c.setLayoutParams(p); return c;
    }
    void renderProfiles(){
        list.removeAllViews();
        if(profiles.isEmpty()){ TextView empty=text("No profiles yet. Tap Add Profile to create your first test profile.",14,0xFFB8C7DA,false); empty.setPadding(0,dp(12),0,dp(12)); list.addView(empty); return; }
        for(int i=0;i<profiles.size();i++){
            final int index=i; JSONObject p=profiles.get(i);
            LinearLayout card=vertical(); card.setBackground(shape(PANEL,14)); card.setPadding(dp(14),dp(13),dp(14),dp(13));
            String name=p.optString("name","Device "+(i+1));
            TextView n=text(name,17,Color.WHITE,true); card.addView(n);
            TextView details=text(p.optString("android","Android 14")+"  •  "+p.optString("model","Generic test profile"),12,0xFFB8C7DA,false);
            details.setPadding(0,dp(5),0,dp(10)); card.addView(details);
            LinearLayout row=new LinearLayout(this); row.setOrientation(0);
            TextView edit=smallButton("Edit",()->profileDialog(p,index));
            TextView del=smallButton("Delete",()->new AlertDialog.Builder(this).setTitle("Delete profile?").setMessage(name).setNegativeButton("Cancel",null).setPositiveButton("Delete",(d,w)->{profiles.remove(index);save();showHome();}).show());
            row.addView(edit); row.addView(del); card.addView(row);
            LinearLayout.LayoutParams cp=new LinearLayout.LayoutParams(-1,-2); cp.bottomMargin=dp(10); list.addView(card,cp);
        }
    }
    TextView smallButton(String s,Runnable r){ TextView t=text(s,12,BLUE,true); t.setPadding(dp(12),dp(8),dp(18),dp(4)); t.setOnClickListener(v->r.run()); return t; }
    EditText field(LinearLayout box,String hint,String value){
        EditText e=new EditText(this); e.setSingleLine(true); e.setTextColor(Color.WHITE); e.setHintTextColor(0xFF8190A8); e.setHint(hint); e.setText(value);
        e.setPadding(dp(12),dp(8),dp(12),dp(8)); e.setBackground(shape(0xFF182339,10));
        LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(-1,-2); p.bottomMargin=dp(10); box.addView(e,p); return e;
    }
    void profileDialog(JSONObject old,int index){
        LinearLayout box=vertical(); box.setPadding(dp(8),dp(8),dp(8),0);
        EditText name=field(box,"Profile name",old==null?"Phone "+(profiles.size()+1):old.optString("name",""));
        EditText model=field(box,"Test model label (e.g. Pixel test profile)",old==null?"Generic test profile":old.optString("model","Generic test profile"));
        EditText android=field(box,"Android version (e.g. Android 14)",old==null?"Android 14":old.optString("android","Android 14"));
        EditText storage=field(box,"Test storage label (e.g. 8 GB)",old==null?"8 GB":old.optString("storage","8 GB"));
        EditText gps=field(box,"GPS test location (label only)",old==null?"Not configured":old.optString("gps","Not configured"));
        new AlertDialog.Builder(this).setTitle(old==null?"Create test profile":"Edit test profile").setView(box)
        .setNegativeButton("Cancel",null).setPositiveButton("Save",(d,w)->{
            try{
                JSONObject p=new JSONObject(); p.put("name",name.getText().toString().trim().isEmpty()?"Device profile":name.getText().toString().trim());
                p.put("model",model.getText().toString().trim()); p.put("android",android.getText().toString().trim());
                p.put("storage",storage.getText().toString().trim()); p.put("gps",gps.getText().toString().trim());
                if(index>=0)profiles.set(index,p); else profiles.add(p); save(); showHome();
            }catch(Exception ignored){}
        }).show();
    }
}
