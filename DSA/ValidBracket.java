import java.util.*;

public class ValidBracket {
    public static void main(String[] args) {
        System.out.println(isValidBrackets("({[]})[]"));
    }

    public static boolean isValidBrackets(String input){
        Map<Character, Character> brackets = new HashMap<>();
        Deque<Character> stack = new ArrayDeque<>();
        brackets.put('(',')');
        brackets.put('[',']');
        brackets.put('{','}');

        for(char c: input.toCharArray()){
            if(c == '(' || c == '[' || c == '{'){
                stack.push(c);
            }else{
                if(stack.isEmpty()) return false;
                char top = stack.peek();
                if(!(brackets.get(top) == c)) return false;
                stack.pop();
            }
        }
        return stack.isEmpty();
    }
}
