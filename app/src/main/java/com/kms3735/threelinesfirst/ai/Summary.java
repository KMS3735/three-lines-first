package com.kms3735.threelinesfirst.ai;

import com.google.gson.annotations.SerializedName;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;

/** AI가 돌려준 세 줄 요약. 5단계에서 Room의 Notice·Todo로 옮겨 저장한다 */
public class Summary {
    @SerializedName("line1_what") public String line1What;
    @SerializedName("line2_todo") public String line2Todo;
    @SerializedName("line3_when_where") public String line3WhenWhere;
    public String warning;
    public List<String> todos;
    /** YYYY-MM-DD, 마감일이 없으면 빈 문자열 */
    public String deadline;
    /** 원 단위 금액 */
    public List<Long> amounts;
    /** 문의할 기관 전화번호. 없으면 빈 문자열 */
    public String phone;
    /** 직접 찾아가야 하는 기관 이름 (지도 검색용). 없으면 빈 문자열 */
    public String place;

    /** 형식 검사: 세 줄은 비어 있으면 안 되고, 나머지 칸도 빠지면 안 된다 */
    boolean isValid() {
        return !isBlank(line1What) && !isBlank(line2Todo) && !isBlank(line3WhenWhere)
                && warning != null && todos != null && amounts != null
                && deadline != null && (deadline.isEmpty() || isRealDate(deadline))
                && isSpaced(line1What) && isSpaced(line2Todo) && isSpaced(line3WhenWhere) && isSpaced(warning);
    }

    /**
     * 띄어쓰기가 있는 문장인지. 모델이 가끔 "어르신독감무료예방접종안내문이에요."처럼
     * 붙여 쓴 문장을 주는데, 어르신이 읽기 어려우므로 형식 오류로 보고 다시 요청한다.
     * 열 글자가 안 되는 짧은 문장("고지서예요.")은 띄어쓰기가 없어도 된다
     */
    private static boolean isSpaced(String s) {
        String t = s.trim();
        return t.length() < 10 || t.contains(" ");
    }

    /**
     * 실제로 있는 날짜인지. "2026-02-30"처럼 모양만 맞는 날짜를 저장하면
     * 목록·알림·달력이 읽다가 앱이 꺼지므로 여기서 막는다 (ISO 형식은 엄격하게 검사한다)
     */
    private static boolean isRealDate(String s) {
        try {
            LocalDate.parse(s);
            return true;
        } catch (DateTimeParseException e) {
            return false;
        }
    }

    private static boolean isBlank(String s) {
        return s == null || s.trim().isEmpty();
    }
}
