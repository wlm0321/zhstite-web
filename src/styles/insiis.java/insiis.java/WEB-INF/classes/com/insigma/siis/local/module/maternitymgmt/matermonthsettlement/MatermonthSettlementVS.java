/*    */ package WEB.com.insigma.siis.local.module.maternitymgmt.matermonthsettlement;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.maternity.bs.MatermonthSettlementBS;
/*    */ import com.insigma.siis.local.business.maternity.bs.MatermonthSettlementDTO;
/*    */ import java.sql.SQLException;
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
/*    */ public class MatermonthSettlementVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<?> query(MatermonthSettlementDTO amdto) throws AppException {
/* 23 */     MatermonthSettlementBS ambs = new MatermonthSettlementBS();
/* 24 */     return ambs.query(amdto);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(MatermonthSettlementDTO amdto) throws AppException, SQLException {
/* 33 */     MatermonthSettlementBS ambs = new MatermonthSettlementBS();
/* 34 */     MatermonthSettlementDTO amdto1 = new MatermonthSettlementDTO();
/*    */ 
/*    */     
/* 37 */     JSONArray jList = JSONArray.fromObject(amdto.getGrid1Data());
/* 38 */     for (int i = 0; i < jList.size(); i++) {
/* 39 */       JSONObject jObj = jList.getJSONObject(i);
/* 40 */       boolean checked = jObj.getBoolean("check");
/* 41 */       if (checked) {
/*    */         Long aaz002, aaz308; try {
/* 43 */           aaz002 = BusinessLogBS.initializeBusLog("M10004", "2");
/* 44 */           aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "KF20");
/* 45 */         } catch (Exception e) {
/* 46 */           throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*    */         } 
/* 48 */         amdto1.setAaz107(Long.valueOf(jObj.getLong("aaz107")));
/* 49 */         amdto1.setAae030(jObj.getString("aae030"));
/* 50 */         amdto1.setAae031(jObj.getString("aae031"));
/* 51 */         amdto1.setAaz002(aaz002);
/* 52 */         amdto1.setAaz308(aaz308);
/* 53 */         amdto1.setEae020(amdto.getEae020());
/* 54 */         amdto1.setAka028(amdto.getAka028());
/* 55 */         amdto1.setFlag(amdto.getFlag());
/* 56 */         ambs.save(amdto1);
/* 57 */         String aae030 = amdto1.getAae030().replace("-", "");
/* 58 */         String str1 = amdto1.getAae031().replace("-", "");
/*    */       } 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\maternitymgmt\matermonthsettlement\MatermonthSettlementVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
