/*    */ package WEB.com.insigma.siis.local.module.cooperativemedicalcare.weidaozhanghexiao;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.module.cooperativemedicalcare.weidaozhanghexiao.weidaozhanghexiaoForm;
/*    */ import java.sql.CallableStatement;
/*    */ import java.sql.Connection;
/*    */ import net.sf.json.JSONArray;
/*    */ import net.sf.json.JSONObject;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class weidaozhanghexiaoVS
/*    */   extends VSSupport
/*    */ {
/*    */   public void save(weidaozhanghexiaoForm form) throws AppException {
/* 19 */     String msg = "";
/* 20 */     HBSession session = HBUtil.getHBSession();
/* 21 */     Connection connection = session.connection();
/* 22 */     JSONArray jList = JSONArray.fromObject(form.getSaveData());
/* 23 */     CallableStatement proc = null;
/* 24 */     for (int i = 0; i < jList.size(); i++) {
/* 25 */       JSONObject jObj = jList.getJSONObject(i);
/*    */       try {
/* 27 */         proc = connection.prepareCall("{ call sbp_lfjkbdh_interface_jx.p_hexiaoyl(?,?,?) }");
/* 28 */         proc.setLong(1, jObj.getLong("sblsh"));
/* 29 */         proc.registerOutParameter(2, 4);
/* 30 */         proc.registerOutParameter(3, 12);
/* 31 */         proc.execute();
/* 32 */         Integer ret = Integer.valueOf(proc.getInt(2));
/* 33 */         msg = proc.getString(3);
/* 34 */       } catch (Exception e) {
/* 35 */         throw new AppException(msg, e);
/*    */       } finally {
/*    */         
/*    */         try {
/* 39 */           if (proc != null) {
/* 40 */             proc.close();
/* 41 */             proc = null;
/*    */           }
/*    */         
/* 44 */         } catch (Exception e) {
/* 45 */           System.out.println(e);
/*    */         } 
/*    */       } 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\cooperativemedicalcare\weidaozhanghexiao\weidaozhanghexiaoVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
