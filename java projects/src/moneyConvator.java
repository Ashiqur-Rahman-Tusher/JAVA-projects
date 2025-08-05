import javax.swing.JOptionPane;
public class moneyConvator {
    public static void main (String[] args){

        String exchangerate = JOptionPane.showInputDialog(null,"enter the exchange rate","Exchanger value",JOptionPane.QUESTION_MESSAGE);
        double exchangeRate = Double.parseDouble(exchangerate);

        String options = JOptionPane.showInputDialog(null,"enter 0 for convert USD \n"
                +"enter 1 for convert BDT","Options",JOptionPane.QUESTION_MESSAGE);
        int cheak = Integer.parseInt(options);

        /*if (cheak!=0 || cheak!=1){
            JOptionPane.showMessageDialog(null,"INvalid input please enter 0 or 1","ValidationCheak",
                    JOptionPane.INFORMATION_MESSAGE);
        }*/

        if (cheak==0){
            String input0 = JOptionPane.showInputDialog(null,"enter your taka","Amount",JOptionPane.QUESTION_MESSAGE);
            double taka = Double.parseDouble(input0);
            double bdt = taka * exchangeRate;
            JOptionPane.showMessageDialog(null,String.format("%.2f USD",bdt),"YOUR MONEY",JOptionPane.INFORMATION_MESSAGE);
        }
        else if (cheak == 1) {
            String input1 = JOptionPane.showInputDialog(null,"enter your dollars","Amount",JOptionPane.QUESTION_MESSAGE);
            double dollars = Double.parseDouble(input1);
            double usd = dollars * exchangeRate;
            JOptionPane.showMessageDialog(null,String.format("%.2f BDT",usd
            ),"YOUR MONEY",JOptionPane.INFORMATION_MESSAGE);
        }

    }
}