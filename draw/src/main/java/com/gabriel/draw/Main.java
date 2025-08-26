package com.gabriel.draw;

import com.gabriel.draw.controller.DrawingWindowController;
import com.gabriel.draw.service.DrawingAppService;
import com.gabriel.draw.controller.DrawingController;
import com.gabriel.draw.view.DrawingView;
import com.gabriel.draw.view.DrawingFrame;
import com.gabriel.drawfx.ShapeMode;
import com.gabriel.drawfx.model.Drawing;
import com.gabriel.drawfx.service.AppService;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        JMenuBar mb = new JMenuBar();
        JMenu shapesMenu = new JMenu("Shapes");
        JMenuItem lineItem = new JMenuItem("Line");
        JMenuItem ellipseItem = new JMenuItem("Ellipse");
        JMenuItem rectItem = new JMenuItem("Rectangle");
        shapesMenu.add(lineItem);
        shapesMenu.add(ellipseItem);
        shapesMenu.add(rectItem);
        mb.add(shapesMenu);

        AppService appService = new DrawingAppService();
        DrawingFrame drawingFrame = new DrawingFrame(appService);
        drawingFrame.setVisible(true);
        drawingFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        drawingFrame.setSize(500,500);
        drawingFrame.setJMenuBar(mb);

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