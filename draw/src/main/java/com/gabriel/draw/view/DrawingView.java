package com.gabriel.draw.view;

import com.gabriel.draw.controller.DrawingController;
import com.gabriel.draw.controller.DrawingWindowController;
import com.gabriel.drawfx.ShapeMode;
import com.gabriel.drawfx.model.Drawing;
import com.gabriel.drawfx.model.Shape;
import com.gabriel.drawfx.service.AppService;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class DrawingView extends JPanel {
    AppService appService;

    public DrawingView(AppService appService){

        this.appService = appService;
        DrawingController drawingController = new DrawingController(appService, this);
    }

    @Override
    public void paint(Graphics g) {
        Drawing drawing = (Drawing) appService.getModel();
        for(Shape shape : drawing.getShapes()){
            shape.getRendererService().render(g, shape, false);
        }

        JMenuBar mb = new JMenuBar();
        JMenu shapesMenu = new JMenu("Shapes");
        JMenuItem lineItem = new JMenuItem("Line");
        JMenuItem ellipseItem = new JMenuItem("Ellipse");
        JMenuItem rectItem = new JMenuItem("Rectangle");
        shapesMenu.add(lineItem);
        shapesMenu.add(ellipseItem);
        shapesMenu.add(rectItem);
        mb.add(shapesMenu);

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
