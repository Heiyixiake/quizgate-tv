package app.quizgate.tv;

import android.content.Context;
import android.content.SharedPreferences;

import java.util.HashMap;
import java.util.Map;

/**
 * 中英双语字符串表（v1.8.0 新增）。
 *
 * <p>原项目所有文案都是硬编码中文。这里提供一个轻量翻译层：
 * {@code S.t("中文")} 在英文模式下返回对应英文，否则原样返回中文。
 * 语言偏好存在独立 SharedPreferences 里，杀进程/重启后仍然保留。
 *
 * <p>设计原则：
 *  - 只收录界面上真实出现的静态文案；带数字的动态文案用占位符 %s/%d 处理（见 S.f）。
 *  - 没收录的字符串一律原样返回中文，保证"英文没翻译到的地方不会变成空白"。
 *  - 题目文本不走这里：题目由 QuizBank 按语言切换题库（中文原库 / 英文 K-8 库）。
 */
public final class S {
    private S() {}

    private static final String PREF = "lang";
    private static final String KEY_EN = "en";
    private static Context appCtx;
    private static boolean en;

    /** 在 App.onCreate 里调用一次，缓存上下文与语言偏好。 */
    public static void init(Context c) {
        appCtx = c.getApplicationContext();
        SharedPreferences sp = appCtx.getSharedPreferences(PREF, Context.MODE_PRIVATE);
        en = sp.getBoolean(KEY_EN, false);
    }

    public static boolean isEn() { return en; }

    public static void setEn(boolean value) {
        en = value;
        if (appCtx != null) {
            appCtx.getSharedPreferences(PREF, Context.MODE_PRIVATE)
                    .edit().putBoolean(KEY_EN, value).commit();
        }
    }

    /** 翻译一个静态文案。未收录则原样返回。 */
    public static String t(String zh) {
        if (!en || zh == null) return zh;
        String v = MAP.get(zh);
        return v == null ? zh : v;
    }

    /** 带占位符的文案：S.f("已攒 %d 分钟", 5)。英文侧占位符数量须一致。 */
    public static String f(String zh, Object... args) {
        String pattern = t(zh);
        try {
            return String.format(java.util.Locale.US, pattern, args);
        } catch (Exception e) {
            return pattern;
        }
    }

    private static final Map<String, String> MAP = new HashMap<>();

