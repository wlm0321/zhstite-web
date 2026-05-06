/*    */ package WEB.com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.bs.PersonalMedicaMonitoringDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.entity.Kc63;
/*    */ import com.insigma.siis.local.util.DateUtil;
/*    */ import com.lbs.leaf.cp.util.SysUtil;
/*    */ import net.sf.json.JSONArray;
/*    */ import net.sf.json.JSONObject;
/*    */ import org.hibernate.SQLQuery;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class PersonalMedicaMonitoringBS
/*    */   extends BSSupport
/*    */ {
/*    */   private Long aaz002;
/*    */   private Long aaz308;
/*    */   
/*    */   public void save(PersonalMedicaMonitoringDTO pdto) throws AppException {
/* 30 */     this.aaz002 = BusinessLogBS.initializeBusLog("K10033", "2");
/*    */     
/* 32 */     HBSession sess = HBUtil.getHBSession();
/* 33 */     JSONArray jList = JSONArray.fromObject(pdto.getgrid1Data());
/* 34 */     for (int i = 0; i < jList.size(); i++) {
/* 35 */       JSONObject jObj = jList.getJSONObject(i);
/* 36 */       if (jObj.getBoolean("check")) {
/* 37 */         pdto.setaac001(jObj.getString("aac001"));
/*    */ 
/*    */         
/* 40 */         String dd = "select count(1) from Kc63 a where a.aac001=" + jObj.getString("aac001") + "and a.eaz026='1' " + 
/* 41 */           " and(  " + 
/*    */           
/* 43 */           "  ( aae030<=" + DateUtil.sysDateToNum() + 
/* 44 */           " and nvl(aae031,99999999)>=" + DateUtil.sysDateToNum() + " )" + 
/*    */           
/* 46 */           " )";
/* 47 */         SQLQuery sQLQuery = sess
/* 48 */           .createSQLQuery(dd);
/* 49 */         if (sQLQuery.list().get(0).toString().equals("0")) {
/*    */ 
/*    */           
/*    */           try {
/*    */ 
/*    */             
/* 55 */             this.aaz308 = BusinessLogBS.initializeBusEvent(this.aaz002, "KCT4");
/* 56 */           } catch (Exception e) {
/* 57 */             throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*    */           } 
/* 59 */           Kc63 kc63 = new Kc63();
/* 60 */           kc63.setAac001(Long.valueOf(Long.parseLong(jObj.getString("aac001"))));
/* 61 */           kc63.setAaz308(this.aaz308);
/* 62 */           kc63.setAaz002(this.aaz002);
/* 63 */           kc63.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 64 */           kc63.setAae036(HBUtil.getSysdate());
/* 65 */           kc63.setEae020("0");
/* 66 */           kc63.setEaz027("1");
/* 67 */           kc63.setEaz026("1");
/* 68 */           kc63.setEaa033(HBUtil.getSysdate());
/* 69 */           kc63.setAae030(DateUtil.sysDateToNum());
/* 70 */           sess.save(kc63);
/*    */         } 
/*    */       } 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\medicalbenefitapplymgmt\bs\PersonalMedicaMonitoringBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
