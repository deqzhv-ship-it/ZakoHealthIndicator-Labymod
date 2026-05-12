Compiled from "ColorUtil.java"
public class dev.fix85.util.ColorUtil {
  public dev.fix85.util.ColorUtil();
    Code:
       0: aload_0
       1: invokespecial #9                  // Method java/lang/Object."<init>":()V
       4: return

  public static java.lang.String getColorCode(float);
    Code:
       0: fload_0
       1: ldc           #14                 // float 5.0f
       3: fcmpg
       4: ifgt          10
       7: ldc           #16                 // String §c
       9: areturn
      10: fload_0
      11: ldc           #17                 // float 10.0f
      13: fcmpg
      14: ifgt          20
      17: ldc           #19                 // String §6
      19: areturn
      20: fload_0
      21: ldc           #20                 // float 15.0f
      23: fcmpg
      24: ifgt          30
      27: ldc           #22                 // String §e
      29: areturn
      30: fload_0
      31: ldc           #23                 // float 20.0f
      33: fcmpg
      34: ifgt          40
      37: ldc           #25                 // String §a
      39: areturn
      40: ldc           #27                 // String §2
      42: areturn
}
