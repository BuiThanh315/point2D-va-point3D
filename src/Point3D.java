public class Point3D extends Point2D{
    private float zLocation = 0.0f;

    Point3D(){}

    Point3D(float zLocation, float xLocation, float yLocation){
        super(xLocation, yLocation);
        this.zLocation = zLocation;
    }

    public float getzLocation() {
        return zLocation;
    }

    public void setzLocation(float zLocation) {
        this.zLocation = zLocation;
    }

    public void setXYZ(float x, float y, float z){
        super.setXY(x,y);
        this.zLocation = z;
    }

    public float[] getXYZ(){
        return new float[]{getxLocation(), getyLocation(), zLocation};
    }

    @Override
    public String toString(){
        return "(" + getxLocation() + "," + getyLocation() + "," + zLocation + ")";
    }
}
