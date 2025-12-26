package Page;

public class Password_checker {
    public static boolean passwordChecker(String password){
        boolean hasUpper = false;
        boolean hasLower = false;
        boolean hasDigit = false;
        boolean hasSpecial = false;
        
        for(char c : password.toCharArray()){
            if(Character.isUpperCase(c))
                hasUpper = true;
            else if(Character.isLowerCase(c))
                hasLower = true;
            else if(Character.isDigit(c))
                hasDigit = true;
            else if(!Character.isLetterOrDigit(c))
                hasSpecial = true;
        }
        return hasUpper && hasLower && hasDigit && hasSpecial;
    }
}