    static {
        // ---- 应用名 / 首页 ----
        put("答题续时", "QuizGate");
        put("到点一题 · 答对续时", "One question when time is up · answer right to continue");
        put("未开始 · 待机", "Not started · Standby");
        put("待机 · 授权齐全", "Standby · All permissions granted");
        put("守护中", "Protecting");
        put("守护状态", "Guard status");
        put("守护状态：", "Guard status: ");
        put("守护服务", "Guard service");
        put("守护服务：", "Guard service: ");
        put("守护运行正常", "Guard running normally");
        put("守护已停止 · 正在恢复", "Guard stopped · Recovering");
        put("守护已恢复，请重新开始计时", "Guard restored, please restart the timer");
        put("守护恢复中…", "Restoring guard…");
        put("守护处于安全模式，先在「守护状态」里恢复", "Guard is in safe mode, restore it in Guard status first");
        put("已停止（安全模式）", "Stopped (safe mode)");
        put("守护已停止（安全模式）", "Guard stopped (safe mode)");
        put("恢复守护", "Restore guard");
        put("启动软件", "Start");
        put("停止软件", "Stop");
        put("答题方式", "Quiz mode");
        put("设置", "Settings");
        put("答题加时间", "Earn time");
        put("方向键选择 · OK 确认 · 在本页面不计时，回电视继续",
                "D-pad to select · OK to confirm · Timer paused here, resumes on TV");
        put("答题模式：答题延时 ›", "Quiz mode: Delayed answer ›");
        put("会话已结束", "Session ended");
        put("先启动软件", "Start the app first");
        put("已有会话在进行，请先结束", "A session is running, please end it first");
        put("余额不足 · 点「答题加时间」", "Not enough balance · Tap Earn time");

        // ---- 答题遮罩 ----
        put("本次观看时间到", "Watch time is up");
        put("按 1–4 或方向键选择，OK 确认　·　菜单键 = 家长",
                "Press 1-4 or use D-pad, OK to confirm · Menu = Parent");
        put("下一题  ▶", "Next question  ▶");
        put("锁屏答 1 题 · 答对 +", "Answer 1 question · Correct +");
        put("答对 +", "Correct +");
        put("答错 −", "Wrong −");
        put("题解锁", "questions to unlock");
        put("余额不足", "Not enough balance");
        put("冷却中 ", "Cooldown ");
        put("　冷却 ", "  Cooldown ");
        put("已锁定 · 等待答题", "Locked · Waiting for answer");
        put("休息中 · 到点自动恢复", "Resting · Auto-resumes when time is up");
        put("休息中，休息结束后再攒时间", "Resting, earn time after rest ends");
        put("回答正确", "Correct!");
        put("回答错误", "Incorrect");
        put("答对了", "Correct!");
        put("答错了", "Incorrect");
        put("再看 ", "Watch ");
        put("分钟", "min");
        put("分钟可看", "min of watching earned");
        put("分钟后出题", "min until question");

        // ---- 设置页 ----
        put("本次时长", "Session length");
        put("答对延长", "Correct = extend");
        put("题目年级", "Question grade");
        put("家长口令", "Parent PIN");
        put("恢复码", "Recovery code");
        put("当前版本", "Current version");
        put("语言 / Language", "Language / 语言");
        put("中文", "Chinese");
        put("English", "English");
        put("切换语言后需重启应用生效", "Restart the app to apply the language change");
        put("已设置", "Set");
        put("已保存", "Saved");
        put("未设置", "Not set");
        put("开启", "On");
        put("关闭", "Off");
        put("保存", "Save");
        put("重置", "Reset");
        put("删除", "Delete");
        put("返回", "Back");
        put("← 返回设置", "← Back to settings");
        put("← 返回首页", "← Back to home");
        put("取消", "Cancel");
        put("确认", "Confirm");

        // ---- 科目 / 年级 ----
        put("语文", "Chinese");
        put("数学", "Math");
        put("英语", "English");
        put("小学", "Primary");
        put("初中", "Middle school");
        put("一年级", "Grade 1");
        put("二年级", "Grade 2");
        put("三年级", "Grade 3");
        put("四年级", "Grade 4");
        put("五年级", "Grade 5");
        put("六年级", "Grade 6");
        put("初一", "Grade 7");
        put("初二", "Grade 8");
        put("初三", "Grade 9");
        put("1 年级", "Grade 1");
        put("2 年级", "Grade 2");
        put("3 年级", "Grade 3");
        put("4 年级", "Grade 4");
        put("5 年级", "Grade 5");
        put("6 年级", "Grade 6");

        // ---- 授权 / 自检 ----
        put("授权自检", "Permission check");
        put("授权不完整", "Permissions incomplete");
        put("授权不完整 · 见设置自检", "Permissions incomplete · See self-check in settings");
        put("授权缺失：", "Missing permissions: ");
        put("已授权", "Granted");
        put("已授予", "Granted");
        put("悬浮窗权限", "Overlay permission");
        put("悬浮窗权限：", "Overlay permission: ");
        put("仍未检测到授权", "Permission still not detected");
        put("已开启，重新检测", "Enabled, re-check");
        put("已重新检测", "Re-checked");
        put("守护服务", "Guard service");

        // ---- 通用提示 ----
        put("口令不正确", "Incorrect PIN");
        put("请先设置家长口令", "Please set a parent PIN first");
        put("先设置 6 位家长口令", "Set a 6-digit parent PIN first");
        put("家长口令（6 位）", "Parent PIN (6 digits)");
        put("再输入一次确认", "Enter again to confirm");
        put("两次不一致，请重新设置", "Mismatch, please set again");
        put("口令已设置", "PIN set");
        put("忘记口令？用恢复码重置", "Forgot PIN? Reset with recovery code");
        put("必须先设置家长口令", "A parent PIN must be set first");
        put("尝试次数过多，请 ", "Too many attempts, wait ");
        put("秒后再试", "s before retrying");
        put("当前没有进行中的会话", "No session in progress");
        put("当前没有累计积分", "No accumulated points");
        put("已开始：", "Started: ");
        put("共 ", "Total ");
        put("题", "questions");
        put("秒", "s");

        // ---- 设置项标签（refresh / applyRows 中） ----
        put("连对题数", "Streak count");
        put("连对题数：", "Streak count: ");
        put("首次解锁题数", "First unlock count");
        put("首次解锁：", "First unlock: ");
        put("之后每次题数", "Each time after");
        put("之后每次：", "Each time after: ");
        put("答对加时间", "Correct = add time");
        put("答错减时间", "Wrong = minus time");
        put("起看门槛", "Minimum to start");
        put("起看门槛：满 ", "Minimum to start: ");
        put("清空当前累计积分", "Clear accumulated points");
        put("余额跨天", "Carry over balance");
        put("余额跨天：", "Carry over balance: ");
        put("看电视时间", "TV time window");
        put("看电视时间：", "TV time: ");
        put("看多久歇多久", "Watch / rest cycle");
        put("每日重置", "Daily reset");
        put("答题暂停播放", "Pause on question");
        put("答题时暂停播放：", "Pause playback on question: ");
        put("题库管理", "Question bank");
        put("隐藏图标", "Hide app icon");
        put("运行日志", "Runtime log");
        put("恢复码已确认保存", "Recovery code saved");
        put("当前已是最新版本 ", "Already the latest version ");
        put("正在检查最新版本…", "Checking for updates…");
        put("查看 ›", "View ›");

        // ---- 状态值 ----
        put("暂停", "Pause");
        put("不暂停", "No pause");
        put("保留", "Keep");
        put("清零", "Reset to zero");
        put("未生成", "Not generated");
        put("正常", "Normal");
        put("缺失", "Missing");
        put("未知", "Unknown");
        put("默认题库", "Default bank");
        put("软件已启动", "App started");
        put("软件已停止，不再锁屏", "App stopped, no more locking");
        put("累计积分已清空", "Points cleared");
        put("恢复守护", "Restore guard");
        put("继续停用", "Keep disabled");
        put("知道了", "Got it");
        put("重新检测", "Re-check");
        put("重新检测授权", "Re-check permissions");

        // ---- 提示与说明 ----
        put(" · 已攒 ", " · earned ");
        put(" · 满 ", " · min ");
        put(" · 最新 ", " · latest ");
        put(" · 已用默认题库", " · using default bank");
        put(" 分钟", " min");
        put(" 分", " min");
        put(" 秒", " s");
        put(" 题", " questions");
        put(" 分 · 歇 ", " min · rest ");
        put(" 分钟，歇 ", " min, rest ");
        put(" 分钟，开始观看", " min, start watching");
        put("分钟后出题", " min until question");
        put(" 分钟才能开始看", " min required before watching");
        put("题解锁", " questions to unlock");
        put(" · 之后每次 +", " · then +");
        put("题", " questions");
        put("%,d 题", "%,d questions");
        put("答题方式：", "Quiz mode: ");
        put("出题：", "Questions: ");
        put("满 ", "Reach ");
        put("看 ", "Watch ");
        put("看满 ", "Watch ");
        put("攒够 ", "Earn ");
        put("连对 ", "Streak ");
        put("首次 ", "First ");
        put("每日 ", "Daily ");
        put("不休息", "No rest");
        put("（等同全天）", "(all day)");
        put("→ 进「设置 → 守护状态」", "→ Go to Settings → Guard status");
        put("结束后要晚于开始，最晚可设 24:00", "End must be after start, max 24:00");
        put("结束不能等于开始；要全天请设 00:00 – 24:00",
                "End cannot equal start; use 00:00 – 24:00 for all day");
        put("本次时长：", "Session length: ");
        put("答对延长：+ ", "Correct extends: + ");
        put("已攒 ", "Earned ");
        put("当前已攒 ", "Currently earned ");
        put("答题加时间 · 已攒 ", "Earn time · earned ");
        put("答对了，延长 ", "Correct! Extended by ");
        put("连对达标，解锁 ", "Streak reached, unlock ");
        put("正确答案是「", "Correct answer is ");

        // ---- 授权 / 安全模式说明 ----
        put("已关闭休息：只受「看电视时间」限制",
                "Rest disabled: only TV time window applies");
        put("已开启：启动软件后图标隐藏，之后从通知栏进入",
                "Enabled: icon hides after start, reopen from notification");
        put("已授权，可以开始计时", "Authorized, you can start the timer");
        put("检测到已授权", "Permission detected");
        put("已隐藏桌面图标：请从通知栏进入本软件",
                "Icon hidden: open this app from the notification bar");
        put("当前桌面未允许隐藏图标；守护照常运行",
                "Launcher does not allow hiding icon; guard still running");
        put("通知使用权未开，图标暂不隐藏；先去「守护状态」补授权",
                "Notification access off, icon not hidden; grant it in Guard status");
        put("还缺悬浮窗权限：没有它到点出不来题",
                "Overlay permission missing: without it questions cannot appear");
        put("这台电视没有通知使用权页面，请按面板上的 adb 命令开启",
                "This TV has no notification-access page; use the adb command shown");
        put("怎么开启「显示在其他应用上层」", "How to enable \"Draw over other apps\"");
        put("上次守护被系统终止了", "Guard was stopped by the system");
        put("⚠ 检测到曾被卸载 ", "⚠ Uninstall detected ");
        put("不答题 · 只保留看电视时间与休息规则",
                "No quiz · keeps TV time and rest rules only");
        put("只有「答题积累」方式可以答题加时间",
                "Only Earn-time mode supports answering for more time");
        put("解除安全模式（需要家长口令）", "Exit safe mode (parent PIN required)");
        put("只读页面，不会改设置。反馈问题时拍照发来即可。",
                "Read-only page, no settings changed. Send a photo when reporting issues.");
        put("在电脑上抓完整日志：", "Capture full log on a PC:");
        put(" → 进「设置 → 守护状态」", " → Go to Settings → Guard status");
        put(" 分钟后出题", " min until question");
        put(" 重置", " Reset");
        put(" 题 · 之后每次 +", " questions · then +");
        put(" 题解锁", " questions to unlock");
        put("口令已重设，恢复码已换新，请重新拍照", "PIN reset and recovery code renewed, please take a new photo");
        put("当前不在看电视时间，先去设置里改「看电视时间」",
                "Outside TV time window, change it in Settings first");
        put("暂无数据", "No data");
        put("隐藏图标已关闭：桌面图标保持显示", "Hide icon off: launcher icon stays visible");
    }

    private static void put(String zh, String en) { MAP.put(zh, en); }
}
