package oopbasics;

public class NumberUtilsTask {
    public static void main(String[] args) {
        Integer s=120;
        System.out.println(NumberUtils.isInCacheRange(s));
        Integer a=100;
        Integer b=100;
        NumberUtils.compareWrappers(a,b);
        System.out.println("task");
    }
}
