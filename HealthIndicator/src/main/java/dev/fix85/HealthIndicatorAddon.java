Compiled from "HealthIndicatorAddon.java"
public class dev.fix85.HealthIndicatorAddon extends net.labymod.api.LabyModAddon {
  private static dev.fix85.HealthIndicatorAddon instance;

  private dev.fix85.config.Config config;

  private dev.fix85.render.CrosshairHealthHUD crosshairHUD;

  public dev.fix85.HealthIndicatorAddon();
    Code:
       0: aload_0
       1: invokespecial #30                 // Method net/labymod/api/LabyModAddon."<init>":()V
       4: return

  public void onEnable();
    Code:
       0: aload_0
       1: putstatic     #34                 // Field instance:Ldev/fix85/HealthIndicatorAddon;
       4: aload_0
       5: invokestatic  #40                 // Method dev/fix85/config/Config.getInstance:()Ldev/fix85/config/Config;
       8: putfield      #42                 // Field config:Ldev/fix85/config/Config;
      11: aload_0
      12: new           #44                 // class dev/fix85/render/CrosshairHealthHUD
      15: dup
      16: invokestatic  #50                 // Method djz.C:()Ldjz;
      19: invokespecial #53                 // Method dev/fix85/render/CrosshairHealthHUD."<init>":(Ldjz;)V
      22: putfield      #55                 // Field crosshairHUD:Ldev/fix85/render/CrosshairHealthHUD;
      25: aload_0
      26: invokevirtual #59                 // Method getApi:()Lnet/labymod/api/LabyModAPI;
      29: invokevirtual #65                 // Method net/labymod/api/LabyModAPI.getEventService:()Lnet/labymod/api/event/EventService;
      32: aload_0
      33: invokevirtual #71                 // Method net/labymod/api/event/EventService.registerListener:(Ljava/lang/Object;)V
      36: getstatic     #77                 // Field java/lang/System.out:Ljava/io/PrintStream;
      39: ldc           #79                 // String [HealthIndicator] Addon enabled!
      41: invokevirtual #85                 // Method java/io/PrintStream.println:(Ljava/lang/String;)V
      44: return

  public void onRenderGameOverlay(net.labymod.api.event.events.client.gui.RenderGameOverlayEvent);
    Code:
       0: aload_1
       1: invokevirtual #92                 // Method net/labymod/api/event/events/client/gui/RenderGameOverlayEvent.getPhase:()Lnet/labymod/api/event/events/client/gui/RenderGameOverlayEvent$Phase;
       4: getstatic     #96                 // Field net/labymod/api/event/events/client/gui/RenderGameOverlayEvent$Phase.POST:Lnet/labymod/api/event/events/client/gui/RenderGameOverlayEvent$Phase;
       7: if_acmpeq     11
      10: return
      11: invokestatic  #50                 // Method djz.C:()Ldjz;
      14: astore_2
      15: aload_2
      16: getfield      #100                // Field djz.y:Ldot;
      19: ifnull        23
      22: return
      23: aload_2
      24: getfield      #104                // Field djz.s:Ldzm;
      27: ifnonnull     31
      30: return
      31: aload_0
      32: getfield      #42                 // Field config:Ldev/fix85/config/Config;
      35: invokevirtual #108                // Method dev/fix85/config/Config.isCrosshair:()Z
      38: ifeq          57
      41: new           #110                // class dfm
      44: dup
      45: invokespecial #111                // Method dfm."<init>":()V
      48: astore_3
      49: aload_0
      50: getfield      #55                 // Field crosshairHUD:Ldev/fix85/render/CrosshairHealthHUD;
      53: aload_3
      54: invokevirtual #115                // Method dev/fix85/render/CrosshairHealthHUD.render:(Ldfm;)V
      57: return

