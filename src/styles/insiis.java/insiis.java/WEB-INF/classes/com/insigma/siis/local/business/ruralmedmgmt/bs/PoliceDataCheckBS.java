/*    */ package WEB.com.insigma.siis.local.business.ruralmedmgmt.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.ruralmedmgmt.entity.Ac06;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ import net.sf.json.JSONArray;
/*    */ import net.sf.json.JSONObject;
/*    */ import org.hibernate.Query;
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
/*    */ public class PoliceDataCheckBS
/*    */   extends BSSupport
/*    */ {
/*    */   public List<String> check(String grid) throws AppException {
/* 29 */     HBSession sess = HBUtil.getHBSession();
/* 30 */     List<String> list = new ArrayList<String>();
/* 31 */     JSONArray jList = JSONArray.fromObject(grid);
/* 32 */     for (int i = 0; i < jList.size(); i++) {
/* 33 */       JSONObject jObj = jList.getJSONObject(i);
/* 34 */       String aae135 = jObj.getString("aae135");
/* 35 */       String aac003 = jObj.getString("aac003");
/* 36 */       Query queryAc06 = sess.createQuery("from Ac06 a where a.aae135=:aae135");
/* 37 */       queryAc06.setString("aae135", aae135);
/* 38 */       if (queryAc06.list().size() <= 0) {
/* 39 */         String checkresult = "娌℃湁璇ヤ汉鍛樹俊鎭?;
/* 40 */         list.add(checkresult);
/*    */       } else {
/*    */         
/* 43 */         Ac06 ac06 = queryAc06.list().get(0);
/* 44 */         if (!aac003.equals(ac06.getAac003())) {
/* 45 */           String checkresult = "浜哄憳濮撳悕鍑洪敊";
/* 46 */           list.add(checkresult);
/*    */         } else {
/*    */           
/* 49 */           String checkresult = "姝ｇ‘";
/* 50 */           list.add(checkresult);
/*    */         } 
/*    */       } 
/*    */     } 
/* 54 */     return list;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\ruralmedmgmt\bs\PoliceDataCheckBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
