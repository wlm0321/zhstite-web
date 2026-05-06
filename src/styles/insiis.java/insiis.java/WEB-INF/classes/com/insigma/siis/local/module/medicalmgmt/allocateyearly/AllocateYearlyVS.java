/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.allocateyearly;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalexpensesallocatemgmt.bs.AllocateYearlyBS;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalexpensesallocatemgmt.bs.ReimburseEspeciallyDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalexpensesallocatemgmt.entity.Kf27;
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
/*    */ public class AllocateYearlyVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<?> query(ReimburseEspeciallyDTO redto) throws AppException {
/* 26 */     AllocateYearlyBS aybs = new AllocateYearlyBS();
/* 27 */     return aybs.query(redto);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(ReimburseEspeciallyDTO redto) throws AppException, SQLException {
/* 37 */     AllocateYearlyBS ambs = new AllocateYearlyBS();
/* 38 */     ReimburseEspeciallyDTO redto1 = new ReimburseEspeciallyDTO();
/*    */ 
/*    */     
/* 41 */     JSONArray jList = JSONArray.fromObject(redto.getGrid1Data());
/* 42 */     for (int i = 0; i < jList.size(); i++) {
/* 43 */       JSONObject jObj = jList.getJSONObject(i);
/* 44 */       boolean checked = jObj.getBoolean("check");
/* 45 */       if (checked && 
/* 46 */         !jObj.getString("aka018").equals("3")) {
/*    */         Long aaz002, aaz308;
/*    */         
/* 49 */         if (jObj.getString("ekz002") != "null" && !jObj.getString("ekz002").equals(null)) {
/* 50 */           HBSession sess = HBUtil.getHBSession();
/* 51 */           List<Kf27> kf27list = sess.createQuery(" from Kf27 where ekz002=" + jObj.getString("ekz002")).list();
/* 52 */           Kf27 kf27 = kf27list.get(0);
/* 53 */           sess.delete(kf27);
/*    */         } 
/*    */         try {
/* 56 */           aaz002 = BusinessLogBS.initializeBusLog("K10032", "2");
/* 57 */           aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "KF27");
/* 58 */         } catch (Exception e) {
/* 59 */           throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*    */         } 
/* 61 */         redto1.setAaz107(Long.valueOf(jObj.getLong("aaz107")));
/* 62 */         redto1.setAae030(redto.getAae030());
/* 63 */         redto1.setAae031(redto.getAae031());
/* 64 */         redto1.setAkb020(jObj.getString("akb020"));
/* 65 */         redto1.setAka028(redto.getAka028());
/* 66 */         redto1.setAaz002(aaz002);
/* 67 */         redto1.setAaz308(aaz308);
/* 68 */         redto1.setAae030(redto1.getAae030().replace("-", ""));
/* 69 */         redto1.setAae031(redto1.getAae031().replace("-", ""));
/* 70 */         ambs.save(redto1);
/*    */       } 
/*    */     } 
/*    */   }
/*    */   public List<?> allocateYearlyList(ReimburseEspeciallyDTO redto) throws AppException {
/* 75 */     AllocateYearlyBS ambs = new AllocateYearlyBS();
/* 76 */     return ambs.allocateYearlyList(redto);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\allocateyearly\AllocateYearlyVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
