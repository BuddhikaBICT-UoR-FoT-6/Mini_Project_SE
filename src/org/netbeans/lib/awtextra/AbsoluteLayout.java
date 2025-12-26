package org.netbeans.lib.awtextra;

import java.awt.Component;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.Insets;
import java.awt.LayoutManager2;
import java.io.Serializable;
import java.util.IdentityHashMap;
import java.util.Map;

public class AbsoluteLayout implements LayoutManager2, Serializable {

    private final Map<Component, AbsoluteConstraints> constraintsByComponent = new IdentityHashMap<>();

    @Override
    public void addLayoutComponent(Component comp, Object constraints) {
        if (constraints instanceof AbsoluteConstraints absoluteConstraints) {
            constraintsByComponent.put(comp, absoluteConstraints);
        } else {
            constraintsByComponent.put(comp, new AbsoluteConstraints(0, 0, -1, -1));
        }
    }

    @Override
    public void addLayoutComponent(String name, Component comp) {
        addLayoutComponent(comp, null);
    }

    @Override
    public void removeLayoutComponent(Component comp) {
        constraintsByComponent.remove(comp);
    }

    @Override
    public Dimension preferredLayoutSize(Container parent) {
        synchronized (parent.getTreeLock()) {
            Insets insets = parent.getInsets();
            int maxX = 0;
            int maxY = 0;

            for (Component comp : parent.getComponents()) {
                if (!comp.isVisible()) continue;
                AbsoluteConstraints c = constraintsByComponent.get(comp);
                Dimension pref = comp.getPreferredSize();

                int x = (c != null) ? c.x : 0;
                int y = (c != null) ? c.y : 0;
                int w = (c != null && c.width >= 0) ? c.width : pref.width;
                int h = (c != null && c.height >= 0) ? c.height : pref.height;

                maxX = Math.max(maxX, x + w);
                maxY = Math.max(maxY, y + h);
            }

            return new Dimension(maxX + insets.left + insets.right, maxY + insets.top + insets.bottom);
        }
    }

    @Override
    public Dimension minimumLayoutSize(Container parent) {
        return preferredLayoutSize(parent);
    }

    @Override
    public Dimension maximumLayoutSize(Container target) {
        return new Dimension(Integer.MAX_VALUE, Integer.MAX_VALUE);
    }

    @Override
    public void layoutContainer(Container parent) {
        synchronized (parent.getTreeLock()) {
            Insets insets = parent.getInsets();

            for (Component comp : parent.getComponents()) {
                if (!comp.isVisible()) continue;

                AbsoluteConstraints c = constraintsByComponent.get(comp);
                Dimension pref = comp.getPreferredSize();

                int x = (c != null) ? c.x : 0;
                int y = (c != null) ? c.y : 0;
                int w = (c != null && c.width >= 0) ? c.width : pref.width;
                int h = (c != null && c.height >= 0) ? c.height : pref.height;

                comp.setBounds(insets.left + x, insets.top + y, w, h);
            }
        }
    }

    @Override
    public float getLayoutAlignmentX(Container target) {
        return 0.5f;
    }

    @Override
    public float getLayoutAlignmentY(Container target) {
        return 0.5f;
    }

    @Override
    public void invalidateLayout(Container target) {
        // no-op
    }
}