  public void loadConfig();
    Code:
       0: aload_0
       1: invokevirtual #126                // Method getConfig:()Lcom/google/gson/JsonObject;
       4: ldc           #128                // String crosshair
       6: invokevirtual #134                // Method com/google/gson/JsonObject.has:(Ljava/lang/String;)Z
       9: ifeq          31
      12: aload_0
      13: getfield      #42                 // Field config:Ldev/fix85/config/Config;
      16: aload_0
      17: invokevirtual #126                // Method getConfig:()Lcom/google/gson/JsonObject;
      20: ldc           #128                // String crosshair
      22: invokevirtual #138                // Method com/google/gson/JsonObject.get:(Ljava/lang/String;)Lcom/google/gson/JsonElement;
      25: invokevirtual #143                // Method com/google/gson/JsonElement.getAsBoolean:()Z
      28: invokevirtual #147                // Method dev/fix85/config/Config.setCrosshairSilent:(Z)V
      31: return

  protected void fillSettings(java.util.List<net.labymod.settings.elements.SettingsElement>);
    Code:
       0: new           #152                // class net/labymod/settings/elements/BooleanElement
       3: dup
       4: ldc           #154                // String HP на прицеле
       6: new           #7                  // class net/labymod/settings/elements/ControlElement$IconData
       9: dup
      10: getstatic     #160                // Field net/labymod/utils/Material.REDSTONE:Lnet/labymod/utils/Material;
      13: invokespecial #163                // Method net/labymod/settings/elements/ControlElement$IconData."<init>":(Lnet/labymod/utils/Material;)V
      16: aload_0
      17: invokedynamic #181,  0            // InvokeDynamic #0:accept:(Ldev/fix85/HealthIndicatorAddon;)Lnet/labymod/utils/Consumer;
      22: aload_0
      23: getfield      #42                 // Field config:Ldev/fix85/config/Config;
      26: invokevirtual #108                // Method dev/fix85/config/Config.isCrosshair:()Z
      29: invokespecial #184                // Method net/labymod/settings/elements/BooleanElement."<init>":(Ljava/lang/String;Lnet/labymod/settings/elements/ControlElement$IconData;Lnet/labymod/utils/Consumer;Z)V
      32: astore_2
      33: aload_2
      34: ldc           #186                // String Показывать HP атакованного игрока под прицелом
      36: invokevirtual #189                // Method net/labymod/settings/elements/BooleanElement.setDescriptionText:(Ljava/lang/String;)V
      39: aload_1
      40: aload_2
      41: invokeinterface #195,  2          // InterfaceMethod java/util/List.add:(Ljava/lang/Object;)Z
      46: pop
      47: return

  public static dev.fix85.HealthIndicatorAddon getInstance();
    Code:
       0: getstatic     #34                 // Field instance:Ldev/fix85/HealthIndicatorAddon;
       3: areturn

  public dev.fix85.config.Config getModConfig();
    Code:
       0: aload_0
       1: getfield      #42                 // Field config:Ldev/fix85/config/Config;
       4: areturn

  public dev.fix85.render.CrosshairHealthHUD getCrosshairHUD();
    Code:
       0: aload_0
       1: getfield      #55                 // Field crosshairHUD:Ldev/fix85/render/CrosshairHealthHUD;
       4: areturn

  private void lambda$fillSettings$0(java.lang.Boolean);
    Code:
       0: aload_0
       1: getfield      #42                 // Field config:Ldev/fix85/config/Config;
       4: aload_1
       5: invokevirtual #209                // Method java/lang/Boolean.booleanValue:()Z
       8: invokevirtual #147                // Method dev/fix85/config/Config.setCrosshairSilent:(Z)V
      11: aload_0
      12: invokevirtual #126                // Method getConfig:()Lcom/google/gson/JsonObject;
      15: ldc           #128                // String crosshair
      17: aload_1
      18: invokevirtual #213                // Method com/google/gson/JsonObject.addProperty:(Ljava/lang/String;Ljava/lang/Boolean;)V
      21: aload_0
      22: invokevirtual #216                // Method saveConfig:()V
      25: return
}
