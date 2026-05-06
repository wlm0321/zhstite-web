/*    */ package WEB.com.insigma.siis.local.module.fundcollection.contrbasetakeeffect;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.fundcollect.bs.ContrBaseTakeEffectBS;
/*    */ import com.insigma.siis.local.util.KeyAndValueDTO;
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
/*    */ public class ContrBaseTakeEffectVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<KeyAndValueDTO<Long, String>> getOrgInfo(Long year) throws AppException {
/* 26 */     ContrBaseTakeEffectBS bs = new ContrBaseTakeEffectBS();
/* 27 */     return bs.getOrgIns(year);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void takeeffectContrBase(Long year, String grid) throws AppException {
/* 37 */     JSONArray jList = JSONArray.fromObject(grid);
/* 38 */     int count = 0;
/* 39 */     for (int i = 0; i < jList.size(); i++) {
/* 40 */       JSONObject jObj = jList.getJSONObject(i);
/* 41 */       boolean checked = jObj.getBoolean("check");
/* 42 */       if (checked) {
/* 43 */         count++;
/* 44 */         Long aaz001 = Long.valueOf(jObj.getLong("aaz001"));
/* 45 */         ContrBaseTakeEffectBS bs = new ContrBaseTakeEffectBS();
/* 46 */         bs.takeeffectContrBase(year, aaz001);
/*    */       } 
/*    */     } 
/* 49 */     if (count == 0)
/* 50 */       throw new AppException("娌℃湁閫変腑瑕佸惎鍔ㄥ勾搴︾即璐瑰熀鏁扮殑鍗曚綅锛?); 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\fundcollection\contrbasetakeeffect\ContrBaseTakeEffectVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
