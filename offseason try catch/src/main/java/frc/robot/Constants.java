// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import edu.wpi.first.math.geometry.Translation2d;
import edu.wpi.first.math.interpolation.InterpolatingDoubleTreeMap;

public final class Constants {
  public static class OperatorConstants {
    public static final int kDriverControllerPort = 0;
  }

  public static class FieldConstants {
    private static final Translation2d RED_HUB = new Translation2d(12, 4);
    private static final Translation2d RED_FEEDING_1 = new Translation2d(14, 2);
    private static final Translation2d RED_FEEDING_2 = new Translation2d(14, 6);
    public static final Translation2d[] RED_AREA_BORDERS = { new Translation2d(11, -1), new Translation2d(18, 9) };
    public static final Translation2d[] RED_TARGETS = { RED_HUB, RED_FEEDING_1, RED_FEEDING_2 };

    private static final Translation2d BLUE_HUB = new Translation2d(4.6, 4);
    private static final Translation2d BLUE_FEEDING_1 = new Translation2d(2, 2);
    private static final Translation2d BLUE_FEEDING_2 = new Translation2d(2, 6);
    public static final Translation2d[] BLUE_AREA_BORDERS = { new Translation2d(-2, -1), new Translation2d(5.5, 9) };
    public static final Translation2d[] BLUE_TARGETS = { BLUE_HUB, BLUE_FEEDING_1, BLUE_FEEDING_2 };
  }

  public static class LimelightConstants {
    public static final String LIMELIGHT_1_NAME = "limelight-back";
    public static final String LIMELIGHT_2_NAME = "limelight-left";
  }

  public static InterpolatingDoubleTreeMap[] HoodMaps = { HubHoodMap(), FeederHoodMap(), FeederHoodMap() };
  public static InterpolatingDoubleTreeMap[] RPMMaps = { HubRPMMap(), FeederRPMMap(), FeederRPMMap() };
  public static InterpolatingDoubleTreeMap[] TimeMaps = { HubTimeMap(), FeederTimeMap(), FeederTimeMap() };

  public static InterpolatingDoubleTreeMap HubHoodMap() {
    InterpolatingDoubleTreeMap treeMap = new InterpolatingDoubleTreeMap();
    treeMap.put(1.3, 0.5);
    treeMap.put(3.75, 3.0);
    return treeMap;
  }

  public static InterpolatingDoubleTreeMap HubRPMMap() {
    InterpolatingDoubleTreeMap treeMap = new InterpolatingDoubleTreeMap();
    treeMap.put(1.3, 2575.0);
    treeMap.put(3.2, 2775.0);
    treeMap.put(3.95, 2925.0);
    treeMap.put(4.95, 3125.0);

    return treeMap;
  }

  public static InterpolatingDoubleTreeMap HubTimeMap() {
    InterpolatingDoubleTreeMap treeMap = new InterpolatingDoubleTreeMap();
    treeMap.put(1.3, 1.0);
    treeMap.put(3.75, 1.0);

    return treeMap;
  }

  public static InterpolatingDoubleTreeMap FeederHoodMap() {
    InterpolatingDoubleTreeMap treeMap = new InterpolatingDoubleTreeMap();
    treeMap.put(1.3, 4.0);
    treeMap.put(3.75, 4.0);

    return treeMap;
  }

  public static InterpolatingDoubleTreeMap FeederRPMMap() {
    InterpolatingDoubleTreeMap treeMap = new InterpolatingDoubleTreeMap();
    treeMap.put(3.75, 2750.0);
    treeMap.put(8.0, 4000.0);
    treeMap.put(16.0, 6000.0);

    return treeMap;
  }

  public static InterpolatingDoubleTreeMap FeederTimeMap() {
    InterpolatingDoubleTreeMap treeMap = new InterpolatingDoubleTreeMap();
    treeMap.put(1.3, 1.0);
    treeMap.put(3.75, 1.0);

    return treeMap;
  }
}
