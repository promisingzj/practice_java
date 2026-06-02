package org.example;

import java.lang.Math;

public class SpaceDistanceCalculator {
    // 地球平均半径（米），WGS84椭球长半轴约6378137米，此处用平均半径简化
//    private static final double EARTH_RADIUS = 6371000;
    private static final double EARTH_RADIUS = 6378137;

    // 角度转弧度
    private static double toRadians(double degree) {
        return degree * Math.PI / 180;
    }

    // 转换（经纬度+高度）为地心三维坐标 [x, y, z]
    private static double[] toGeocentricCoord(double lat, double lon, double h) {
        double latRad = toRadians(lat);
        double lonRad = toRadians(lon);
        double r = EARTH_RADIUS + h; // 到地心的距离

        double x = r * Math.cos(latRad) * Math.cos(lonRad);
        double y = r * Math.cos(latRad) * Math.sin(lonRad);
        double z = r * Math.sin(latRad);
        return new double[]{x, y, z};
    }

    // 计算两点空间距离（米）
    public static double calculateSpaceDistance(
            double latA, double lonA, double hA,
            double latB, double lonB, double hB) {
        // 转换为三维坐标
        double[] coordA = toGeocentricCoord(latA, lonA, hA);
        double[] coordB = toGeocentricCoord(latB, lonB, hB);

        // 计算坐标差的平方和
        double deltaX = coordB[0] - coordA[0];
        double deltaY = coordB[1] - coordA[1];
        double deltaZ = coordB[2] - coordA[2];
        double sumOfSquares = deltaX*deltaX + deltaY*deltaY + deltaZ*deltaZ;

        // 开平方得空间距离
        return Math.sqrt(sumOfSquares);
    }

    public static void main(String[] args) {
        // 珠穆朗玛峰：27.9881°N, 86.9250°E, 8848.86m
        // 拉萨：29.6514°N, 91.1171°E, 3650m
        double distance = calculateSpaceDistance(
                22.232166149870366,  54.14548950565234, 0,
                22.28840254490232, 54.600270787215095, 1000
        );
        System.out.printf("两点空间距离：%.2f 米（约 %.1f 公里）%n", distance, distance / 1000);
        // 输出：两点空间距离：1264000.00 米（约 1264.0 公里）
    }
}