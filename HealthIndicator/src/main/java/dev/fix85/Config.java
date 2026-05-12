Compiled from "Config.java"
public class dev.fix85.config.Config {
  private static dev.fix85.config.Config instance;

  private static final com.google.gson.Gson GSON;

  private static final java.io.File CONFIG_DIR;

  private static final java.io.File CONFIG_FILE;

  private boolean crosshair;

  public boolean isCrosshair();
    Code:
       0: aload_0
       1: getfield      #18                 // Field crosshair:Z
       4: ireturn

  public static dev.fix85.config.Config getInstance();
    Code:
       0: getstatic     #23                 // Field instance:Ldev/fix85/config/Config;
       3: ifnonnull     16
       6: new           #2                  // class dev/fix85/config/Config
       9: dup
      10: invokespecial #27                 // Method "<init>":()V
      13: putstatic     #23                 // Field instance:Ldev/fix85/config/Config;
      16: getstatic     #23                 // Field instance:Ldev/fix85/config/Config;
      19: areturn

  public dev.fix85.config.Config();
    Code:
       0: aload_0
       1: invokespecial #28                 // Method java/lang/Object."<init>":()V
       4: aload_0
       5: iconst_1
       6: putfield      #18                 // Field crosshair:Z
       9: aload_0
      10: invokespecial #31                 // Method createConfigDirIfNeeded:()V
      13: return

  private void createConfigDirIfNeeded();
    Code:
       0: getstatic     #33                 // Field CONFIG_DIR:Ljava/io/File;
       3: invokevirtual #38                 // Method java/io/File.exists:()Z
       6: ifne          19
       9: getstatic     #33                 // Field CONFIG_DIR:Ljava/io/File;
      12: invokevirtual #41                 // Method java/io/File.mkdirs:()Z
      15: ifne          19
      18: return
      19: aload_0
      20: invokevirtual #44                 // Method loadConfig:()V
      23: return

  public void setCrosshair(boolean);
    Code:
       0: aload_0
       1: iload_1
       2: putfield      #18                 // Field crosshair:Z
       5: aload_0
       6: invokevirtual #49                 // Method saveConfig:()V
       9: return

  public void setCrosshairSilent(boolean);
    Code:
       0: aload_0
       1: iload_1
       2: putfield      #18                 // Field crosshair:Z
       5: return

  public void loadConfig();
    Code:
       0: getstatic     #58                 // Field CONFIG_FILE:Ljava/io/File;
       3: invokevirtual #38                 // Method java/io/File.exists:()Z
       6: ifne          10
       9: return
      10: new           #60                 // class java/io/FileReader
      13: dup
      14: getstatic     #58                 // Field CONFIG_FILE:Ljava/io/File;
      17: invokespecial #63                 // Method java/io/FileReader."<init>":(Ljava/io/File;)V
      20: astore_1
      21: aconst_null
      22: astore_2
      23: getstatic     #65                 // Field GSON:Lcom/google/gson/Gson;
      26: aload_1
      27: ldc           #67                 // class com/google/gson/JsonObject
      29: invokevirtual #73                 // Method com/google/gson/Gson.fromJson:(Ljava/io/Reader;Ljava/lang/Class;)Ljava/lang/Object;
      32: checkcast     #67                 // class com/google/gson/JsonObject
      35: astore_3
      36: aload_3
      37: ldc           #74                 // String crosshair
      39: invokevirtual #78                 // Method com/google/gson/JsonObject.has:(Ljava/lang/String;)Z
      42: ifeq          58
      45: aload_0
      46: aload_3
      47: ldc           #74                 // String crosshair
      49: invokevirtual #82                 // Method com/google/gson/JsonObject.get:(Ljava/lang/String;)Lcom/google/gson/JsonElement;
      52: invokevirtual #87                 // Method com/google/gson/JsonElement.getAsBoolean:()Z
      55: putfield      #18                 // Field crosshair:Z
      58: aload_1
      59: ifnull        129
      62: aload_2
      63: ifnull        82
      66: aload_1
      67: invokevirtual #90                 // Method java/io/FileReader.close:()V
      70: goto          129
      73: astore_3
      74: aload_2
      75: aload_3
      76: invokevirtual #94                 // Method java/lang/Throwable.addSuppressed:(Ljava/lang/Throwable;)V
      79: goto          129
      82: aload_1
      83: invokevirtual #90                 // Method java/io/FileReader.close:()V
      86: goto          129
      89: astore_3
      90: aload_3
      91: astore_2
      92: aload_3
      93: athrow
      94: astore        4
      96: aload_1
      97: ifnull        126
     100: aload_2
     101: ifnull        122
     104: aload_1
     105: invokevirtual #90                 // Method java/io/FileReader.close:()V
     108: goto          126
     111: astore        5
     113: aload_2
     114: aload         5
     116: invokevirtual #94                 // Method java/lang/Throwable.addSuppressed:(Ljava/lang/Throwable;)V
     119: goto          126
     122: aload_1
     123: invokevirtual #90                 // Method java/io/FileReader.close:()V
     126: aload         4
     128: athrow
     129: goto          133
     132: astore_1
     133: return
    Exception table:
       from    to  target type
          66    70    73   Class java/lang/Throwable
          23    58    89   Class java/lang/Throwable
          23    58    94   any
         104   108   111   Class java/lang/Throwable
          89    96    94   any
          10   129   132   Class java/io/IOException
          10   129   132   Class com/google/gson/JsonParseException

