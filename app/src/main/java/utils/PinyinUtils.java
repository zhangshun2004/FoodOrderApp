package com.example.foodorder.utils;

import net.sourceforge.pinyin4j.PinyinHelper;
import net.sourceforge.pinyin4j.format.HanyuPinyinCaseType;
import net.sourceforge.pinyin4j.format.HanyuPinyinOutputFormat;
import net.sourceforge.pinyin4j.format.HanyuPinyinToneType;
import net.sourceforge.pinyin4j.format.exception.BadHanyuPinyinOutputFormatCombination;
import java.util.ArrayList;
import java.util.List;

public class PinyinUtils {

    private static HanyuPinyinOutputFormat format;

    static {
        format = new HanyuPinyinOutputFormat();
        format.setCaseType(HanyuPinyinCaseType.LOWERCASE);
        format.setToneType(HanyuPinyinToneType.WITHOUT_TONE);
    }

    /**
     * 判断字符是否为中文
     */
    public static boolean isChinese(char c) {
        return String.valueOf(c).matches("[\\u4e00-\\u9fa5]");
    }

    /**
     * 获取中文的拼音（全拼）
     */
    public static String getPinyin(String chinese) {
        if (chinese == null || chinese.isEmpty()) {
            return "";
        }
        StringBuilder pinyin = new StringBuilder();
        for (char c : chinese.toCharArray()) {
            if (isChinese(c)) {
                try {
                    String[] pinyins = PinyinHelper.toHanyuPinyinStringArray(c, format);
                    if (pinyins != null && pinyins.length > 0) {
                        pinyin.append(pinyins[0]);
                    } else {
                        pinyin.append(c);
                    }
                } catch (BadHanyuPinyinOutputFormatCombination e) {
                    pinyin.append(c);
                }
            } else {
                pinyin.append(c);
            }
        }
        return pinyin.toString().toLowerCase();
    }

    /**
     * 获取中文的首字母缩写
     */
    public static String getPinyinInitials(String chinese) {
        if (chinese == null || chinese.isEmpty()) {
            return "";
        }
        StringBuilder initials = new StringBuilder();
        for (char c : chinese.toCharArray()) {
            if (isChinese(c)) {
                try {
                    String[] pinyins = PinyinHelper.toHanyuPinyinStringArray(c, format);
                    if (pinyins != null && pinyins.length > 0 && pinyins[0].length() > 0) {
                        initials.append(pinyins[0].charAt(0));
                    } else {
                        initials.append(c);
                    }
                } catch (BadHanyuPinyinOutputFormatCombination e) {
                    initials.append(c);
                }
            } else {
                initials.append(c);
            }
        }
        return initials.toString().toLowerCase();
    }

    /**
     * 获取全拼和首字母组合（用于搜索）
     */
    public static String getPinyinFull(String chinese) {
        if (chinese == null || chinese.isEmpty()) {
            return "";
        }
        return getPinyin(chinese) + " " + getPinyinInitials(chinese);
    }

    /**
     * 检查是否匹配拼音搜索
     */
    public static boolean matchPinyin(String keyword, String target) {
        if (keyword == null || target == null) {
            return false;
        }

        String kw = keyword.toLowerCase().trim();
        if (kw.isEmpty()) {
            return true;
        }

        // 1. 直接匹配中文
        if (target.contains(kw)) {
            return true;
        }

        // 2. 全拼匹配
        String fullPinyin = getPinyin(target);
        if (fullPinyin.contains(kw)) {
            return true;
        }

        // 3. 首字母匹配
        String initials = getPinyinInitials(target);
        if (initials.contains(kw)) {
            return true;
        }

        // 4. 全拼 + 首字母组合匹配（如 "niuroujr" 匹配 "牛肉"）
        String full = fullPinyin + " " + initials;
        if (full.contains(kw)) {
            return true;
        }

        // 5. 首字母序列匹配（如 "jr" 匹配 "鸡肉"）
        if (kw.length() <= initials.length()) {
            int kwIndex = 0;
            for (int i = 0; i < initials.length() && kwIndex < kw.length(); i++) {
                if (initials.charAt(i) == kw.charAt(kwIndex)) {
                    kwIndex++;
                }
            }
            if (kwIndex == kw.length()) {
                return true;
            }
        }

        return false;
    }

    /**
     * 根据关键词过滤列表（支持拼音搜索）
     */
    public static <T> List<T> filterByPinyin(List<T> list, String keyword,
                                             PinyinFilter<T> filter) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return new ArrayList<>(list);
        }

        List<T> results = new ArrayList<>();
        String kw = keyword.trim().toLowerCase();

        for (T item : list) {
            String target = filter.getSearchTarget(item);
            if (target == null || target.isEmpty()) continue;

            if (matchPinyin(kw, target)) {
                results.add(item);
            }
        }
        return results;
    }

    public interface PinyinFilter<T> {
        String getSearchTarget(T item);
    }
}