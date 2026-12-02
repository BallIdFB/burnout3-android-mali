
package com.ballidfb.burnout3;

import android.app.Activity;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.TextView;

public class MainActivity extends Activity {

    static {
        System.loadLibrary("burnout3");
    }

    public native String getNativeMessage();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        TextView message = new TextView(this);
        message.setText(getNativeMessage());
        message.setTextSize(20);
        message.setGravity(Gravity.CENTER);
        message.setPadding(32, 32, 32, 32);

        setContentView(message);
    }
}
