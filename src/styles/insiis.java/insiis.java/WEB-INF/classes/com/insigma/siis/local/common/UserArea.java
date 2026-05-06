/*    */ package WEB.com.insigma.siis.local.common;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.comm.CodeManager;
/*    */ import com.insigma.siis.local.common.EnumArea;
/*    */ import com.lbs.leaf.cp.util.SysUtil;
/*    */ import java.util.HashMap;
/*    */ import java.util.Map;
/*    */ import java.util.Set;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class UserArea
/*    */ {
/*    */   private static Map<String, Map<String, Set<String>>> user;
/*    */   
/*    */   static {
/* 20 */     if (user == null) {
/* 21 */       user = new HashMap<String, Map<String, Set<String>>>();
/*    */     }
/*    */   }
/*    */ 
/*    */   
/*    */   public static void setUserArea(String userid, Map<String, Set<String>> u) {
/* 27 */     user.put(userid, u);
/*    */   }
/*    */ 
/*    */   
/*    */   public static Map<String, Set<String>> getUserArea() throws AppException {
/* 32 */     String userid = null;
/*    */     try {
/* 34 */       userid = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 35 */     } catch (Exception e) {
/* 36 */       throw new AppException("鐧婚檰瓒呮椂,璇烽噸鏂扮櫥闄?");
/*    */     } 
/* 38 */     if (userid == null)
/* 39 */       throw new AppException("鐧婚檰瓒呮椂,璇烽噸鏂扮櫥闄?"); 
/* 40 */     if (user.containsKey(userid))
/* 41 */       return user.get(userid); 
/* 42 */     return null;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static boolean isUserArea(EnumArea enumarea, String aaa103) throws AppException {
/* 54 */     if (aaa103 == null || "".equals(aaa103))
/* 55 */       return true; 
/* 56 */     Map<String, Set<String>> map = getUserArea();
/* 57 */     if (map == null || map.isEmpty())
/* 58 */       throw new AppException("鎮ㄦ病鏈夊姙鐞哰" + CodeManager.getValueByCode(enumarea.name(), aaa103) + "]鐨勫尯鍩熸潈闄愶紒"); 
/* 59 */     if (!map.containsKey(enumarea.name()))
/*    */     {
/* 61 */       throw new AppException("鎮ㄦ病鏈夊姙鐞哰" + CodeManager.getValueByCode(enumarea.name(), aaa103) + "]鐨勫尯鍩熸潈闄愶紒"); } 
/* 62 */     if (!((Set)map.get(enumarea.name())).contains(aaa103))
/* 63 */       throw new AppException("鎮ㄦ病鏈夊姙鐞哰" + CodeManager.getValueByCode(enumarea.name(), aaa103) + "]鐨勫尯鍩熸潈闄愶紒"); 
/* 64 */     return true;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static boolean isUserArea2(EnumArea enumarea, String aaa103) throws AppException {
/* 75 */     if (aaa103 == null || "".equals(aaa103))
/* 76 */       return true; 
/* 77 */     Map<String, Set<String>> map = getUserArea();
/* 78 */     if (map == null || map.isEmpty())
/* 79 */       throw new AppException("鎮ㄦ病鏈夊姙鐞哰" + CodeManager.getValueByCode(enumarea.name(), aaa103) + "]鐨勫尯鍩熸潈闄愶紒"); 
/* 80 */     if (!map.containsKey(enumarea.name())) {
/* 81 */       return true;
/*    */     }
/* 83 */     if (((Set)map.get("AAB301")).contains("330400"))
/* 84 */       return true; 
/* 85 */     if (!((Set)map.get(enumarea.name())).contains(aaa103))
/* 86 */       throw new AppException("鎮ㄦ病鏈夊姙鐞哰" + CodeManager.getValueByCode(enumarea.name(), aaa103) + "]鐨勫尯鍩熸潈闄愶紒"); 
/* 87 */     return true;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\common\UserArea.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
