
package com.f2m.tv;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends Activity {

    LinearLayout root;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        getWindow().getDecorView().setSystemUiVisibility(
            View.SYSTEM_UI_FLAG_FULLSCREEN |
            View.SYSTEM_UI_FLAG_HIDE_NAVIGATION |
            View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY
        );

        showHome();
    }

    private TextView text(String value, int size) {
        TextView t = new TextView(this);
        t.setText(value);
        t.setTextSize(size);
        t.setTextColor(Color.WHITE);
        t.setTypeface(null, Typeface.BOLD);
        t.setGravity(Gravity.CENTER);
        t.setPadding(20, 20, 20, 20);
        return t;
    }

    private void showHome() {
        root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setGravity(Gravity.CENTER);
        root.setPadding(55, 30, 55, 30);
        root.setBackgroundColor(Color.rgb(12, 14, 25));

        setContentView(root);

        TextView logo = text("F2M", 48);
        logo.setTextColor(Color.rgb(0, 210, 160));
        root.addView(logo);

        root.addView(text("دنیای فیلم و سریال", 23));

        addButton("جستجوی فیلم", () ->
            Toast.makeText(this, "بخش جستجو به زودی", Toast.LENGTH_SHORT).show()
        );

        addButton("فیلم‌ها", () -> showCategory("فیلم‌ها"));

        addButton("سریال‌ها", () -> showCategory("سریال‌ها"));

        addButton("تنظیمات", () ->
            Toast.makeText(this, "تنظیمات", Toast.LENGTH_SHORT).show()
        );
    }

    private void addButton(String title, Runnable action) {
        Button button = new Button(this);
        button.setText(title);
        button.setTextSize(18);
        button.setAllCaps(false);
        button.setFocusable(true);
        button.setOnClickListener(v -> action.run());

        LinearLayout.LayoutParams params =
            new LinearLayout.LayoutParams(
                420,
                65
            );

        params.setMargins(0, 8, 0, 8);
        root.addView(button, params);

        button.setOnFocusChangeListener((v, focused) -> {
            button.setScaleX(focused ? 1.05f : 1f);
            button.setScaleY(focused ? 1.05f : 1f);
        });
    }

    private void showCategory(String category) {
        root.removeAllViews();

        root.addView(text(category, 32));

        root.addView(text(
            "محتوای این بخش پس از اتصال به سایت نمایش داده می‌شود.",
            18
        ));

        addButton("بازگشت", this::showHome);
    }
}
