package com.blink.widgets;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.Context;
import android.widget.RemoteViews;
import java.text.DateFormatSymbols;
import java.util.Calendar;
import java.util.Locale;

public class CalendarWidget extends AppWidgetProvider {
 @Override public void onUpdate(Context c, AppWidgetManager m, int[] ids) {
  Calendar cal = Calendar.getInstance();
  int year=cal.get(Calendar.YEAR), month=cal.get(Calendar.MONTH), today=cal.get(Calendar.DAY_OF_MONTH);
  Calendar first=(Calendar)cal.clone(); first.set(Calendar.DAY_OF_MONTH,1);
  int offset=(first.get(Calendar.DAY_OF_WEEK)+5)%7;
  int days=cal.getActualMaximum(Calendar.DAY_OF_MONTH);
  StringBuilder s=new StringBuilder("M  T  W  T  F  S  S\n");
  for(int i=0;i<offset;i++) s.append("   ");
  for(int d=1;d<=days;d++){
   if(d==today) s.append(String.format(Locale.US,"[%2d]",d));
   else s.append(String.format(Locale.US,"%2d ",d));
   if((offset+d)%7==0) s.append("\n");
  }
  String mon=new DateFormatSymbols().getMonths()[month].toUpperCase(Locale.getDefault());
  for(int id:ids){
   RemoteViews v=new RemoteViews(c.getPackageName(),R.layout.widget_calendar);
   v.setTextViewText(R.id.month,mon+"  "+year);
   v.setTextViewText(R.id.grid,s.toString());
   m.updateAppWidget(id,v);
  }
 }
}
