package com.glody.vpn;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.view.View;
import android.widget.*;

public class MainActivity extends Activity {
    private int dp(float v) { return (int)(v * getResources().getDisplayMetrics().density); }

    private TextView text(String value, int size, int color, boolean bold) {
        TextView t = new TextView(this);
        t.setText(value);
        t.setTextSize(size);
        t.setTextColor(color);
        if (bold) t.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        return t;
    }

    private Button button(String label) {
        Button b = new Button(this);
        b.setText(label);
        b.setAllCaps(false);
        b.setTextColor(Color.WHITE);
        b.setBackgroundTintList(android.content.res.ColorStateList.valueOf(Color.rgb(83, 62, 190)));
        return b;
    }

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        getWindow().setStatusBarColor(Color.rgb(9,13,32));
        getWindow().setNavigationBarColor(Color.rgb(9,13,32));

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(22), dp(28), dp(22), dp(20));
        root.setBackgroundColor(Color.rgb(9,13,32));

        TextView brand = text("GLODY VPN", 30, Color.WHITE, true);
        brand.setGravity(Gravity.CENTER);
        root.addView(brand);

        TextView tagline = text("SECURE • SIMPLE • CONNECTED", 12, Color.rgb(172,164,230), true);
        tagline.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams tagp = new LinearLayout.LayoutParams(-1, -2);
        tagp.bottomMargin = dp(30);
        root.addView(tagline, tagp);

        TextView status = text("PRÊT À CONFIGURER", 17, Color.rgb(125,218,190), true);
        status.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams sp = new LinearLayout.LayoutParams(-1, dp(58));
        sp.bottomMargin = dp(18);
        root.addView(status, sp);

        TextView info = text("Bienvenue dans GLODY VPN\n\nCette première version contient l'interface de départ. Aucun tunnel VPN n'est encore configuré.", 16, Color.WHITE, false);
        info.setGravity(Gravity.CENTER);
        info.setPadding(dp(12), dp(18), dp(12), dp(18));
        info.setBackgroundColor(Color.rgb(21,27,55));
        LinearLayout.LayoutParams ip = new LinearLayout.LayoutParams(-1, -2);
        ip.bottomMargin = dp(22);
        root.addView(info, ip);

        Button importBtn = button("Importer une configuration");
        root.addView(importBtn, new LinearLayout.LayoutParams(-1, dp(54)));
        importBtn.setOnClickListener(v -> new AlertDialog.Builder(this)
            .setTitle("Importation")
            .setMessage("L'importation VMess/VLESS et le scanner QR seront ajoutés dans une prochaine version.")
            .setPositiveButton("OK", null).show());

        Button serversBtn = button("Mes serveurs");
        LinearLayout.LayoutParams bp = new LinearLayout.LayoutParams(-1, dp(54));
        bp.topMargin = dp(12);
        root.addView(serversBtn, bp);
        serversBtn.setOnClickListener(v -> new AlertDialog.Builder(this)
            .setTitle("Serveurs")
            .setMessage("Aucun serveur n'est encore configuré. Utilise uniquement un serveur que tu possèdes ou que tu es autorisé à utiliser.")
            .setPositiveButton("OK", null).show());

        TextView footer = text("GLODY VPN  •  Version 1.0", 12, Color.rgb(150,151,180), false);
        footer.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams fp = new LinearLayout.LayoutParams(-1, -2);
        fp.topMargin = dp(28);
        root.addView(footer, fp);

        setContentView(root);
    }
}
