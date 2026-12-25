package com.yy.iheima.startup;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;

/** Redirects legacy Likee post-login navigation into the Viewer shell. */
public final class MainActivity extends Activity {
    @Override protected void onCreate(Bundle state) {
        super.onCreate(state);
        startActivity(new Intent(this, app.likeeviewer.MainActivity.class));
        finish();
    }
}
