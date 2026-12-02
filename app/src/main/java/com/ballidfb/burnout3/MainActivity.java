package com.ballidfb.burnout3;

import android.app.Activity;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.TextView;

public class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        TextView message = new TextView(this);
        message.setText("BURNOUT 3 ANDROID\n\nKerangka aplikasi berhasil dijalankan.\nMesin game belum dipasang.");
        message.setTextSize(20);
        message.setGravity(Gravity.CENTER);
        message.setPadding(32, 32, 32, 32);

        setContentView(message);
    }
}
