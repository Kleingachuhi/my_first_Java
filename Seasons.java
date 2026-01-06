public class Seasons {
    public static void main(String[] args) {
        YearRange myFirstRange = new YearRange(1314, 2014);
        myFirstRange.setRangeType(1);

        YearRange mySecondRange = new YearRange(1100, 3150);
        mySecondRange.setRangeType(2);

        YearRange myThirdRange = new YearRange(1500, 1890);
        myThirdRange.setRangeType(3);

        System.out.println("A list of all the years that are divisible by " + 
            myFirstRange.getFirstDivisor() + " and " + 
            myFirstRange.getSecondDivisor());
        myFirstRange.printYears();

        System.out.println("List of all the leap years between " + 
            mySecondRange.getFirstYear() + " and " + 
            mySecondRange.getSecondYear());
        mySecondRange.printYears();

        System.out.println("List of all the Olympic years between " + 
            myThirdRange.getFirstYear() + " and " + 
            myThirdRange.getSecondYear() + 
            " that are divisible by " + myThirdRange.getFirstDivisor());
        myThirdRange.printYears();
    }
}

class YearRange {

    private int rangeStart;
    private int rangeEnd;
    private int rangeType;
    private int firstDivisor;
    private int secondDivisor;

    public YearRange(int start, int end) {
        this.rangeStart = start;
        this.rangeEnd = end;
    }

    public void setRangeType(int type) {
        this.rangeType = type;
        
        switch (type) {
            case 1:
                this.firstDivisor = 14;
                this.secondDivisor = 20;
                break;
            case 2:
                this.firstDivisor = 4; 
                this.secondDivisor = 400;
                break;
            case 3:
                this.firstDivisor = 3; 
                this.secondDivisor = 4; 
                break;
            default:
                System.out.println("That is an invalid Range Type");
        }
    }

    public int getFirstDivisor() {
        return this.firstDivisor;
    }

    public int getSecondDivisor() {
        return this.secondDivisor;
    }

    public int getFirstYear() {
        return this.rangeStart;
    }

    public int getSecondYear() {
        return this.rangeEnd;
    }

    public void printYears() {
        for (int year = rangeStart; year <= rangeEnd; year++) {
            
            if (rangeType == 1) {
                if (year % firstDivisor == 0 && year % secondDivisor == 0) {
                    System.out.print(year + "\n ");
                }
            }
            else if (rangeType == 2) {
                if (isLeapYear(year)) {
                    System.out.print(year + " \n");
                }
            }
            else if (rangeType == 3) {
                if (year % secondDivisor == 0 && year % firstDivisor == 0) {
                    System.out.print(year + " \n");
                }
            }
        }
        System.out.println();
    }

    private boolean isLeapYear(int year) {
        if (year % 4 != 0) {
            return false;
        } else if (year % 400 == 0) {
            return true;
        } else if (year % 100 == 0) {
            return false;
        } else {
            return true;
        }
    }
}