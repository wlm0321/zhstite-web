/*    */ package WEB.com.insigma.siis.local.module.ruralmedmgmt.ruralmedperfund;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.ruralmedmgmt.bs.RuralMedFundDTO;
/*    */ import com.insigma.siis.local.business.ruralmedmgmt.bs.RuralMedPerFundBS;
/*    */ import java.util.Date;
/*    */ import java.util.List;
/*    */ import net.sf.json.JSONArray;
/*    */ import net.sf.json.JSONObject;
/*    */ 
/*    */ public class RuralMedPerFundVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<RuralMedFundDTO> getRuralMedPerFund(Long aac001) throws AppException {
/* 16 */     RuralMedPerFundBS bs = new RuralMedPerFundBS();
/* 17 */     return bs.getRuralMedPerFund(aac001);
/*    */   }
/*    */   
/*    */   public void save(RuralMedFundDTO dto) throws AppException {
/* 21 */     JSONArray jList = JSONArray.fromObject(dto.getAc46Data());
/* 22 */     RuralMedPerFundBS bs = new RuralMedPerFundBS();
/* 23 */     Date aae079 = dto.getAae079();
/* 24 */     for (int i = 0; i < jList.size(); i++) {
/* 25 */       JSONObject jObj = jList.getJSONObject(i);
/* 26 */       boolean checked = jObj.getBoolean("check");
/* 27 */       if (checked) {
/* 28 */         Long eac087 = Long.valueOf(jObj.getLong("eac087"));
/* 29 */         bs.save(eac087, aae079);
/*    */       } 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\ruralmedmgmt\ruralmedperfund\RuralMedPerFundVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
