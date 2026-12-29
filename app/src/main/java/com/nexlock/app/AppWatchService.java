package com.nexlock.app;

import android.accessibilityservice.AccessibilityService;
import android.view.accessibility.AccessibilityEvent;
import android.content.Intent;
import android.os.SystemClock;

public class AppWatchService extends AccessibilityService {
    private String lastPackage="";
    private long lastLaunch=0;
    @Override public void onAccessibilityEvent(AccessibilityEvent event) {
        if(event==null || event.getEventType()!=AccessibilityEvent.TYPE_WINDOW_STATE_CHANGED) return;
        CharSequence p=event.getPackageName(); if(p==null) return;
        String pkg=p.toString();
        if(pkg.equals(getPackageName()) || pkg.equals("com.android.systemui")) return;
        if(!getSharedPreferences("nex",0).getBoolean(pkg,false)) return;
        long now=SystemClock.elapsedRealtime();
        if(pkg.equals(lastPackage) && now-lastLaunch<1200) return;
        lastPackage=pkg; lastLaunch=now;
        Intent i=new Intent(this,LockActivity.class);
        i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK|Intent.FLAG_ACTIVITY_CLEAR_TOP);
        i.putExtra("locked_package",pkg);
        startActivity(i);
    }
    @Override public void onInterrupt() {}
}
