package com.blink.widgets;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.Context;
import android.widget.RemoteViews;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class ClockWidget extends AppWidgetProvider {
 @Override public void onUpdate(Context c, AppWidgetManager m, int[] ids) {
  for (int id: ids) {
   RemoteViews v = new RemoteViews(c.getPackageName(), R.layout.widget_clock);
   Date now = new Date();
   v.setTextViewText(R.id.time, new SimpleDateFormat("HH:mm", Locale.getDefault()).format(now));
   v.setTextViewText(R.id.date, new SimpleDateFormat("EEE, dd MMM", Locale.getDefault()).format(now).toUpperCase(Locale.getDefault()));
   m.updateAppWidget(id, v);
  }
 }
}
