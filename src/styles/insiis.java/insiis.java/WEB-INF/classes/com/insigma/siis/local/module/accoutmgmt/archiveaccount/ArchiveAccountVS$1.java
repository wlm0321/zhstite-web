/*    */ package WEB.com.insigma.siis.local.module.accoutmgmt.archiveaccount;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.accountmanage.entity.Ic02;
/*    */ import com.insigma.siis.local.business.common.bs.Aa1aBS;
/*    */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*    */ import com.insigma.siis.local.module.accoutmgmt.archiveaccount.ArchiveAccountVS;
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
/*    */ final class null
/*    */   implements IEventAudit
/*    */ {
/*    */   public void eventAudit(Long aaz308, String aaz309) throws AppException {
/* 29 */     HBSession sess = HBUtil.getHBSession();
/* 30 */     JSONArray jList = JSONArray.fromObject(Aa1aBS.getForm(aaz002, aaz308).getJson());
/* 31 */     for (int i = 0; i < jList.size(); i++) {
/* 32 */       JSONObject jObj = jList.getJSONObject(i);
/* 33 */       String flag = jObj.getString("flag");
/* 34 */       if ("update".equalsIgnoreCase(flag)) {
/* 35 */         Long aaz117 = Long.valueOf(jObj.getLong("aaz117"));
/* 36 */         String eac040 = jObj.getString("eac040");
/* 37 */         Ic02 ic02 = (Ic02)sess.get(Ic02.class, aaz117);
/* 38 */         if (!eac040.equalsIgnoreCase(ic02.getEac040())) {
/* 39 */           ic02.setEac040(eac040);
/* 40 */           sess.update(ic02);
/*    */         } 
/*    */       } 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\accoutmgmt\archiveaccount\ArchiveAccountVS$1.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
