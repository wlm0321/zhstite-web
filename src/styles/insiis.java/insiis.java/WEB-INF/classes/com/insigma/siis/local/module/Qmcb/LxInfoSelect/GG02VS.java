/*    */ package WEB.com.insigma.siis.local.module.Qmcb.LxInfoSelect;
/*    */ 
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.qmcbInfoSelect.bs.GG02;
/*    */ import com.insigma.siis.local.business.qmcbInfoSelect.entity.Gg02;
/*    */ import java.util.List;
/*    */ 
/*    */ public class GG02VS
/*    */   extends VSSupport {
/*    */   public void add(String opseno, String functionid, String msg, String ret) {
/* 11 */     Gg02 gg02 = new Gg02();
/* 12 */     gg02.setFunctionid(functionid);
/* 13 */     gg02.setMsg(msg);
/* 14 */     gg02.setOpseno(Long.valueOf(Long.parseLong(opseno)));
/* 15 */     gg02.setRet(ret);
/* 16 */     (new GG02()).add(gg02);
/*    */   }
/*    */   public String sele2(String opseno) {
/* 19 */     String str = "";
/* 20 */     if (opseno != null && !opseno.equals("")) {
/* 21 */       GG02 gg02 = new GG02();
/* 22 */       List<String> li = gg02.sele2(opseno);
/* 23 */       for (int i = 0; i < li.size(); i++) {
/* 24 */         if (i == 0)
/* 25 */         { str = String.valueOf(str) + (String)li.get(i); }
/* 26 */         else { str = String.valueOf(str) + "," + (String)li.get(i); } 
/*    */       } 
/* 28 */     }  return str;
/*    */   }
/*    */   public String sele(String opseno) {
/* 31 */     String str = "";
/* 32 */     if (opseno != null && !opseno.equals("")) {
/* 33 */       GG02 gg02 = new GG02();
/* 34 */       List<String> li = gg02.sele(opseno);
/* 35 */       for (int i = 0; i < li.size(); i++) {
/* 36 */         if (i == 0) {
/* 37 */           if (!((String)li.get(i)).equals("")) {
/* 38 */             str = String.valueOf(str) + (String)li.get(i);
/*    */           }
/* 40 */         } else if (!((String)li.get(i)).equals("")) {
/* 41 */           str = String.valueOf(str) + "," + (String)li.get(i);
/*    */         } 
/*    */       } 
/* 44 */     }  return str;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\Qmcb\LxInfoSelect\GG02VS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
