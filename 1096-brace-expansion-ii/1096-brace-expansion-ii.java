import java.util.*;
class Solution {
    private int i = 0;
    private String expr;
    public List<String> braceExpansionII(String expression) {
        this.expr = expression;
        this.i = 0;
        Set<String> result = parseExpr();
        List<String> sortedList = new ArrayList<>(result);
        Collections.sort(sortedList);
        return sortedList;
    }
    private Set<String> parseExpr() {
        Set<String> res = new HashSet<>();
        while (i < expr.length()) {
            res.addAll(parseTerm());
            if (i < expr.length() && expr.charAt(i) == ',') {
                i++; 
            } else {
                break;
            }
        }
        return res;
    }
    private Set<String> parseTerm() {
        Set<String> res = new HashSet<>();
        res.add(""); 
        while (i < expr.length() && expr.charAt(i) != ',' && expr.charAt(i) != '}') {
            Set<String> factorRes = parseFactor();
            Set<String> nextRes = new HashSet<>();
            for (String a : res) {
                for (String b : factorRes) {
                    nextRes.add(a + b);
                }
            }
            res = nextRes;
        }
        return res;
    }
    private Set<String> parseFactor() {
        if (expr.charAt(i) == '{') {
            i++; 
            Set<String> res = parseExpr();
            i++; 
            return res;
        } else {
            char c = expr.charAt(i++);
            Set<String> res = new HashSet<>();
            res.add(String.valueOf(c));
            return res;
        }
    }
}