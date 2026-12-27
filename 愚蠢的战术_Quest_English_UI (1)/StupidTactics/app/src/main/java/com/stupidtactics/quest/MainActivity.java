package com.stupidtactics.quest;

import android.app.Activity;
import android.os.Bundle;
import android.os.Build;
import android.content.Intent;
import android.net.Uri;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.concurrent.TimeUnit;

public class MainActivity extends Activity {
    private final int bg=Color.rgb(22,22,21), panel=Color.rgb(34,33,31), panel2=Color.rgb(45,42,38), cream=Color.rgb(244,235,222), muted=Color.rgb(183,171,155), accent=Color.rgb(205,145,96), green=Color.rgb(132,174,137);
    private LinearLayout rootLayout; private TextView deviceInfo, rootStatus, rootDetails, activityLog, compatibility;

    @Override public void onCreate(Bundle state){ super.onCreate(state); getWindow().setStatusBarColor(bg); getWindow().setNavigationBarColor(bg); getWindow().getDecorView().setSystemUiVisibility(0); buildUi(); refreshDevice(); checkRoot(); }

    private void buildUi(){
        ScrollView scroll=new ScrollView(this); scroll.setFillViewport(true); scroll.setBackgroundColor(bg);
        rootLayout=new LinearLayout(this); rootLayout.setOrientation(LinearLayout.VERTICAL); rootLayout.setPadding(dp(20),dp(24),dp(20),dp(32)); scroll.addView(rootLayout); setContentView(scroll);
        TextView eyebrow=txt("QUEST TOOLKIT  /  HEADSET EDITION",11,accent,true); rootLayout.addView(eyebrow);
        TextView title=txt("Stupid Tactics",31,cream,true); LinearLayout.LayoutParams tp=new LinearLayout.LayoutParams(-1,-2); tp.topMargin=dp(5); rootLayout.addView(title,tp);
        TextView chinese=txt("愚蠢的战术  ·  Built for Quest 3 & Quest 3S",14,muted,false); rootLayout.addView(chinese);
        TextView intro=txt("A standalone utility for device info, root status and headset tools. No PC is needed for everyday use.",14,muted,false); LinearLayout.LayoutParams ip=new LinearLayout.LayoutParams(-1,-2); ip.topMargin=dp(13); ip.bottomMargin=dp(20); rootLayout.addView(intro,ip);

        LinearLayout dev=card("Device overview","设备信息  /  DEVICE INFO"); deviceInfo=txt("Reading headset information…",14,muted,false); dev.addView(deviceInfo); compatibility=txt("Checking device support…",13,accent,true); LinearLayout.LayoutParams cp=new LinearLayout.LayoutParams(-1,-2); cp.topMargin=dp(10); dev.addView(compatibility,cp); button(dev,"Refresh device info  ·  刷新",v->refreshDevice(),false);

        LinearLayout rt=card("Root status","Root 权限  /  ROOT ACCESS"); rootStatus=txt("Checking for an existing root session…",17,cream,true); rt.addView(rootStatus); rootDetails=txt("This check does not root the headset. It only verifies whether an installed root service grants uid 0.",13,muted,false); LinearLayout.LayoutParams rd=new LinearLayout.LayoutParams(-1,-2); rd.topMargin=dp(8); rd.bottomMargin=dp(6); rt.addView(rootDetails,rd); button(rt,"Check root again  ·  重新检查",v->checkRoot(),false); button(rt,"Open SukiSU Nova  ·  打开管理器",v->openPackage("com.sukisu.nova"),true);

        LinearLayout tools=card("Rooting resources","Root 指南  /  ROOT TOOLS"); TextView warn=txt("Root is firmware-dependent. This app will not guess offsets, flash partitions, or claim success without uid 0 verification. An incompatible exploit can crash or permanently damage a headset.",13,muted,false); tools.addView(warn); button(tools,"Rootbeer project & releases  ·  官方项目",v->openUrl("https://github.com/mlsplays/ROOTBEER-Lantern/releases"),false); button(tools,"SukiSU Nova documentation  ·  使用说明",v->openUrl("https://sukisu.org/guide/installation"),true);

        LinearLayout files=card("File tools","文件工具  /  FILE TOOLS"); button(files,"Choose an APK to install  ·  选择 APK",v->pickApk(),false); button(files,"Open Android app settings  ·  应用设置",v->{Intent i=new Intent(android.provider.Settings.ACTION_APPLICATION_DETAILS_SETTINGS,Uri.parse("package:"+getPackageName()));startActivity(i);},true);

        LinearLayout logs=card("Activity","运行记录  /  ACTIVITY"); activityLog=txt("App started.",13,muted,false); logs.addView(activityLog);
        TextView foot=txt("Stupid Tactics  愚蠢的战术  ·  Version 1.1",11,muted,false); foot.setGravity(Gravity.CENTER); LinearLayout.LayoutParams fp=new LinearLayout.LayoutParams(-1,-2); fp.topMargin=dp(8); rootLayout.addView(foot,fp);
    }

