import java.io.*;
import java.math.*;
import java.security.*;
import java.text.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.util.regex.*;
import java.util.stream.*;
import static java.util.stream.Collectors.joining;
import static java.util.stream.Collectors.toList;



class Result {

    
    public static int maxDistinctSubstringLengthInSessions(String sessionString) {
   if(sessionString == null || sessionString.length() == 0)
        return 0;
    int maxLen = 0;
    int left = 0;
    Set<Character> set = new HashSet<>();
    for(int right = 0; right < sessionString.length(); right++){

        char c = sessionString.charAt(right);
        if(c == '*'){
            set.clear();
            left = right + 1;
            continue;
        }
        while(set.contains(c)){
            set.remove(sessionString.charAt(left));
            left++;
        }
        set.add(c);
        maxLen = Math.max(maxLen, right - left + 1);
    }
    return maxLen;
    }
}

public class Solution {
    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));

        String sessionString = bufferedReader.readLine();

        int result = Result.maxDistinctSubstringLengthInSessions(sessionString);

        System.out.println(result);

        bufferedReader.close();
    }
}
