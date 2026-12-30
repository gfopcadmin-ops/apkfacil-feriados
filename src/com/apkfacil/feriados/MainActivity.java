package com.apkfacil.feriados;

import android.app.Activity;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.apkfacil.uikit.Ui;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;

/**
 * Calendário e Feriados — calendário mensal com feriados nacionais do Brasil e de Portugal
 * para 2026 e 2027, além de contagem regressiva para o próximo feriado. APK Fácil, com.apkfacil.feriados.
 */
public class MainActivity extends Activity {
    private static final int C1 = 0xFF15803D, C2 = 0xFF65A30D;
    private static final int RED = 0xFFDC2626, GOLD = 0xFFF59E0B;

    private Ui ui;
    private int year = 2026, country = 0, month = 11; // começa em dezembro de 2026
    private TextView[] yearChips = new TextView[2], countryChips = new TextView[2];
    private TextView monthTitle;
    private LinearLayout grid, nextBox, listBox;

    private static final String[][] BR_2026 = {
            {"01-01", "Confraternização Universal", "nacional"},
            {"02-16", "Carnaval (segunda)", "facultativo"},
            {"02-17", "Carnaval (terça)", "facultativo"},
            {"04-03", "Sexta-feira da Paixão", "nacional"},
            {"04-21", "Tiradentes", "nacional"},
            {"05-01", "Dia do Trabalho", "nacional"},
            {"06-04", "Corpus Christi", "facultativo"},
            {"09-07", "Independência do Brasil", "nacional"},
            {"10-12", "Nossa Sra. Aparecida", "nacional"},
            {"11-02", "Finados", "nacional"},
            {"11-15", "Proclamação da República", "nacional"},
            {"11-20", "Dia da Consciência Negra", "nacional"},
            {"12-25", "Natal", "nacional"},
    };
    private static final String[][] BR_2027 = {
            {"01-01", "Confraternização Universal", "nacional"},
            {"02-08", "Carnaval (segunda)", "facultativo"},
            {"02-09", "Carnaval (terça)", "facultativo"},
            {"03-26", "Sexta-feira da Paixão", "nacional"},
            {"04-21", "Tiradentes", "nacional"},
            {"05-01", "Dia do Trabalho", "nacional"},
            {"05-27", "Corpus Christi", "facultativo"},
            {"09-07", "Independência do Brasil", "nacional"},
            {"10-12", "Nossa Sra. Aparecida", "nacional"},
            {"11-02", "Finados", "nacional"},
            {"11-15", "Proclamação da República", "nacional"},
            {"11-20", "Dia da Consciência Negra", "nacional"},
            {"12-25", "Natal", "nacional"},
    };
    private static final String[][] PT_2026 = {
            {"01-01", "Ano Novo", "nacional"},
            {"04-03", "Sexta-feira Santa", "nacional"},
            {"04-05", "Páscoa", "nacional"},
            {"04-25", "Dia da Liberdade", "nacional"},
            {"05-01", "Dia do Trabalhador", "nacional"},
            {"06-04", "Corpo de Deus", "nacional"},
            {"06-10", "Dia de Portugal", "nacional"},
            {"08-15", "Assunção de Nossa Senhora", "nacional"},
            {"10-05", "Implantação da República", "nacional"},
            {"11-01", "Todos os Santos", "nacional"},
            {"12-01", "Restauração da Independência", "nacional"},
            {"12-08", "Imaculada Conceição", "nacional"},
            {"12-25", "Natal", "nacional"},
    };
    private static final String[][] PT_2027 = {
            {"01-01", "Ano Novo", "nacional"},
            {"03-26", "Sexta-feira Santa", "nacional"},
            {"03-28", "Páscoa", "nacional"},
            {"04-25", "Dia da Liberdade", "nacional"},
            {"05-01", "Dia do Trabalhador", "nacional"},
            {"05-27", "Corpo de Deus", "nacional"},
            {"06-10", "Dia de Portugal", "nacional"},
            {"08-15", "Assunção de Nossa Senhora", "nacional"},
            {"10-05", "Implantação da República", "nacional"},
            {"11-01", "Todos os Santos", "nacional"},
            {"12-01", "Restauração da Independência", "nacional"},
            {"12-08", "Imaculada Conceição", "nacional"},
            {"12-25", "Natal", "nacional"},
    };

