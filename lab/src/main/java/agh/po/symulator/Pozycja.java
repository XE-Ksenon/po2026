package agh.po.symulator;

public class Pozycja {
    double x;
    double y;

    public Pozycja(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public void uaktualnijPozycje(double deltaX, double deltaY){
        x += deltaX;
        y += deltaY;
    }

    public void przemiesc(double dt, double v, Pozycja cel)
    {
        double distance = Math.sqrt((cel.x - x) * (cel.x - x) + (cel.y - y) * (cel.y - y));
        double vX = v * (cel.x - x) / distance;
        double vY = v * (cel.y - y) / distance;

        double time = distance / v;
        long start = System.currentTimeMillis();

        long last = System.currentTimeMillis();
        long now = System.currentTimeMillis();
        while ( now < start + time)
        {
            now = System.currentTimeMillis();
            double deltaTime = (now - last) / 1000.0;
            last = now;

            uaktualnijPozycje(vX * deltaTime, vY * deltaTime);
        }
    }
}