    private LinearLayout card(String title,String subtitle){ LinearLayout box=new LinearLayout(this); box.setOrientation(LinearLayout.VERTICAL); box.setPadding(dp(17),dp(16),dp(17),dp(17)); GradientDrawable shape=new GradientDrawable(); shape.setColor(panel); shape.setCornerRadius(dp(23)); box.setBackground(shape); LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(-1,-2); lp.bottomMargin=dp(14); rootLayout.addView(box,lp); TextView h=txt(title,19,cream,true); box.addView(h); TextView s=txt(subtitle,10,accent,true); LinearLayout.LayoutParams sl=new LinearLayout.LayoutParams(-1,-2); sl.topMargin=dp(4); sl.bottomMargin=dp(13); box.addView(s,sl); return box; }
    private void button(LinearLayout parent,String label,View.OnClickListener click,boolean secondary){ Button b=new Button(this); b.setText(label); b.setTextColor(cream); b.setTextSize(13); b.setAllCaps(false); b.setTypeface(Typeface.DEFAULT,Typeface.BOLD); b.setGravity(Gravity.CENTER); GradientDrawable d=new GradientDrawable(); d.setColor(secondary?panel2:Color.rgb(91,64,45)); d.setCornerRadius(dp(17)); b.setBackground(d); b.setPadding(dp(12),dp(7),dp(12),dp(7)); b.setMinHeight(dp(48)); LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(-1,-2); lp.topMargin=dp(7); parent.addView(b,lp); b.setOnClickListener(click); }
    private TextView txt(String s,int size,int color,boolean bold){ TextView t=new TextView(this); t.setText(s); t.setTextSize(size); t.setTextColor(color); t.setIncludeFontPadding(true); if(bold)t.setTypeface(Typeface.DEFAULT,Typeface.BOLD); return t; }
    private int dp(int n){return (int)(n*getResources().getDisplayMetrics().density+0.5f);}
    private void log(String s){if(activityLog!=null)activityLog.setText(s);}
    private String prop(String key){try{Process p=new ProcessBuilder("getprop",key).redirectErrorStream(true).start();BufferedReader r=new BufferedReader(new InputStreamReader(p.getInputStream()));String s=r.readLine();p.waitFor(2,TimeUnit.SECONDS);return s==null?"Unknown":s;}catch(Exception e){return "Unknown";}}

    private void refreshDevice(){ String model=Build.MODEL, device=Build.DEVICE, build=prop("ro.build.version.incremental"), kernel="Unknown"; try{Process p=new ProcessBuilder("sh","-c","uname -r").redirectErrorStream(true).start();BufferedReader r=new BufferedReader(new InputStreamReader(p.getInputStream()));kernel=r.readLine();p.waitFor(2,TimeUnit.SECONDS);if(kernel==null)kernel="Unknown";}catch(Exception ignored){} boolean q3="eureka".equalsIgnoreCase(device), q3s="panther".equalsIgnoreCase(device); boolean supported=q3||q3s; deviceInfo.setText("Model: "+model+"\nDevice code: "+device+"\nAndroid: "+Build.VERSION.RELEASE+" (SDK "+Build.VERSION.SDK_INT+")\nOS build: "+build+"\nKernel: "+kernel+"\nABI: "+Build.SUPPORTED_ABIS[0]); compatibility.setText(supported?"Quest hardware detected  ·  "+(q3?"Quest 3":"Quest 3S"):"Unconfirmed headset — Quest 3 / 3S recommended"); compatibility.setTextColor(supported?green:accent); log("Device details refreshed."); }

    private void checkRoot(){ if(rootStatus==null)return; rootStatus.setText("Checking…"); rootDetails.setText("Running a read-only uid 0 check."); new Thread(()->{String out="Root is not available.";String detail="No usable su response was returned.";try{Process p=new ProcessBuilder("su","-c","id").redirectErrorStream(true).start();BufferedReader r=new BufferedReader(new InputStreamReader(p.getInputStream()));StringBuilder b=new StringBuilder();String line;while((line=r.readLine())!=null)b.append(line).append('\n');boolean done=p.waitFor(5,TimeUnit.SECONDS);String result=b.toString();if(!done){p.destroyForcibly();detail="su check timed out.";}else if(p.exitValue()==0&&result.contains("uid=0")){out="ROOT ACCESS VERIFIED";detail=result.trim();}else{detail=result.isEmpty()?"su exists but did not return uid 0.":result.trim();}}catch(Exception e){detail="No root service found: "+e.getClass().getSimpleName();}final String a=out,bb=detail;runOnUiThread(()->{rootStatus.setText(a);rootStatus.setTextColor(a.startsWith("ROOT")?green:cream);rootDetails.setText(bb+"\n\nThis app does not install a kernel exploit or make an unsupported firmware rootable.");log("Root status check finished.");});}).start(); }
    private void openPackage(String pkg){Intent i=getPackageManager().getLaunchIntentForPackage(pkg);if(i==null){Toast.makeText(this,"SukiSU Nova is not installed.",Toast.LENGTH_LONG).show();log("SukiSU Nova was not found.");}else{startActivity(i);log("Opened SukiSU Nova.");}}
    private void openUrl(String url){try{startActivity(new Intent(Intent.ACTION_VIEW,Uri.parse(url)));}catch(Exception e){Toast.makeText(this,"No browser available.",Toast.LENGTH_SHORT).show();}}
    private void pickApk(){Intent i=new Intent(Intent.ACTION_OPEN_DOCUMENT);i.setType("application/vnd.android.package-archive");i.addCategory(Intent.CATEGORY_OPENABLE);try{startActivityForResult(i,11);}catch(Exception e){log("Unable to open file picker.");}}
    @Override protected void onActivityResult(int requestCode,int resultCode,Intent data){super.onActivityResult(requestCode,resultCode,data);if(requestCode==11&&resultCode==RESULT_OK&&data!=null&&data.getData()!=null){Uri u=data.getData();Intent i=new Intent(Intent.ACTION_VIEW);i.setDataAndType(u,"application/vnd.android.package-archive");i.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);try{startActivity(i);log("Opened Android package installer.");}catch(Exception e){log("Could not open package installer: "+e.getMessage());}}}
}
