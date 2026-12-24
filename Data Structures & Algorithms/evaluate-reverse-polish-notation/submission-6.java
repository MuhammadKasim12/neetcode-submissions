class Solution {
    public int evalRPN(String[] tokens) {
        // TODO: implement
        Stack<Integer> stack = new Stack<>();
        Set<Character> characters = Set.of('+', '-', '/', '*');
        for (String  s:tokens){
            if (s.length() == 1 && characters.contains(s.charAt(0))) {                int num2 =stack.pop();
                int num1 =stack.pop();
                switch (s){
                    case "+":
                        stack.push(num1+num2);
                        break;
                    case "-":
                        stack.push(num1-num2);
                        break;
                    case "/":
                        stack.push(num1/num2);
                        break;
                    case "*":
                        stack.push(num1*num2);
                        break;
                }
            }
            else{
                stack.push(Integer.parseInt(s));
            }
        }
        return stack.pop();
    }
}
