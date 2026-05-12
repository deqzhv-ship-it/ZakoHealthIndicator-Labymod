Compiled from "CrosshairHealthHUD.java"
public class dev.fix85.render.CrosshairHealthHUD {
  private djz client;

  private long lastAttack;

  private bfw player;

  private boolean wasAttacking;

  public dev.fix85.render.CrosshairHealthHUD(djz);
    Code:
       0: aload_0
       1: invokespecial #23                 // Method java/lang/Object."<init>":()V
       4: aload_0
       5: lconst_0
       6: putfield      #25                 // Field lastAttack:J
       9: aload_0
      10: aconst_null
      11: putfield      #27                 // Field player:Lbfw;
      14: aload_0
      15: iconst_0
      16: putfield      #29                 // Field wasAttacking:Z
      19: aload_0
      20: aload_1
      21: putfield      #31                 // Field client:Ldjz;
      24: return

  private long getLeft();
    Code:
       0: invokestatic  #40                 // Method java/lang/System.currentTimeMillis:()J
       3: aload_0
       4: getfield      #25                 // Field lastAttack:J
       7: lsub
       8: lreturn

  public void render(dfm);
    Code:
       0: aload_0
       1: invokespecial #45                 // Method checkAttack:()V
       4: aload_0
       5: invokespecial #47                 // Method getLeft:()J
       8: ldc2_w        #48                 // long 10000l
      11: lcmp
      12: ifle          16
      15: return
      16: aload_0
      17: getfield      #27                 // Field player:Lbfw;
      20: ifnonnull     24
      23: return
      24: aload_0
      25: getfield      #27                 // Field player:Lbfw;
      28: invokevirtual #55                 // Method bfw.dk:()F
      31: f2i
      32: istore_2
      33: new           #57                 // class java/lang/StringBuilder
      36: dup
      37: invokespecial #58                 // Method java/lang/StringBuilder."<init>":()V
      40: iload_2
      41: i2f
      42: invokestatic  #64                 // Method dev/fix85/util/ColorUtil.getColorCode:(F)Ljava/lang/String;
      45: invokevirtual #68                 // Method java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
      48: ldc           #70                 // String
      50: invokevirtual #68                 // Method java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
      53: iload_2
      54: invokevirtual #73                 // Method java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
      57: invokevirtual #77                 // Method java/lang/StringBuilder.toString:()Ljava/lang/String;
      60: astore_3
      61: aload_0
      62: getfield      #31                 // Field client:Ldjz;
      65: getfield      #83                 // Field djz.g:Ldku;
      68: aload_3
      69: invokevirtual #89                 // Method dku.b:(Ljava/lang/String;)I
      72: istore        4
      74: aload_1
      75: invokevirtual #93                 // Method dfm.a:()V
      78: iload_2
      79: bipush        10
      81: if_icmpge     88
      84: fconst_2
      85: goto          89
      88: fconst_1
      89: fstore        5
      91: aload_0
      92: getfield      #31                 // Field client:Ldjz;
      95: invokevirtual #99                 // Method djz.aD:()Ldez;
      98: invokevirtual #105                // Method dez.p:()I
     101: i2f
     102: fload         5
     104: fconst_2
     105: fmul
     106: fdiv
     107: f2i
     108: istore        6
     110: aload_0
     111: getfield      #31                 // Field client:Ldjz;
     114: invokevirtual #99                 // Method djz.aD:()Ldez;
     117: invokevirtual #108                // Method dez.o:()I
     120: i2f
     121: fload         5
     123: fconst_2
     124: fmul
     125: fdiv
     126: iload         4
     128: iconst_2
     129: idiv
     130: i2f
     131: fsub
     132: f2i
     133: istore        7
     135: fload         5
     137: fconst_1
     138: fcmpl
     139: ifle          152
     142: aload_1
     143: fload         5
     145: fload         5
     147: fload         5
     149: invokevirtual #111                // Method dfm.a:(FFF)V
     152: aload_0
     153: getfield      #31                 // Field client:Ldjz;
     156: getfield      #83                 // Field djz.g:Ldku;
     159: aload_1
     160: aload_3
     161: iload         7
     163: i2f
     164: iload         6
     166: iconst_4
     167: iadd
     168: i2f
     169: ldc           #112                // int -65536
     171: invokevirtual #115                // Method dku.a:(Ldfm;Ljava/lang/String;FFI)I
     174: pop
     175: aload_1
     176: invokevirtual #117                // Method dfm.b:()V
     179: return

  private void checkAttack();
    Code:
       0: aload_0
       1: getfield      #31                 // Field client:Ldjz;
       4: invokevirtual #99                 // Method djz.aD:()Ldez;
       7: ifnonnull     11
      10: return
      11: aload_0
      12: getfield      #31                 // Field client:Ldjz;
      15: invokevirtual #99                 // Method djz.aD:()Ldez;
      18: invokevirtual #131                // Method dez.i:()J
      21: lstore_1
      22: lload_1
      23: iconst_0
      24: invokestatic  #137                // Method org/lwjgl/glfw/GLFW.glfwGetMouseButton:(JI)I
      27: iconst_1
      28: if_icmpne     35
      31: iconst_1
      32: goto          36
      35: iconst_0
      36: istore_3
      37: iload_3
      38: ifeq          125
      41: aload_0
      42: getfield      #29                 // Field wasAttacking:Z
      45: ifne          125
      48: aload_0
      49: getfield      #31                 // Field client:Ldjz;
      52: getfield      #141                // Field djz.v:Ldcl;
      55: ifnull        125
      58: aload_0
      59: getfield      #31                 // Field client:Ldjz;
      62: getfield      #141                // Field djz.v:Ldcl;
      65: invokevirtual #145                // Method dcl.c:()Ldcl$a;
      68: getstatic     #148                // Field dcl$a.c:Ldcl$a;
      71: if_acmpne     125
      74: aload_0
      75: getfield      #31                 // Field client:Ldjz;
      78: getfield      #141                // Field djz.v:Ldcl;
      81: checkcast     #150                // class dck
      84: astore        4
      86: aload         4
      88: invokevirtual #153                // Method dck.a:()Laqa;
      91: astore        5
      93: aload         5
      95: instanceof    #51                 // class bfw
      98: ifeq          120
     101: aload_0
     102: aload         5
     104: checkcast     #51                 // class bfw
     107: putfield      #27                 // Field player:Lbfw;
     110: aload_0
     111: invokestatic  #40                 // Method java/lang/System.currentTimeMillis:()J
     114: putfield      #25                 // Field lastAttack:J
     117: goto          125
     120: aload_0
     121: lconst_0
     122: putfield      #25                 // Field lastAttack:J
     125: aload_0
     126: iload_3
     127: putfield      #29                 // Field wasAttacking:Z
     130: return
}
