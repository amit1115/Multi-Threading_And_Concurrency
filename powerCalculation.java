import java.math.BigInteger;
import java.util.Scanner;

// In this problem we will be calculating power of 2 numbers in a parallel
// thread then will add those to get a result
public class powerCalculation {
    public static BigInteger CalculateResult(BigInteger num1, BigInteger pow1, BigInteger num2, BigInteger pow2) throws InterruptedException
    {
        BigInteger result;
        powerCalculationThread thread1 = new powerCalculationThread(num1, pow1);
        powerCalculationThread thread2 = new powerCalculationThread(num2, pow2);

        thread1.start();
        thread2.start();

        try{
            thread1.join();
            thread2.join();
        }catch(InterruptedException e)
        {
            throw e;
        }

        result = thread1.getResult().add(thread2.getResult());
        return result;
    }

    private static class powerCalculationThread extends Thread
    {
        private BigInteger result = BigInteger.ONE;
        final private BigInteger number;
        final private BigInteger power;

        public powerCalculationThread(BigInteger number, BigInteger power)
        {
            this.number = number;
            this.power =  power;
        }

        @Override
        public void run()
        {
            for(BigInteger i = BigInteger.ZERO; i.compareTo(power) != 0; i = i.add(BigInteger.ONE))
            {
                result = result.multiply(number);
            }

        }

        public BigInteger getResult()
        {
            return result;
        }
    }
    
    public static void main(String[] args) throws InterruptedException{
        Scanner scn = new Scanner(System.in);
        BigInteger num1 = scn.nextBigInteger();
        BigInteger num2 = scn.nextBigInteger();
        BigInteger pow1 = scn.nextBigInteger();
        BigInteger pow2 = scn.nextBigInteger();

        BigInteger result = CalculateResult(num1,pow1,num2,pow2);
        System.out.println(result);
        scn.close();
    }
}
