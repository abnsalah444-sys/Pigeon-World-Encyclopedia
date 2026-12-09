
package com.pigeonworld.encyclopedia;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setGravity(Gravity.CENTER);
        layout.setBackgroundColor(Color.rgb(245, 248, 246));
        layout.setPadding(32, 32, 32, 32);

        TextView title = new TextView(this);
        title.setText("🐦 موسوعة الحمام العالمية");
        title.setTextSize(27);
        title.setTextColor(Color.rgb(25, 90, 70));
        title.setGravity(Gravity.CENTER);

        TextView subtitle = new TextView(this);
        subtitle.setText("Pigeon World Encyclopedia\n\nاكتشف سلالات الحمام حول العالم");
        subtitle.setTextSize(19);
        subtitle.setTextColor(Color.DKGRAY);
        subtitle.setGravity(Gravity.CENTER);
        subtitle.setPadding(0, 35, 0, 0);

        layout.addView(title);
        layout.addView(subtitle);

        setContentView(layout);
    }
}
