import javax.swing.JOptionPane;
public class Voorbeeld1 {
    private int[] lijstGetallen = new int[5];
    public Voorbeeld1() {

        int i =0;
        while (i < 5) {
            try {
                lijstGetallen[i] = Integer.parseInt(JOptionPane.showInputDialog("Geef getal"));
                i++;
            }
            catch (NumberFormatException e){
                JOptionPane.showMessageDialog(null, "Je moet een getal ingeven");
            }
        }
    }

    public void drukAf() {
        for (int i = 0; i < 5; i++) {
            System.out.println(lijstGetallen[i]);
        }
    }
}
