package com.example.foodorder.model;

public class MemberLevel {

    public static final String LEVEL_NORMAL = "普通会员";
    public static final String LEVEL_SILVER = "白银会员";
    public static final String LEVEL_GOLD = "黄金会员";
    public static final String LEVEL_DIAMOND = "钻石会员";
    public static final String LEVEL_BLACK = "黑金会员";

    public static final int POINTS_NORMAL = 0;
    public static final int POINTS_SILVER = 100;
    public static final int POINTS_GOLD = 300;
    public static final int POINTS_DIAMOND = 600;
    public static final int POINTS_BLACK = 1000;

    public static final String BENEFITS_NORMAL = "基础会员权益";
    public static final String BENEFITS_SILVER = "享受9.8折优惠";
    public static final String BENEFITS_GOLD = "享受9.5折优惠 + 专属优惠券";
    public static final String BENEFITS_DIAMOND = "享受9折优惠 + 专属优惠券 + 优先配送";
    public static final String BENEFITS_BLACK = "享受8.5折优惠 + VIP服务 + 生日大礼包";

    public static String getLevelByPoints(int points) {
        if (points >= POINTS_BLACK) {
            return LEVEL_BLACK;
        } else if (points >= POINTS_DIAMOND) {
            return LEVEL_DIAMOND;
        } else if (points >= POINTS_GOLD) {
            return LEVEL_GOLD;
        } else if (points >= POINTS_SILVER) {
            return LEVEL_SILVER;
        } else {
            return LEVEL_NORMAL;
        }
    }

    public static int getNextLevelPoints(int points) {
        if (points < POINTS_SILVER) {
            return POINTS_SILVER;
        } else if (points < POINTS_GOLD) {
            return POINTS_GOLD;
        } else if (points < POINTS_DIAMOND) {
            return POINTS_DIAMOND;
        } else if (points < POINTS_BLACK) {
            return POINTS_BLACK;
        } else {
            return POINTS_BLACK;
        }
    }

    public static String getNextLevelName(int points) {
        if (points < POINTS_SILVER) {
            return LEVEL_SILVER;
        } else if (points < POINTS_GOLD) {
            return LEVEL_GOLD;
        } else if (points < POINTS_DIAMOND) {
            return LEVEL_DIAMOND;
        } else if (points < POINTS_BLACK) {
            return LEVEL_BLACK;
        } else {
            return "已达最高等级";
        }
    }

    public static int getLevelColor(String level) {
        if (level == null) return 0xFF9E9E9E;
        switch (level) {
            case LEVEL_BLACK:
                return 0xFF1A1A1A;
            case LEVEL_DIAMOND:
                return 0xFF00BCD4;
            case LEVEL_GOLD:
                return 0xFFFFD700;
            case LEVEL_SILVER:
                return 0xFFC0C0C0;
            default:
                return 0xFF9E9E9E;
        }
    }

    public static String getLevelIcon(String level) {
        if (level == null) return "🌱";
        switch (level) {
            case LEVEL_BLACK:
                return "👑";
            case LEVEL_DIAMOND:
                return "💎";
            case LEVEL_GOLD:
                return "⭐";
            case LEVEL_SILVER:
                return "🌟";
            default:
                return "🌱";
        }
    }

    public static String getLevelBenefits(String level) {
        if (level == null) return BENEFITS_NORMAL;
        switch (level) {
            case LEVEL_BLACK:
                return BENEFITS_BLACK;
            case LEVEL_DIAMOND:
                return BENEFITS_DIAMOND;
            case LEVEL_GOLD:
                return BENEFITS_GOLD;
            case LEVEL_SILVER:
                return BENEFITS_SILVER;
            default:
                return BENEFITS_NORMAL;
        }
    }
}