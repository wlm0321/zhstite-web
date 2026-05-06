/*    */ package WEB.com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.ReimburseVerifySYDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.entity.Kc01;
/*    */ import java.util.List;
/*    */ import net.sf.json.JSONArray;
/*    */ import net.sf.json.JSONObject;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ReimburseVerifySYBS
/*    */   extends BSSupport
/*    */ {
/*    */   public Object save(ReimburseVerifySYDTO indto) throws Exception {
/* 44 */     JSONArray jList = JSONArray.fromObject(indto.getKc01gridData());
/* 45 */     String biaoji = indto.getBiaoji();
/* 46 */     if (biaoji == null || biaoji.equals("")) {
/* 47 */       throw new AppException("鏍囪涓虹┖");
/*    */     }
/* 49 */     for (int i = 0; i < jList.size(); i++) {
/* 50 */       JSONObject jObj = jList.getJSONObject(i);
/* 51 */       boolean checked = jObj.getBoolean("check");
/* 52 */       HBSession sess = HBUtil.getHBSession();
/* 53 */       if (checked) {
/* 54 */         List<Kc01> kc01List = sess.createQuery("from Kc01 where ekc001=:ekc001")
/* 55 */           .setLong("ekc001", jObj.getLong("ekc001")).list();
/* 56 */         if (kc01List.size() > 0) {
/* 57 */           Kc01 kc01 = kc01List.get(0);
/* 58 */           if (biaoji.equals("2")) {
/* 59 */             kc01.setAae016("2");
/* 60 */           } else if (biaoji.equals("1")) {
/* 61 */             kc01.setAae016("1");
/*    */           } 
/*    */           
/* 64 */           sess.update(kc01);
/*    */         } 
/*    */       } 
/*    */     } 
/*    */     
/* 69 */     return null;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\reimburseexpensemgmt\bs\ReimburseVerifySYBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
