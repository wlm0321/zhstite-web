/*    */ package WEB.com.insigma.siis.local.module.ruralmedmgmt.ruralmedtownfund;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.ruralmedmgmt.bs.RuralMedFundDTO;
/*    */ import com.insigma.siis.local.business.ruralmedmgmt.bs.RuralMedTownFundBS;
/*    */ import com.insigma.siis.local.util.DateUtil;
/*    */ import java.util.Date;
/*    */ import java.util.List;
/*    */ import net.sf.json.JSONArray;
/*    */ import net.sf.json.JSONObject;
/*    */ 
/*    */ public class RuralMedTownFundVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<RuralMedFundDTO> getRuralMedTownFund(String eab009) throws AppException {
/* 17 */     RuralMedTownFundBS bs = new RuralMedTownFundBS();
/* 18 */     return bs.getRuralMedTownFund(eab009);
/*    */   }
/*    */   
/*    */   public void save(RuralMedFundDTO dto) throws AppException {
/* 22 */     RuralMedTownFundBS bs = new RuralMedTownFundBS();
/* 23 */     Date aae079 = dto.getAae079();
/* 24 */     JSONArray jList = JSONArray.fromObject(dto.getAc46Data());
/* 25 */     Long aae001 = Long.valueOf(DateUtil.sysDateToNum().longValue() / 10000L);
/* 26 */     for (int i = 0; i < jList.size(); i++) {
/* 27 */       JSONObject jObj = jList.getJSONObject(i);
/* 28 */       boolean checked = jObj.getBoolean("check");
/* 29 */       if (checked) {
/* 30 */         String eab009 = jObj.getString("eab009");
/* 31 */         bs.save(eab009, aae001, aae079);
/*    */       } 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\ruralmedmgmt\ruralmedtownfund\RuralMedTownFundVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
