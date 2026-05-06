/*    */ package WEB.com.insigma.siis.local.module.fundcollection.lshchange;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.fundcollect.bs.Db04DTO;
/*    */ import com.insigma.siis.local.business.fundcollect.bs.LshChangeBS;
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
/*    */ public class LshChangeVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<Db04DTO> getDb04Info(String eab001, String aae140, Long aae002) throws AppException {
/* 28 */     return (new LshChangeBS()).getDb04Info(eab001, aae140, aae002);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(Db04DTO dto) throws AppException {
/* 36 */     JSONArray jList = JSONArray.fromObject(dto.getDb04Data());
/* 37 */     LshChangeBS bs = new LshChangeBS();
/* 38 */     for (int i = 0; i < jList.size(); i++) {
/* 39 */       JSONObject jObj = jList.getJSONObject(i);
/* 40 */       boolean checked = jObj.getBoolean("check");
/* 41 */       if (checked) {
/* 42 */         Db04DTO dtonew = new Db04DTO();
/* 43 */         dtonew.setId(Long.valueOf(jObj.getLong("id")));
/* 44 */         dtonew.setYwlsh(Long.valueOf(jObj.getLong("ywlsh")));
/* 45 */         bs.setOb04ForChangeDTO(dtonew);
/* 46 */         bs.save();
/*    */       } 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\fundcollection\lshchange\LshChangeVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
