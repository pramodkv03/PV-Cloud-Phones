
package com.pvcloudphones.app;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.*;

public class MainActivity extends Activity {

    LinearLayout layout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(24, 35, 24, 24);
        layout.setBackgroundColor(Color.rgb(15, 17, 25));

        TextView title = new TextView(this);
        title.setText("PV CLOUD PHONES");
        title.setTextSize(25);
        title.setTextColor(Color.WHITE);
        title.setGravity(Gravity.CENTER);
        title.setPadding(0, 20, 0, 20);
        layout.addView(title);

        TextView subtitle = new TextView(this);
        subtitle.setText("Virtual Device Profile Manager");
        subtitle.setTextColor(Color.LTGRAY);
        subtitle.setGravity(Gravity.CENTER);
        layout.addView(subtitle);

        Button add = new Button(this);
        add.setText("+ ADD NEW DEVICE PROFILE");
        layout.addView(add);

        add.setOnClickListener(v -> {
            EditText name = new EditText(this);
            name.setHint("Enter device profile name");

            new android.app.AlertDialog.Builder(this)
                .setTitle("New Device Profile")
                .setView(name)
                .setPositiveButton("Create", (d, w) -> {
                    String value = name.getText().toString().trim();
                    if (!value.isEmpty()) {
                        TextView device = new TextView(this);
                        device.setText("📱  " + value +
                            "\n   Local profile");
                        device.setTextColor(Color.WHITE);
                        device.setTextSize(17);
                        device.setPadding(16, 22, 16, 22);
                        layout.addView(device);
                    }
                })
                .setNegativeButton("Cancel", null)
                .show();
        });

        TextView info = new TextView(this);
        info.setText(
            "\n10+ Local Profiles Supported\n\n" +
            "Status: Profile Manager Ready\n\n" +
            "Note: Profiles are not real cloud phones."
        );
        info.setTextColor(Color.LTGRAY);
        info.setTextSize(14);
        layout.addView(info);

        ScrollView scroll = new ScrollView(this);
        scroll.addView(layout);
        setContentView(scroll);
    }
}
