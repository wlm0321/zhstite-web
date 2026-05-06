/*    */ package WEB.com.insigma.siis.local.module.injurymgmt.injuryyearly;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.injury.bs.InjuryYearlyBS;
/*    */ import com.insigma.siis.local.business.injury.bs.InjuryYearlyDTO;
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
/*    */ public class InjuryYearlyVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<?> query(InjuryYearlyDTO redto) throws AppException {
/* 25 */     InjuryYearlyBS aybs = new InjuryYearlyBS();
/* 26 */     return aybs.query(redto);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(InjuryYearlyDTO redto) throws AppException, SQLException {
/* 35 */     InjuryYearlyBS ambs = new InjuryYearlyBS();
/* 36 */     InjuryYearlyDTO redto1 = new InjuryYearlyDTO();
/*    */ 
/*    */     
/* 39 */     JSONArray jList = JSONArray.fromObject(redto.getGrid1Data());
/* 40 */     for (int i = 0; i < jList.size(); i++) {
/* 41 */       JSONObject jObj = jList.getJSONObject(i);
/* 42 */       boolean checked = jObj.getBoolean("check");
/* 43 */       if (checked && 
/* 44 */         !jObj.getString("aka018").equals("2")) {
/*    */         Long aaz002, aaz308;
/*    */         
/* 47 */         if (jObj.getString("ekz002") != null && !jObj.getString("ekz002").equals("null")) {
/* 48 */           HBSession sess = HBUtil.getHBSession();
/* 49 */           List<Kf27> kf27list = sess.createQuery(" from Kf27 where ekz002=" + jObj.getString("ekz002")).list();
/* 50 */           Kf27 kf27 = kf27list.get(0);
/* 51 */           sess.delete(kf27);
/*    */         } 
/*    */         
/*    */         try {
/* 55 */           aaz002 = BusinessLogBS.initializeBusLog("L10012", "2");
/* 56 */           aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "KF27");
/* 57 */         } catch (Exception e) {
/* 58 */           throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*    */         } 
/* 60 */         redto1.setAaz107(Long.valueOf(jObj.getLong("aaz107")));
/* 61 */         redto1.setAae030(jObj.getString("aae030"));
/* 62 */         redto1.setAae031(jObj.getString("aae031"));
/* 63 */         redto1.setAkb020(jObj.getString("akb020"));
/* 64 */         redto1.setAka028(redto.getAka028());
/*    */         
/* 66 */         redto1.setAaz002(aaz002);
/* 67 */         redto1.setAaz308(aaz308);
/* 68 */         redto1.setAae030(redto1.getAae030().replace("-", ""));
/* 69 */         redto1.setAae031(redto1.getAae031().replace("-", ""));
/*    */         
/* 71 */         ambs.save(redto1);
/*    */       } 
/*    */     } 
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
/*    */   public List allocateYearlyList(InjuryYearlyDTO redto) throws AppException {
/* 85 */     InjuryYearlyBS ambs = new InjuryYearlyBS();
/* 86 */     return ambs.allocateYearlyList(redto);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\injurymgmt\injuryyearly\InjuryYearlyVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
