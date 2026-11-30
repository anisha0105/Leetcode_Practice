class Solution {
    enum State {
        START, SIGNED, NUMBER, END
    }
    public int myAtoi(String s) {
        State state = State.START;
        int sign = 1;
        long num = 0;
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            switch (state) {
                case START:
                    if (Character.isWhitespace(ch)) {
                        state = State.START;
                    }
                    else if (ch == '+' || ch == '-') {
                        sign = (ch == '-') ? -1 : 1;
                        state = State.SIGNED;
                    }
                    else if (ch >= '0' && ch <= '9') {
                        num = ch - '0';
                        state = State.NUMBER;
                    }
                    else {
                        state = State.END;
                    }
                    break;
                case SIGNED:
                    if (ch >= '0' && ch <= '9') {
                        num = ch - '0';
                        state = State.NUMBER;
                    }
                    else {
                        state = State.END;
                    }
                    break;
                case NUMBER:
                    if (ch >= '0' && ch <= '9') {
                        num = num * 10 + (ch - '0');
                    }
                    else {
                        state = State.END;
                    }
                    break;
                case END:
                    break;
            }
            if (state == State.END) {
                break;
            }
            if (num > (long) Integer.MAX_VALUE + (sign == -1 ? 1 : 0)) {
                return sign == 1 ? Integer.MAX_VALUE : Integer.MIN_VALUE;
            }
        }
        return (int)(sign * num);
    }
}
	