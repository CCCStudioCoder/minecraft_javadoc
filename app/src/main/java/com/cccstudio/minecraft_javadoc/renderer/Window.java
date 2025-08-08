package com.cccstudio.minecraft_javadoc.renderer;

import javax.swing.JFrame;

public class Window extends JFrame {

    public Window(String name) {
        super(name);

        setSize(500, 600);
        setResizable(true);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
        setIconImage(ImageLoader.loadImage("/icon.png"));
    }

}