  public void saveConfig();
    Code:
       0: new           #67                 // class com/google/gson/JsonObject
       3: dup
       4: invokespecial #101                // Method com/google/gson/JsonObject."<init>":()V
       7: astore_1
       8: aload_1
       9: ldc           #74                 // String crosshair
      11: aload_0
      12: getfield      #18                 // Field crosshair:Z
      15: invokestatic  #107                // Method java/lang/Boolean.valueOf:(Z)Ljava/lang/Boolean;
      18: invokevirtual #111                // Method com/google/gson/JsonObject.addProperty:(Ljava/lang/String;Ljava/lang/Boolean;)V
      21: new           #113                // class java/io/FileWriter
      24: dup
      25: getstatic     #58                 // Field CONFIG_FILE:Ljava/io/File;
      28: invokespecial #114                // Method java/io/FileWriter."<init>":(Ljava/io/File;)V
      31: astore_2
      32: aconst_null
      33: astore_3
      34: getstatic     #65                 // Field GSON:Lcom/google/gson/Gson;
      37: aload_1
      38: aload_2
      39: invokevirtual #118                // Method com/google/gson/Gson.toJson:(Lcom/google/gson/JsonElement;Ljava/lang/Appendable;)V
      42: aload_2
      43: ifnull        118
      46: aload_3
      47: ifnull        68
      50: aload_2
      51: invokevirtual #119                // Method java/io/FileWriter.close:()V
      54: goto          118
      57: astore        4
      59: aload_3
      60: aload         4
      62: invokevirtual #94                 // Method java/lang/Throwable.addSuppressed:(Ljava/lang/Throwable;)V
      65: goto          118
      68: aload_2
      69: invokevirtual #119                // Method java/io/FileWriter.close:()V
      72: goto          118
      75: astore        4
      77: aload         4
      79: astore_3
      80: aload         4
      82: athrow
      83: astore        5
      85: aload_2
      86: ifnull        115
      89: aload_3
      90: ifnull        111
      93: aload_2
      94: invokevirtual #119                // Method java/io/FileWriter.close:()V
      97: goto          115
     100: astore        6
     102: aload_3
     103: aload         6
     105: invokevirtual #94                 // Method java/lang/Throwable.addSuppressed:(Ljava/lang/Throwable;)V
     108: goto          115
     111: aload_2
     112: invokevirtual #119                // Method java/io/FileWriter.close:()V
     115: aload         5
     117: athrow
     118: goto          122
     121: astore_2
     122: return
    Exception table:
       from    to  target type
          50    54    57   Class java/lang/Throwable
          34    42    75   Class java/lang/Throwable
          34    42    83   any
          93    97   100   Class java/lang/Throwable
          75    85    83   any
          21   118   121   Class java/io/IOException

  static {};
    Code:
       0: new           #124                // class com/google/gson/GsonBuilder
       3: dup
       4: invokespecial #125                // Method com/google/gson/GsonBuilder."<init>":()V
       7: invokevirtual #129                // Method com/google/gson/GsonBuilder.setPrettyPrinting:()Lcom/google/gson/GsonBuilder;
      10: invokevirtual #133                // Method com/google/gson/GsonBuilder.create:()Lcom/google/gson/Gson;
      13: putstatic     #65                 // Field GSON:Lcom/google/gson/Gson;
      16: new           #35                 // class java/io/File
      19: dup
      20: invokestatic  #139                // Method djz.C:()Ldjz;
      23: getfield      #142                // Field djz.n:Ljava/io/File;
      26: ldc           #144                // String config
      28: invokespecial #147                // Method java/io/File."<init>":(Ljava/io/File;Ljava/lang/String;)V
      31: putstatic     #33                 // Field CONFIG_DIR:Ljava/io/File;
      34: new           #35                 // class java/io/File
      37: dup
      38: getstatic     #33                 // Field CONFIG_DIR:Ljava/io/File;
      41: ldc           #149                // String zhindicator.json
      43: invokespecial #147                // Method java/io/File."<init>":(Ljava/io/File;Ljava/lang/String;)V
      46: putstatic     #58                 // Field CONFIG_FILE:Ljava/io/File;
      49: return
}
