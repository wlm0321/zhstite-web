/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.chxmonthlyverify;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.medicalmgmt.chxmonthlyverify.ChxmonthlyverifyBS;
/*    */ import com.insigma.siis.local.business.medicalmgmt.chxmonthlyverify.ChxmonthlyverifyDTO;
/*    */ import java.math.BigDecimal;
/*    */ import java.sql.SQLException;
/*    */ import java.util.List;
/*    */ import net.sf.json.JSONArray;
/*    */ import net.sf.json.JSONObject;
/*    */ 
/*    */ 
/*    */ public class ChxmonthlyverifyVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<?> query(String aae002_str, String aae002_end, String akb020) throws AppException {
/* 18 */     ChxmonthlyverifyBS bs = new ChxmonthlyverifyBS();
/* 19 */     return bs.query(aae002_str, aae002_end, akb020);
/*    */   }
/*    */   
/*    */   public void Save(ChxmonthlyverifyDTO dto) throws AppException, SQLException {
/* 23 */     ChxmonthlyverifyBS bs = new ChxmonthlyverifyBS();
/* 24 */     JSONArray jList = JSONArray.fromObject(dto.getSaveData());
/* 25 */     for (int i = 0; i < jList.size(); i++) {
/* 26 */       JSONObject jObj = jList.getJSONObject(i);
/* 27 */       boolean checked = jObj.getBoolean("check");
/* 28 */       if (checked) {
/* 29 */         ChxmonthlyverifyDTO newdto = new ChxmonthlyverifyDTO();
/* 30 */         newdto.setId(String.valueOf(jObj.getString("id")));
/* 31 */         newdto.setAae002(Long.valueOf(jObj.getString("aae002")));
/* 32 */         newdto.setAkb020(String.valueOf(jObj.getString("akb020")));
/* 33 */         newdto.setAaz272(BigDecimal.valueOf(Long.valueOf(jObj.getString("aaz272")).longValue()));
/* 34 */         bs.Save(newdto);
/*    */       } 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\chxmonthlyverify\ChxmonthlyverifyVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
