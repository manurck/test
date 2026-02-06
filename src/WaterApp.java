import java.awt.*;
import java.awt.event.*; // ต้องเพิ่มตัวนี้เพื่อดักจับการกดปุ่ม
import javax.swing.*;
public class WaterApp extends JFrame implements ActionListener{
   private JLabel labelQuestion;
   private JLabel labelWeight;
   private JTextField fieldWeight;
   private JButton buttonTellMe;
   public WaterApp() {
       super("Water Calculator");
       initComponent(); // <--- สำคัญมาก: ต้องเรียกใช้เพื่อให้ UI ปรากฏ
       setSize(250, 200); // ปรับขนาดเพิ่มนิดนึงให้ไม่แน่นเกินไป
       setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
       setLocationRelativeTo(null); // ทำให้หน้าต่างเด้งขึ้นมากลางจอ
   }
   private void initComponent() {
       //กำหนด
       labelQuestion = new JLabel("How much water should I drink?");
       labelWeight = new JLabel("My weight (kg):");
       fieldWeight = new JTextField(1);
       buttonTellMe = new JButton("Tell me");
       setLayout(new FlowLayout());
       //เรียกใช้
       add(labelQuestion);
       add(labelWeight);
       add(fieldWeight);
       add(buttonTellMe);
       buttonTellMe.addActionListener(this);
   }

   @Override
   public void actionPerformed(ActionEvent e ){
       String message = "Buddy, yoou should drink %.1f L" + "of water a day";
       float weight = Float.parseFloat(fieldWeight.getText());
       float waterAmount = calcWaterAmount((weight));
       message = String.format(message, waterAmount);
       JOptionPane.showMessageDialog(this, message);
   }
   private  float calcWaterAmount(float weight){
    return (weight / 10f) * 0.4f;
   }
}