public class Point2D {
    private float xLocation = 0.0f;
    private float yLocation = 0.0f;

    Point2D(){}

    Point2D(float xLocation, float yLocation){
        this.xLocation = xLocation;
        this.yLocation = yLocation;
    }

    public float getxLocation() {
        return xLocation;
    }

    public void setxLocation(float xLocation) {
        this.xLocation = xLocation;
    }

    public float getyLocation() {
        return yLocation;
    }

    public void setyLocation(float yLocation) {
        this.yLocation = yLocation;
    }

    public void setXY (float x, float y){
        this.xLocation = x;
        this.yLocation = y;
    }

    public float[] getXY(){
        return new float[]{xLocation, yLocation};
    }

    @Override
    public String toString(){
        return "(" + xLocation + "," + yLocation + ")";
    }
}
