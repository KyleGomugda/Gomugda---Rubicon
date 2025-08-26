package com.gabriel.draw.service;

import com.gabriel.draw.model.Ellipse;
import com.gabriel.drawfx.service.RendererService;
import com.gabriel.drawfx.model.Shape;

import java.awt.*;

public class EllipseRendererService implements RendererService {


    public void render(Graphics g, Shape shape, boolean xor){
        Ellipse ellipse = (Ellipse) shape;

        if (xor){
            g.setXORMode(shape.getColor());
        }else
            g.setColor(shape.getColor());

        int x = Math.min(ellipse.getLocation().x, ellipse.getEnd().x);
        int y = Math.min(ellipse.getLocation().y, ellipse.getEnd().y);
        int w = Math.abs(ellipse.getEnd().x - ellipse.getLocation().x);
        int h = Math.abs(ellipse.getEnd().y - ellipse.getLocation().y);
        g.drawOval(x,y,w,h);
    }
}
