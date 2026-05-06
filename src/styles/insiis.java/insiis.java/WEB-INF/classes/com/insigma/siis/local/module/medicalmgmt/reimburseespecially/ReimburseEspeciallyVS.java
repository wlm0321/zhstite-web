/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.reimburseespecially;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.print.PrintManager;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalexpensesallocatemgmt.bs.ReimburseEspeciallyBS;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalexpensesallocatemgmt.bs.ReimburseEspeciallyDTO;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ReimburseEspeciallyVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<?> query(ReimburseEspeciallyDTO redto) throws AppException {
/* 30 */     ReimburseEspeciallyBS rebs = new ReimburseEspeciallyBS();
/* 31 */     return rebs.query(redto);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(ReimburseEspeciallyDTO redto) throws AppException, SQLException {
/* 43 */     ReimburseEspeciallyBS rebs = new ReimburseEspeciallyBS();
/* 44 */     ReimburseEspeciallyDTO redto1 = new ReimburseEspeciallyDTO();
/*    */ 
/*    */     
/* 47 */     JSONArray jList = JSONArray.fromObject(redto.getGrid1Data());
/* 48 */     for (int i = 0; i < jList.size(); i++) {
/* 49 */       JSONObject jObj = jList.getJSONObject(i);
/* 50 */       boolean checked = jObj.getBoolean("check");
/* 51 */       if (checked) {
/*    */         Long aaz002, aaz308; try {
/* 53 */           aaz002 = BusinessLogBS.initializeBusLog("K10031", "2");
/* 54 */           aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "KFZ1");
/* 55 */         } catch (Exception e) {
/* 56 */           throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*    */         } 
/* 58 */         redto1.setAaz107(Long.valueOf(jObj.getLong("aaz107")));
/* 59 */         redto1.setAae030(jObj.getString("aae030"));
/* 60 */         redto1.setAae031(jObj.getString("aae031"));
/* 61 */         redto1.setAaz002(aaz002);
/* 62 */         redto1.setAaz308(aaz308);
/* 63 */         rebs.save(redto1);
/* 64 */         String aae030 = redto1.getAae030().replace("-", "");
/* 65 */         String aae031 = redto1.getAae031().replace("-", "");
/* 66 */         PrintManager.addBillPrint("YW03010010", "", "AAE030 " + aae030 + " AAE031 " + aae031 + " AAZ107 " + redto1.getAaz107() + " EKA024 1", true, 0);
/*    */       } 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\reimburseespecially\ReimburseEspeciallyVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
