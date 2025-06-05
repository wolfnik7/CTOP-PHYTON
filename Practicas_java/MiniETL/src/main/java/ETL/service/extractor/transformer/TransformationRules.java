package ETL.service.extractor.transformer;

public class TransformationRules {

    public static final int MAX_BODY_LENGTH = 100;
    public static final int LONG_POST_THRESHOLD = 50;
    public static final String TRUNCATION_SUFFIX = "...";


    public static final int PREMIUM_MAX_USER_ID = 3;
    public static final int STANDARD_MAX_USER_ID = 7;


    public enum Category {
        PREMIUM("PREMIUM"),
        STANDARD("STANDARD"),
        BASIC("BASIC");

        private final String value;

        Category(String value) {
            this.value = value;
        }

        public String getValue() {
            return value;
        }
    }


    public static Category determineCategory(int userId) {
        if (userId <= PREMIUM_MAX_USER_ID) {
            return Category.PREMIUM;
        } else if (userId <= STANDARD_MAX_USER_ID) {
            return Category.STANDARD;
        } else {
            return Category.BASIC;
        }
    }


    public static String truncateText(String text, int maxLength) {
        if (text == null || text.length() <= maxLength) {
            return text;
        }
        return text.substring(0, maxLength) + TRUNCATION_SUFFIX;
    }


    public static boolean isLongPost(int bodyLength) {
        return bodyLength > LONG_POST_THRESHOLD;
    }
}