    private String[][] hols() {
        if (country == 0) return year == 2026 ? BR_2026 : BR_2027;
        return year == 2026 ? PT_2026 : PT_2027;
    }

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        ui = new Ui(this);
        ui.statusBar(C1);
        Calendar now = Calendar.getInstance();
        year = now.get(Calendar.YEAR); if (year != 2026 && year != 2027) year = 2026;
        month = (year == 2026) ? now.get(Calendar.MONTH) : 0;
        if (year != now.get(Calendar.YEAR)) month = 0;

        LinearLayout root = ui.col();
        root.addView(ui.hero("APK Fácil · Calendário", "Calendário e Feriados",
                "Feriados nacionais do Brasil e de Portugal em 2026 e 2027, com calendário completo e contagem regressiva.", C1, C2));
        LinearLayout body = ui.body();
        root.addView(body);

        // selector card
        LinearLayout sel = ui.card();
        sel.addView(ui.tv("Ano", 13, ui.muted, false));
        LinearLayout yr = ui.row();
        String[] ys = {"2026", "2027"};
        for (int i = 0; i < 2; i++) {
            final int idx = i;
            TextView c = ui.chip(ys[i], (i == 0) == (year == 2026), C1);
            c.setOnClickListener(new View.OnClickListener() { public void onClick(View v) { year = 2026 + idx; if (year == 2027 && month < 0) month = 0; refresh(); } });
            yearChips[i] = c;
            LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT);
            lp.rightMargin = ui.dp(8); lp.topMargin = ui.dp(8);
            yr.addView(c, lp);
        }
        sel.addView(yr);
        sel.addView(ui.tv("País", 13, ui.muted, false), ui.match(14));
        LinearLayout cr = ui.row();
        String[] cs = {"Brasil", "Portugal"};
        for (int i = 0; i < 2; i++) {
            final int idx = i;
            TextView c = ui.chip(cs[i], i == 0, C1);
            c.setOnClickListener(new View.OnClickListener() { public void onClick(View v) { country = idx; refresh(); } });
            countryChips[i] = c;
            LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT);
            lp.rightMargin = ui.dp(8); lp.topMargin = ui.dp(8);
            cr.addView(c, lp);
        }
        sel.addView(cr);
        body.addView(sel);

        // calendar card
        LinearLayout cal = ui.card();
        LinearLayout nav = ui.row();
        TextView prev = ui.chip("◀", false, C1);
        TextView next = ui.chip("▶", false, C1);
        monthTitle = ui.tv("", 16.5f, ui.ink, true);
        monthTitle.setGravity(Gravity.CENTER);
        prev.setOnClickListener(new View.OnClickListener() { public void onClick(View v) { month--; if (month < 0) { month = 11; year = year == 2026 ? 2027 : 2026; } refresh(); } });
        next.setOnClickListener(new View.OnClickListener() { public void onClick(View v) { month++; if (month > 11) { month = 0; year = year == 2026 ? 2027 : 2026; } refresh(); } });
        nav.addView(prev);
        nav.addView(monthTitle, ui.weight(1f));
        nav.addView(next);
        cal.addView(nav);

        LinearLayout wk = ui.row();
        String[] dn = {"D", "S", "T", "Q", "Q", "S", "S"};
        wk.setPadding(0, ui.dp(12), 0, ui.dp(4));
        for (int i = 0; i < 7; i++) {
            TextView t = ui.tv(dn[i], 12, i == 0 || i == 6 ? RED : ui.muted, true);
            t.setGravity(Gravity.CENTER);
            wk.addView(t, new LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f));
        }
        cal.addView(wk);
        grid = ui.col();
        cal.addView(grid);
        body.addView(cal);

        // next holiday
        nextBox = ui.col();
        body.addView(nextBox);

        // list
        LinearLayout lc = ui.card();
        lc.addView(ui.tv("Todos os feriados do ano", 16, ui.ink, true));
        listBox = ui.col();
        lc.addView(listBox);
        body.addView(lc);

        LinearLayout notes = ui.card();
        notes.addView(ui.tv("Observações", 16, ui.ink, true));
        notes.addView(ui.tv("• Brasil: feriados nacionais definidos por lei federal. Carnaval e Corpus Christi são pontos facultativos e podem ser emendados conforme o ano.\n• Portugal: feriados nacionais civis e religiosos; feriados municipais variam por cidade.\n• Angola, Moçambique, Cabo Verde e Guiné-Bissau têm calendários próprios — consulte a lista local.", 13, ui.muted, false), ui.match(6));
        notes.addView(ui.tv("Datas baseadas na legislação vigente (Lei 14.759/2023 incluiu o 20 de novembro no Brasil). Em 2027, 25 de abril e 15 de agosto caem no domingo em Portugal.", 12, ui.muted, false), ui.match(8));
        body.addView(notes);

        TextView foot = ui.tv("Feito pela APK Fácil · funciona 100% offline, sem anúncios.", 12, ui.muted, false);
        foot.setPadding(0, ui.dp(14), 0, 0);
        body.addView(foot);

        setContentView(ui.scroll(root));
        refresh();
    }

    private static final String[] MESES = {"Janeiro", "Fevereiro", "Março", "Abril", "Maio", "Junho", "Julho", "Agosto", "Setembro", "Outubro", "Novembro", "Dezembro"};
    private static final String[] SEM = {"dom", "seg", "ter", "qua", "qui", "sex", "sáb"};

    private boolean isHoliday(int y, int m, int d, String[] nameOut) {
        String key = String.format(Locale.US, "%02d-%02d", m + 1, d);
        for (String[] h : hols()) {
            if (h[0].equals(key)) { if (nameOut != null) nameOut[0] = h[1]; return true; }
        }
        return false;
    }

    private void refresh() {
        // chips
        for (int i = 0; i < 2; i++) {
            boolean on = (2026 + i) == year;
            yearChips[i].setTextColor(on ? 0xFFFFFFFF : ui.ink);
            yearChips[i].setBackground(on ? ui.rd(C1, 20) : ui.rdStroke(ui.card, 20, ui.line, 1.2f));
            yearChips[i].setTypeface(on ? Ui.heavy() : Typeface.DEFAULT);
        }
        for (int i = 0; i < 2; i++) {
            boolean on = i == country;
            countryChips[i].setTextColor(on ? 0xFFFFFFFF : ui.ink);
            countryChips[i].setBackground(on ? ui.rd(C1, 20) : ui.rdStroke(ui.card, 20, ui.line, 1.2f));
            countryChips[i].setTypeface(on ? Ui.heavy() : Typeface.DEFAULT);
        }
        monthTitle.setText(MESES[month] + " de " + year);

        // grid
        grid.removeAllViews();
        Calendar c = Calendar.getInstance();
        c.set(year, month, 1);
        int firstDow = c.get(Calendar.DAY_OF_WEEK) - 1; // 0 = domingo
        int dim = c.getActualMaximum(Calendar.DAY_OF_MONTH);
        Calendar today = Calendar.getInstance();
        boolean sameMonth = today.get(Calendar.YEAR) == year && today.get(Calendar.MONTH) == month;
        int td = today.get(Calendar.DAY_OF_MONTH);
        int day = 1 - firstDow;
        while (day <= dim) {
            LinearLayout row = ui.row();
            for (int col = 0; col < 7; col++, day++) {
                if (day < 1 || day > dim) {
                    View v = new View(this);
                    row.addView(v, new LinearLayout.LayoutParams(0, ui.dp(42), 1f));
                    continue;
                }
                final int d = day;
                TextView t = new TextView(this);
                t.setText(String.valueOf(day));
                t.setGravity(Gravity.CENTER);
                t.setTextSize(14);
                boolean hol = isHoliday(year, month, day, null);
                boolean weekend = col == 0 || col == 6;
                boolean isToday = sameMonth && td == day;
                if (hol) {
                    t.setTextColor(0xFFFFFFFF);
                    t.setTypeface(Ui.heavy());
                    t.setBackground(ui.rd(RED, 21));
                } else if (isToday) {
                    t.setTextColor(C1);
                    t.setTypeface(Ui.heavy());
                    t.setBackground(ui.rdStroke(0x00FFFFFF, 21, C1, 2f));
                } else {
                    t.setTextColor(weekend ? 0xFFB9AD9D : ui.ink);
                }
                t.setClickable(true);
                t.setOnClickListener(new View.OnClickListener() {
                    public void onClick(View v) {
                        String nm = null;
                        if (isHoliday(year, month, d, new String[]{""}) || isHoliday(year, month, d, null)) {
                            String[] out = new String[1];
                            isHoliday(year, month, d, out);
                            ui.toast(d + "/" + (month + 1) + "/" + year + " — " + out[0]);
                        }
                    }
                });
                row.addView(t, new LinearLayout.LayoutParams(0, ui.dp(42), 1f));
            }
            grid.addView(row);
        }

        // next holiday
        nextBox.removeAllViews();
        Calendar cur = Calendar.getInstance();
        cur.set(Calendar.HOUR_OF_DAY, 0); cur.set(Calendar.MINUTE, 0); cur.set(Calendar.SECOND, 0); cur.set(Calendar.MILLISECOND, 0);
        // look for next holiday from today across this year & 2027
        String nextName = null; Calendar nextDate = null;
        for (int k = 0; k < 500 && nextName == null; k++) {
            Calendar probe = (Calendar) cur.clone();
            probe.add(Calendar.DAY_OF_MONTH, k);
            int py = probe.get(Calendar.YEAR);
            if (py != 2026 && py != 2027) break;
            String key = String.format(Locale.US, "%02d-%02d", probe.get(Calendar.MONTH) + 1, probe.get(Calendar.DAY_OF_MONTH));
            String[][] set = country == 0 ? (py == 2026 ? BR_2026 : BR_2027) : (py == 2026 ? PT_2026 : PT_2027);
            for (String[] h : set) {
                if (h[0].equals(key)) { nextName = h[1]; nextDate = probe; break; }
            }
        }
        if (nextName != null) {
            LinearLayout p = ui.panel(0xFF132A1B, 24, 18);
            p.setLayoutParams(ui.match(14));
            p.addView(ui.tv("PRÓXIMO FERIADO", 11.5f, 0xFFA7D8B0, true));
            TextView nm = ui.tv(nextName, 21, 0xFFFFE08A, true);
            nm.setPadding(0, ui.dp(4), 0, ui.dp(2));
            p.addView(nm);
            Calendar base = Calendar.getInstance();
            base.set(Calendar.HOUR_OF_DAY, 0); base.set(Calendar.MINUTE, 0); base.set(Calendar.SECOND, 0); base.set(Calendar.MILLISECOND, 0);
            long days = Math.round((nextDate.getTimeInMillis() - base.getTimeInMillis()) / 86400000.0);
            String when = nextDate.get(Calendar.DAY_OF_MONTH) + "/" + (nextDate.get(Calendar.MONTH) + 1) + "/" + nextDate.get(Calendar.YEAR)
                    + " · " + SEM[nextDate.get(Calendar.DAY_OF_WEEK) - 1];
            p.addView(ui.tv(when + " · " + (days <= 0 ? "é hoje!" : days == 1 ? "faltam 1 dia" : "faltam " + days + " dias"), 13, 0xFFA7D8B0, false));
            nextBox.addView(p);
        }

        // list
        listBox.removeAllViews();
        String[][] set = hols();
        Calendar lc = Calendar.getInstance();
        for (String[] h : set) {
            String[] mmdd = h[0].split("-");
            int mm = Integer.parseInt(mmdd[0]) - 1, dd = Integer.parseInt(mmdd[1]);
            lc.set(year, mm, dd);
            LinearLayout r = ui.row();
            r.setPadding(0, ui.dp(9), 0, ui.dp(9));
            LinearLayout left = ui.col();
            TextView dm = ui.tv(String.format(Locale.US, "%02d/%02d", dd, mm + 1), 15, RED, true);
            left.addView(dm);
            left.addView(ui.tv(SEM[lc.get(Calendar.DAY_OF_WEEK) - 1], 11.5f, ui.muted, false));
            LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(ui.dp(54), LinearLayout.LayoutParams.WRAP_CONTENT);
            r.addView(left, lp);
            LinearLayout mid = ui.col();
            mid.addView(ui.tv(h[1], 14.5f, ui.ink, true));
            mid.addView(ui.tv("nacional".equals(h[2]) ? (country == 0 ? "Feriado nacional" : "Feriado nacional") : "Ponto facultativo", 12, "nacional".equals(h[2]) ? ui.muted : GOLD, false));
            r.addView(mid, ui.weight(1f));
            listBox.addView(r);
            View dv = new View(this);
            dv.setBackgroundColor(ui.line);
            listBox.addView(dv, new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, ui.dp(1)));
        }
    }
}