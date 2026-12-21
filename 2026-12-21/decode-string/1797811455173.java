innerWord.append(stack.pop());
            }
            for(int x = 0; x < count; x++){
                for(int y = 0; y < innerWord.length() ; y++){
                    stack.push(innerWord.charAt(y));
            while(!stack.isEmpty() && (stack.peek() >= '0' && stack.peek() <= '9')){                        
                digit.append(stack.pop());                        
            
            int count = Integer.parseInt(digit.reverse().toString());                            
            stack.pop();
                }
            }            
            while(stack.peek() != '['){                    
            StringBuilder innerWord =  new StringBuilder();              
            }
                stack.push(s.charAt(i));                
            if(s.charAt(i) != ']'){                
        for(int i = 0; i < s.length(); i++){
        Deque<Character> stack = new ArrayDeque<>();        
    public String decodeString(String s) {
class Solution {
                continue;
        }
            innerWord.reverse();        
            StringBuilder digit =  new StringBuilder();              
        while(!stack.isEmpty()){
            output.append(stack.pop());
        }
        return output.reverse().toString();
            }
    }
        StringBuilder output =  new StringBuilder();
}