package com.magpie.android;

import android.app.Activity;
import android.app.Dialog;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

/**
 * 「自定义顶栏」——长按左上角喜鹊图标打开。
 *
 * <p>用户可以自己勾选顶栏上显示哪些胶囊：网关地址 / 插件 / 局域网 / 控制后台，
 * 以及「精简网关」（把 127.0.0.1:3425 显示成「网关」两个字）。
 *
 * <p>选完立即重建界面生效。
 */
final class TopBarSheet {

    private TopBarSheet() {
    }

    static void show(final Activity act, final Ui ui) {
        SheetPanel.show(act, ui, "自定义顶栏",
                "长按左上角的喜鹊图标随时回到这里。勾选要显示的项，选完立刻生效。",
                new SheetPanel.Body() {
                    @Override
                    public void build(LinearLayout list, final Dialog dlg) {
                        list.addView(ui.groupTitle(R.drawable.ic_layout_dashboard, "显示项目"));

                        addToggle(act, ui, list, dlg, "网关地址",
                                "显示 127.0.0.1:3425", Prefs.TOP_ADDR);
                        addToggle(act, ui, list, dlg, "插件",
                                "打开 magpie 插件页", Prefs.TOP_PLUGIN);
                        addToggle(act, ui, list, dlg, "局域网",
                                "局域网 / 本机 切换", Prefs.TOP_LAN);
                        addToggle(act, ui, list, dlg, "控制后台",
                                "打开完整网页控制台", Prefs.TOP_CONSOLE);

                        list.addView(ui.groupTitle(R.drawable.ic_file_text, "地址样式"));
                        addToggle(act, ui, list, dlg, "精简网关",
                                "把地址显示成「网关」两个字", Prefs.TOP_COMPACT);

                        TextView reset = ui.pill("恢复默认（地址 + 插件 + 局域网）",
                                M3.SURFACE_CONTAINER_HIGH, M3.ON_SURFACE);
                        reset.setGravity(android.view.Gravity.CENTER);
                        reset.setPadding(ui.dp(14), ui.dp(10), ui.dp(14), ui.dp(10));
                        reset.setLayoutParams(ui.matchWrap(16));
                        reset.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public void onClick(View v) {
                                Prefs.setTopbarMask(act,
                                        Prefs.TOP_ADDR | Prefs.TOP_PLUGIN | Prefs.TOP_LAN);
                                dlg.dismiss();
                                ThemeSwitch.recreate(act);
                            }
                        });
                        list.addView(reset);
                    }
                });
    }

    private static void addToggle(final Activity act, final Ui ui, LinearLayout list,
                                  final Dialog dlg, String name, String desc, final int bit) {
        boolean on = Prefs.topbarOn(act, bit);
        LinearLayout row = ui.row();
        row.setLayoutParams(ui.matchWrap(10));
        row.setPadding(ui.dp(4), ui.dp(6), ui.dp(4), ui.dp(6));

        LinearLayout texts = ui.column();
        texts.setLayoutParams(new LinearLayout.LayoutParams(
                0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f));
        texts.addView(ui.text(name, 13.5f, M3.ON_SURFACE, true));
        TextView d = ui.text(desc, 11, M3.ON_SURFACE_VARIANT, false);
        d.setLayoutParams(ui.matchWrap(2));
        texts.addView(d);
        row.addView(texts);

        final TextView chip = ui.pill(on ? "显示" : "隐藏",
                on ? M3.PRIMARY_CONTAINER : M3.SURFACE_CONTAINER_HIGH,
                on ? M3.ON_PRIMARY_CONTAINER : M3.ON_SURFACE_VARIANT);
        chip.setGravity(android.view.Gravity.CENTER);
        chip.setPadding(ui.dp(14), ui.dp(7), ui.dp(14), ui.dp(7));
        chip.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Prefs.toggleTopbar(act, bit);
                dlg.dismiss();
                ThemeSwitch.recreate(act);
            }
        });
        row.addView(chip);
        list.addView(row);
    }
}
