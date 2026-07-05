package analyzers;

enum Label {
    SPAM, NEGATIVE_TEXT, TOO_LONG, OK
}

interface TextAnalyzer {
    Label processText(String text);

    static Label[] analyzeText(TextAnalyzer[] analyzers, String text) {
        Label[] results = new Label[analyzers.length];
        for (int i = 0; i < analyzers.length; i++) {
            results[i] = analyzers[i].processText(text);
        }
        return results;
    }
}

class SpamAnalyzer implements TextAnalyzer {
    private String[] keywords;

    public SpamAnalyzer(String[] keywords) {
        this.keywords = keywords;
    }

    @Override
    public Label processText(String text) {
        for (int i = 0; i < keywords.length; i++) {
            if (text.contains(keywords[i])) {
                return Label.SPAM;
            }
        }
        return Label.OK;
    }
}

class NegativeTextAnalyzer implements TextAnalyzer {

    @Override
    public Label processText(String text) {
        if (text.contains(":(")) {
            return Label.NEGATIVE_TEXT;
        } else {
            return Label.OK;
        }
    }
}

class TooLongTextAnalyzer implements TextAnalyzer {
    int maxLength;

    public TooLongTextAnalyzer(int maxLength) {
        this.maxLength = maxLength;
    }

    @Override
    public Label processText(String text) {
        if (text.length() > maxLength) {
            return Label.TOO_LONG;
        } else {
            return Label.OK;
        }
    }
}

