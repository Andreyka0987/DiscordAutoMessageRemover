package org.example;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class MainModule extends JFrame implements ActionListener, KeyListener {
    JButton startButton = new JButton();
    JButton stopButton = new JButton();
    JRadioButton testModeRadio = new JRadioButton();

    int startRed = 157;
    int startGreen = 255;
    int startBlue = 150;
    Color colorStart = new Color(startRed,startGreen,startBlue);

    int stopRed = 255;
    int stopGreen = 138;
    int stopBlue = 161;
    Color colorStop = new Color(stopRed,stopGreen,stopBlue);

    public MainModule(){

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setBounds(100,100,300,150);
        setFocusable(true);
        setLayout(null);
        setResizable(false);
        setVisible(true);
        addKeyListener(this);

        startButton.setText("S");
        startButton.setBounds(this.getX()/2-8,this.getY()/2,50,25);
        startButton.setBackground(colorStart);
        startButton.setBorderPainted(true);
        startButton.addActionListener(this);
        add(startButton);

        stopButton.setText("St");
        stopButton.setBounds(this.getX()/2-8,this.getY()/2-30,50,25);
        stopButton.setBackground(colorStop);
        stopButton.setBorderPainted(true);
        stopButton.addActionListener(this);
        add(stopButton);

        testModeRadio.setBounds(200,this.getY()/2-30,100,50);
        testModeRadio.setText("TestMode");
        add(testModeRadio);



    }


    boolean isEntered = false;
    @Override
    public void actionPerformed(ActionEvent e) {



        if (e.getActionCommand().equals("S")){
                if (!isEntered){
                    try {
                        Thread.sleep(5000);
//                        Point a = MouseInfo.getPointerInfo().getLocation();
//                        System.out.println("X: "+a.x+"\n"+"Y: "+a.y+"\n");

                        isEntered = true;
                        int i = 0;
                        while (isEntered){
                            removeMessage();
                        }

                    } catch (InterruptedException ex) {
                        throw new RuntimeException(ex);
                    }
                }


        }
        if (e.getActionCommand().equals("St")){
            isEntered = false;

        }





    }

    // To simulate mouse click have to use press and after that release func

    public void removeMessage(){

        try {

            Robot robot = new Robot();


            if (testModeRadio.isSelected()){
                aimToMessagesAndDelete();
            }
            else{
                robot.mouseMove(1876,217);
                robot.mousePress(InputEvent.BUTTON3_MASK);
                robot.mouseRelease(InputEvent.BUTTON3_MASK);
                robot.mouseMove(1811,307);
                robot.mousePress(InputEvent.BUTTON1_MASK);
                robot.mouseRelease(InputEvent.BUTTON1_MASK);
                Thread.sleep(100);

                for (int i =0;i<250;i++) {
                    robot.mouseMove(1067, 628+i);
                    robot.mousePress(InputEvent.BUTTON1_MASK);
                    //    Thread.sleep(1);
                    robot.mouseRelease(InputEvent.BUTTON1_MASK);
                }
                Thread.sleep(500);
            }



            //sort
            robot.mouseMove(1871,100);


            robot.mousePress(InputEvent.BUTTON1_MASK);
            robot.mouseRelease(InputEvent.BUTTON1_MASK);
            Thread.sleep(100);


            // oldest
            robot.mouseMove(1802,191);

            robot.mousePress(InputEvent.BUTTON1_MASK);
            robot.mouseRelease(InputEvent.BUTTON1_MASK);
            Thread.sleep(1000);


            if (testModeRadio.isSelected()){
                aimToMessagesAndDelete();
            }
            else{
                robot.mouseMove(1876,217);
                robot.mousePress(InputEvent.BUTTON3_MASK);
                robot.mouseRelease(InputEvent.BUTTON3_MASK);
                robot.mouseMove(1811,307);
                robot.mousePress(InputEvent.BUTTON1_MASK);
                robot.mouseRelease(InputEvent.BUTTON1_MASK);
                Thread.sleep(100);

                for (int i =0;i<250;i++) {
                    robot.mouseMove(1067, 628+i);
                    robot.mousePress(InputEvent.BUTTON1_MASK);
                    //    Thread.sleep(1);
                    robot.mouseRelease(InputEvent.BUTTON1_MASK);
                }
                Thread.sleep(500);
            }

            //sort
            robot.mouseMove(1871,100);


            robot.mousePress(InputEvent.BUTTON1_MASK);
            robot.mouseRelease(InputEvent.BUTTON1_MASK);
            Thread.sleep(100);

            // newest
            robot.mouseMove(1841,153);


            robot.mousePress(InputEvent.BUTTON1_MASK);
            robot.mouseRelease(InputEvent.BUTTON1_MASK);
            Thread.sleep(1000);



            /*

            new delete buttons

            1.

            X: 1876
            Y: 217

            2.

            X: 1811
            Y: 307



        X: 1672
        Y: 189

        X: 1871
        Y: 100

        X: 1841
        Y: 153

        X: 1872
        Y: 102

        X: 1802
        Y: 191

        X: 1791
        Y: 190

        delete first
        X: 1730
        Y: 291

        delete second
        X: 1067
        Y: 628

            */


        } catch (AWTException | InterruptedException e) {
            throw new RuntimeException(e);
        }


    }


    public void aimToMessagesAndDelete(){


            try {
                Robot robot = new Robot();

                robot.mouseMove(1876,217);
                robot.mousePress(InputEvent.BUTTON3_MASK);
                robot.mouseRelease(InputEvent.BUTTON3_MASK);
                robot.mouseMove(1811,307);
                robot.mousePress(InputEvent.BUTTON1_MASK);
                robot.mouseRelease(InputEvent.BUTTON1_MASK);
                Thread.sleep(100);

                for (int i =0;i<250;i++) {
                    robot.mouseMove(1067, 628+i);
                    robot.mousePress(InputEvent.BUTTON1_MASK);
                    //    Thread.sleep(1);
                    robot.mouseRelease(InputEvent.BUTTON1_MASK);
                }
                Thread.sleep(500);

                robot.mouseMove(1876,285);
                robot.mousePress(InputEvent.BUTTON3_MASK);
                robot.mouseRelease(InputEvent.BUTTON3_MASK);
                robot.mouseMove(1811,375);
                robot.mousePress(InputEvent.BUTTON1_MASK);
                robot.mouseRelease(InputEvent.BUTTON1_MASK);
                Thread.sleep(100);

                for (int i =0;i<250;i++) {
                    robot.mouseMove(1067, 628+i);
                    robot.mousePress(InputEvent.BUTTON1_MASK);
                    //    Thread.sleep(1);
                    robot.mouseRelease(InputEvent.BUTTON1_MASK);
                }
                Thread.sleep(500);

                robot.mouseMove(1876,360);
                robot.mousePress(InputEvent.BUTTON3_MASK);
                robot.mouseRelease(InputEvent.BUTTON3_MASK);
                robot.mouseMove(1811,450);
                robot.mousePress(InputEvent.BUTTON1_MASK);
                robot.mouseRelease(InputEvent.BUTTON1_MASK);
                Thread.sleep(100);

                for (int i =0;i<250;i++) {
                    robot.mouseMove(1067, 628+i);
                    robot.mousePress(InputEvent.BUTTON1_MASK);
                    //    Thread.sleep(1);
                    robot.mouseRelease(InputEvent.BUTTON1_MASK);
                }
                Thread.sleep(500);

                robot.mouseMove(1876,430);
                robot.mousePress(InputEvent.BUTTON3_MASK);
                robot.mouseRelease(InputEvent.BUTTON3_MASK);
                robot.mouseMove(1811,520);
                robot.mousePress(InputEvent.BUTTON1_MASK);
                robot.mouseRelease(InputEvent.BUTTON1_MASK);
                Thread.sleep(100);

                for (int i =0;i<250;i++) {
                    robot.mouseMove(1067, 628+i);
                    robot.mousePress(InputEvent.BUTTON1_MASK);
                    //    Thread.sleep(1);
                    robot.mouseRelease(InputEvent.BUTTON1_MASK);
                }
                Thread.sleep(500);

                robot.mouseMove(1876,505);
                robot.mousePress(InputEvent.BUTTON3_MASK);
                robot.mouseRelease(InputEvent.BUTTON3_MASK);
                robot.mouseMove(1811,595);
                robot.mousePress(InputEvent.BUTTON1_MASK);
                robot.mouseRelease(InputEvent.BUTTON1_MASK);
                Thread.sleep(100);

                for (int i =0;i<250;i++) {
                    robot.mouseMove(1067, 628+i);
                    robot.mousePress(InputEvent.BUTTON1_MASK);
                    //    Thread.sleep(1);
                    robot.mouseRelease(InputEvent.BUTTON1_MASK);
                }
                Thread.sleep(500);

                robot.mouseMove(1876,570);
                robot.mousePress(InputEvent.BUTTON3_MASK);
                robot.mouseRelease(InputEvent.BUTTON3_MASK);
                robot.mouseMove(1811,670);
                robot.mousePress(InputEvent.BUTTON1_MASK);
                robot.mouseRelease(InputEvent.BUTTON1_MASK);
                Thread.sleep(100);

                for (int i =0;i<250;i++) {
                    robot.mouseMove(1067, 628+i);
                    robot.mousePress(InputEvent.BUTTON1_MASK);
                    //    Thread.sleep(1);
                    robot.mouseRelease(InputEvent.BUTTON1_MASK);
                }
                Thread.sleep(500);

                robot.mouseMove(1876,635);
                robot.mousePress(InputEvent.BUTTON3_MASK);
                robot.mouseRelease(InputEvent.BUTTON3_MASK);
                robot.mouseMove(1811,725);
                robot.mousePress(InputEvent.BUTTON1_MASK);
                robot.mouseRelease(InputEvent.BUTTON1_MASK);
                Thread.sleep(100);

                for (int i =0;i<250;i++) {
                    robot.mouseMove(1067, 628+i);
                    robot.mousePress(InputEvent.BUTTON1_MASK);
                    //    Thread.sleep(1);
                    robot.mouseRelease(InputEvent.BUTTON1_MASK);
                }
                Thread.sleep(500);

                robot.mouseMove(1876,710);
                robot.mousePress(InputEvent.BUTTON3_MASK);
                robot.mouseRelease(InputEvent.BUTTON3_MASK);
                robot.mouseMove(1811,800);
                robot.mousePress(InputEvent.BUTTON1_MASK);
                robot.mouseRelease(InputEvent.BUTTON1_MASK);
                Thread.sleep(100);

                for (int i =0;i<250;i++) {
                    robot.mouseMove(1067, 628+i);
                    robot.mousePress(InputEvent.BUTTON1_MASK);
                    //    Thread.sleep(1);
                    robot.mouseRelease(InputEvent.BUTTON1_MASK);
                }
                Thread.sleep(500);

                robot.mouseMove(1876,775);
                robot.mousePress(InputEvent.BUTTON3_MASK);
                robot.mouseRelease(InputEvent.BUTTON3_MASK);
                robot.mouseMove(1811,865);
                robot.mousePress(InputEvent.BUTTON1_MASK);
                robot.mouseRelease(InputEvent.BUTTON1_MASK);
                Thread.sleep(100);

                for (int i =0;i<250;i++) {
                    robot.mouseMove(1067, 628+i);
                    robot.mousePress(InputEvent.BUTTON1_MASK);
                    //    Thread.sleep(1);
                    robot.mouseRelease(InputEvent.BUTTON1_MASK);
                }
                Thread.sleep(500);

                robot.mouseMove(1876,850);
                robot.mousePress(InputEvent.BUTTON3_MASK);
                robot.mouseRelease(InputEvent.BUTTON3_MASK);
                robot.mouseMove(1811,900);
                robot.mousePress(InputEvent.BUTTON1_MASK);
                robot.mouseRelease(InputEvent.BUTTON1_MASK);
                Thread.sleep(100);

                for (int i =0;i<250;i++) {
                    robot.mouseMove(1067, 628+i);
                    robot.mousePress(InputEvent.BUTTON1_MASK);
                    //    Thread.sleep(1);
                    robot.mouseRelease(InputEvent.BUTTON1_MASK);
                }
                Thread.sleep(500);

                robot.mouseMove(1876,915);
                robot.mousePress(InputEvent.BUTTON3_MASK);
                robot.mouseRelease(InputEvent.BUTTON3_MASK);
                robot.mouseMove(1811,910);
                robot.mousePress(InputEvent.BUTTON1_MASK);
                robot.mouseRelease(InputEvent.BUTTON1_MASK);
                Thread.sleep(100);

                for (int i =0;i<250;i++) {
                    robot.mouseMove(1067, 628+i);
                    robot.mousePress(InputEvent.BUTTON1_MASK);
                    //    Thread.sleep(1);
                    robot.mouseRelease(InputEvent.BUTTON1_MASK);
                }
                Thread.sleep(500);

                robot.mouseMove(1876,985);
                robot.mousePress(InputEvent.BUTTON3_MASK);
                robot.mouseRelease(InputEvent.BUTTON3_MASK);
                robot.mouseMove(1811,910);
                robot.mousePress(InputEvent.BUTTON1_MASK);
                robot.mouseRelease(InputEvent.BUTTON1_MASK);
                Thread.sleep(100);

                for (int i =0;i<250;i++) {
                    robot.mouseMove(1067, 628+i);
                    robot.mousePress(InputEvent.BUTTON1_MASK);
                    robot.mouseRelease(InputEvent.BUTTON1_MASK);
                }
                Thread.sleep(500);

            } catch (AWTException | InterruptedException e) {
                throw new RuntimeException(e);
            }






    }



    @Override
    public void keyReleased(KeyEvent e) {

        if (e.getKeyCode() == 35){
            Runtime.getRuntime().exit(3);
        }

    }




    @Override
    public void keyTyped(KeyEvent e) {}
    @Override
    public void keyPressed(KeyEvent e) {}


}
