package com.gabriel.draw.view;

import com.gabriel.drawfx.ShapeMode;
import com.gabriel.drawfx.service.AppService;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class DrawingMB extends JMenuBar {

    public DrawingMB(AppService appService){


            JMenu shapesMenu = new JMenu("Shapes");
            JMenuItem lineItem = new JMenuItem("Line");
            JMenuItem ellipseItem = new JMenuItem("Ellipse");
            JMenuItem rectItem = new JMenuItem("Rectangle");
            shapesMenu.add(lineItem);
            shapesMenu.add(ellipseItem);
            shapesMenu.add(rectItem);
            this.add(shapesMenu);

                    lineItem.addActionListener(new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        appService.setShapeMode(ShapeMode.Line);
                    }
                });
                    rectItem.addActionListener(new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        appService.setShapeMode(ShapeMode.Rectangle);
                    }
                });
                    ellipseItem.addActionListener(new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        appService.setShapeMode(ShapeMode.Ellipse);
                    }
                });
    }
}

