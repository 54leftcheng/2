
public class IsLeapYear {
    
    public boolean determine(int year) {
        // 1. 能被 400 整除的一定是閏年
        if (year % 400 == 0) {
            return true;
        }
        
        // 2. 能被 100 整除但不能被 400 整除的，不是閏年
        if (year % 100 == 0) {
            return false;
        }
        
        // 3. 能被 4 整除的，是閏年
        if (year % 4 == 0) {
            return true;
        }
        
        // 4. 其他情況都是平年
        return false;
    }
}