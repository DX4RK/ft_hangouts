package com.example.ft_hangouts;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.widget.Toast;

import java.text.DateFormat;
import java.util.Date;

public class FtHangoutsApp extends Application
        implements Application.ActivityLifecycleCallbacks {

    private boolean rotating = false;
    private int activitiesCount = 0;
    private long lastActivityTime = -1;

    @Override
    public void onCreate() {
        super.onCreate();
        registerActivityLifecycleCallbacks(this);
    }

    @Override
    public void onActivityCreated(Activity activity, Bundle savedInstanceState) {

    }

    @Override
    public void onActivityDestroyed(Activity activity) {

    }

    @Override
    public void onActivityPaused(Activity activity) {

    }

    @Override
    public void onActivityResumed(Activity activity) {

    }

    @Override
    public void onActivitySaveInstanceState(Activity activity, Bundle outState) {

    }

    @Override
    public void onActivityStarted(Activity activity) {
        activitiesCount++;
        if (rotating) {
            rotating = false;
            return;
        }
        if (activitiesCount == 1 && lastActivityTime != -1) {
            String time = DateFormat.getDateTimeInstance().format(new Date(lastActivityTime));
            Toast.makeText(activity, getString(R.string.last_background, time),
                    Toast.LENGTH_LONG).show();
        }
    }

    @Override
    public void onActivityStopped(Activity activity) {
        activitiesCount--;
        if (activity.isChangingConfigurations()) {
            rotating = true;
            return;
        };
        if (activitiesCount == 0) {
            lastActivityTime = System.currentTimeMillis();
        }
    }
}