}else{      
                stack.push(s.charAt(i));                
                while(!stack.isEmpty()){
                StringBuilder innerWord =  new StringBuilder();              
                    innerWord.append(stack.pop());
                }
                if(!stack.isEmpty()){
                    if(stack.peek() == '['){
                        break;
                    }
                    for(int x = 0; x < count; x++){
                        for(int y = createdWord.length()-1; y >= 0 ; y--){
                            stack.push(createdWord.charAt(y));
                        }
                    String createdWord = innerWord.toString();
                    while(!stack.isEmpty() && (stack.peek() >= '0' && stack.peek() <= '9')){                        
                        digit.append(peekChar);                        
                    }
                    StringBuilder digit =  new StringBuilder();              
                    if(digit.length() != 0){
                        count = Integer.parseInt(digit.reverse().toString());
                    }
                    int count = 0;
            if(s.charAt(i) != ']'){                
        for(int i = 0; i < s.length(); i++){
        StringBuilder output =  new StringBuilder();
                        char peekChar = stack.pop();
        Deque<Character> stack = new ArrayDeque<>();
    public String decodeString(String s) {
class Solution {
                stack.pop();
                        if(stack.peek() == '['){
                            break;
                        }
                    }
                }
            }