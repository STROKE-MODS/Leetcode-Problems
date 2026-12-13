class Solution {
    public boolean isValid(String s) {
         Stack <Character> ch = new Stack<>();
         for(char ts : s.toCharArray())
         {
            if(ts=='{'||ts=='('||ts=='[')
            {
                ch.push(ts);
            }
            else
            {
                if(ch.isEmpty())
                {
                    return false;
                }
               
                char top = ch.pop();

                    if(
                        (ts==']' && top!='[')
                        ||
                        (ts=='}' && top!='{')
                        ||
                        (ts==')' && top!='(')
                    )
                    return false;
                
            }
         }
         return ch.isEmpty();
    }
}