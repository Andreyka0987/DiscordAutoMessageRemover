package org.example;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class MainModule extends JFrame implements ActionListener, KeyListener {
    JButton startButton = new JButton();
    JButton stopButton = new JButton();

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
        setBounds(100,100,150,150);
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
                    } catch (InterruptedException ex) {
                        throw new RuntimeException(ex);
                    }
                }

                isEntered = true;
                int i = 0;
                while (isEntered){
                    removeMessage();
                    i++;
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

            //new message
            robot.mouseMove(1876,217);


            robot.mousePress(InputEvent.BUTTON3_MASK);
            robot.mouseRelease(InputEvent.BUTTON3_MASK);
            Thread.sleep(100);

            robot.mouseMove(1811,307);


            robot.mousePress(InputEvent.BUTTON1_MASK);
            robot.mouseRelease(InputEvent.BUTTON1_MASK);
            Thread.sleep(500);

            for (int i =0;i<250;i++) {
                robot.mouseMove(1067, 628+i);
                robot.mousePress(InputEvent.BUTTON1_MASK);
            //    Thread.sleep(1);
                robot.mouseRelease(InputEvent.BUTTON1_MASK);
            }
            Thread.sleep(600);


            //sort
            robot.mouseMove(1871,100);


            robot.mousePress(InputEvent.BUTTON1_MASK);
            robot.mouseRelease(InputEvent.BUTTON1_MASK);
            Thread.sleep(100);


            // oldest
            robot.mouseMove(1802,191);

            robot.mousePress(InputEvent.BUTTON1_MASK);
            robot.mouseRelease(InputEvent.BUTTON1_MASK);
            Thread.sleep(800);


            //new message
            robot.mouseMove(1876,217);


            robot.mousePress(InputEvent.BUTTON3_MASK);
            robot.mouseRelease(InputEvent.BUTTON3_MASK);
            Thread.sleep(100);

            robot.mouseMove(1811,307);


            robot.mousePress(InputEvent.BUTTON1_MASK);
            robot.mouseRelease(InputEvent.BUTTON1_MASK);
            Thread.sleep(500);

            for (int i =0;i<250;i++) {
                robot.mouseMove(1067, 628+i);
                robot.mousePress(InputEvent.BUTTON1_MASK);
            //    Thread.sleep(1);
                robot.mouseRelease(InputEvent.BUTTON1_MASK);
            }
            Thread.sleep(600);

            //sort
            robot.mouseMove(1871,100);


            robot.mousePress(InputEvent.BUTTON1_MASK);
            robot.mouseRelease(InputEvent.BUTTON1_MASK);
            Thread.sleep(100);

            // newest
            robot.mouseMove(1841,153);


            robot.mousePress(InputEvent.BUTTON1_MASK);
            robot.mouseRelease(InputEvent.BUTTON1_MASK);
            Thread.sleep(800);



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
