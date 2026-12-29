package com.blink.widgets;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.BatteryManager;
import android.widget.RemoteViews;

public class BatteryWidget extends AppWidgetProvider {
 @Override public void onUpdate(Context c, AppWidgetManager m, int[] ids) {
  Intent i=c.registerReceiver(null,new IntentFilter(Intent.ACTION_BATTERY_CHANGED));
  int level= i==null ? -1 : i.getIntExtra(BatteryManager.EXTRA_LEVEL,-1);
  int scale= i==null ? 100 : i.getIntExtra(BatteryManager.EXTRA_SCALE,100);
  int pct=(level<0)?0:Math.round(level*100f/Math.max(scale,1));
  boolean charging=i!=null && (i.getIntExtra(BatteryManager.EXTRA_STATUS,-1)==BatteryManager.BATTERY_STATUS_CHARGING
    || i.getIntExtra(BatteryManager.EXTRA_STATUS,-1)==BatteryManager.BATTERY_STATUS_FULL);
  for(int id:ids){
   RemoteViews v=new RemoteViews(c.getPackageName(),R.layout.widget_battery);
   v.setTextViewText(R.id.percent,pct+"%");
   v.setTextViewText(R.id.status,charging?"CHARGING":"BATTERY");
   m.updateAppWidget(id,v);
  }
 }
}
