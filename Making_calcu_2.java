
package making_calcu_2;


import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;


public class Making_calcu_2 extends Application {
    double firstnumber = 0;
    String operator = "";

    @Override
    public void start(Stage primaryStage) {

        
        TextField display = new TextField();
        display.setEditable(false);

       
        Button btn0 = new Button("0");
        Button btn1 = new Button("1");
        Button btn2 = new Button("2");
        Button btn3 = new Button("3");
        Button btn4 = new Button("4");
        Button btn5 = new Button("5");
        Button btn6 = new Button("6");
        Button btn7 = new Button("7");
        Button btn8 = new Button("8");
        Button btn9 = new Button("9");

        Button btnAdd = new Button("+");
        Button btnSub = new Button("-");
        Button btnMul = new Button("*");
        Button btnDiv = new Button("/");

        Button btnEqual = new Button("=");
        Button btnClear = new Button("C");

       
        HBox row1 = new HBox(10, btn7, btn8, btn9, btnDiv);

        
        
        HBox row2 = new HBox(10, btn4, btn5, btn6, btnMul);

        
        HBox row3 = new HBox(10, btn1, btn2, btn3, btnSub);

        
       
        HBox row4 = new HBox(10, btn0, btnClear, btnEqual, btnAdd);

       
        
        
        VBox root = new VBox(10, display, row1, row2, row3, row4);

      
        btn0.setOnAction(e -> display.setText(display.getText() + "0"));
        btn1.setOnAction(e -> display.setText(display.getText() + "1"));
        btn2.setOnAction(e -> display.setText(display.getText() + "2"));
        btn3.setOnAction(e -> display.setText(display.getText() + "3"));
        btn4.setOnAction(e -> display.setText(display.getText() + "4"));
        btn5.setOnAction(e -> display.setText(display.getText() + "5"));
        btn6.setOnAction(e -> display.setText(display.getText() + "6"));
        btn7.setOnAction(e -> display.setText(display.getText() + "7"));
        btn8.setOnAction(e -> display.setText(display.getText() + "8"));
        btn9.setOnAction(e -> display.setText(display.getText() + "9"));

        
        btnAdd.setOnAction(e -> {
            firstnumber = Double.parseDouble(display.getText());
            operator = "+";
            display.clear();
        });

        
        
        btnSub.setOnAction(e -> {
            firstnumber = Double.parseDouble(display.getText());
            operator = "-";
            display.clear();
        });

     
        btnMul.setOnAction(e -> {
            firstnumber = Double.parseDouble(display.getText());
            operator = "*";
            display.clear();
        });

        
        
        
        btnDiv.setOnAction(e -> {
            firstnumber = Double.parseDouble(display.getText());
            operator = "/";
            display.clear();
        });

        
        
       
        btnEqual.setOnAction(e -> {

            double secondnumber = Double.parseDouble(display.getText());
            double result = 0;

            if (operator.equals("+")) {
                result = firstnumber + secondnumber;
            }

            else if (operator.equals("-")) {
                result = firstnumber - secondnumber;
            }

            else if (operator.equals("*")) {
                result = firstnumber * secondnumber;
            }

            else if (operator.equals("/")) {
                  result = firstnumber / secondnumber;
            }

            display.setText(String.valueOf(result));
        });

        
        btnClear.setOnAction(e -> {
            display.clear();
            firstnumber = 0;
            operator = "";
        });

       
        Scene scene = new Scene(root, 300, 250);

        primaryStage.setTitle("Calculator");
        primaryStage.setScene(scene);
        primaryStage.show();
    
    }

   
    public static void main(String[] args) {
        launch(args);
    }
    
}
