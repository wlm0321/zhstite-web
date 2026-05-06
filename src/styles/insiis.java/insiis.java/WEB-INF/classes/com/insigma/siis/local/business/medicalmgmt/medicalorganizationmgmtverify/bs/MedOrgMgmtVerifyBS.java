/*    */ package WEB.com.insigma.siis.local.business.medicalmgmt.medicalorganizationmgmtverify.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalorganizationmgmt.bs.MedOrgMgmtDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalorganizationmgmt.entity.Kb01;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalorganizationmgmt.entity.Kf04;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalorganizationmgmt.entity.Kz21;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalorganizationmgmt.entity.Kz24;
/*    */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*    */ import com.lbs.leaf.cp.util.SysUtil;
/*    */ import java.util.List;
/*    */ import net.sf.json.JSONArray;
/*    */ import net.sf.json.JSONObject;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class MedOrgMgmtVerifyBS
/*    */   extends BSSupport
/*    */ {
/*    */   public void doaudit(MedOrgMgmtDTO momdto) throws AppException {
/* 27 */     HBSession sess = HBUtil.getHBSession();
/* 28 */     JSONArray jList = JSONArray.fromObject(momdto.getGrid1Data());
/* 29 */     if (momdto.getAuditflag().equals("1")) {
/* 30 */       for (int i = 0; i < jList.size(); i++) {
/* 31 */         JSONObject jo = jList.getJSONObject(i);
/* 32 */         if (jo.get("check") != null && !jo.get("check").equals("") && jo.getBoolean("check")) {
/* 33 */           Kz21 kz21 = (Kz21)sess.createQuery("from Kz21 where aaz106=" + jo.getString("aaz106")).uniqueResult();
/* 34 */           Kb01 kb01 = (Kb01)sess.createQuery("from Kb01 where aaz107=" + kz21.getAaz107()).uniqueResult();
/* 35 */           if (kb01 != null) {
/* 36 */             sess.delete(kb01);
/*    */           }
/* 38 */           kz21.setAae016("1");
/* 39 */           kz21.setAae015(HBUtil.getSysdate());
/* 40 */           kz21.setAae014(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 41 */           sess.update(kz21);
/* 42 */           Kb01 kb01_new = new Kb01();
/* 43 */           CopyIgnoreProperty.copy(kz21, kb01_new);
/* 44 */           sess.save(kb01_new);
/* 45 */           List<Kf04> kf04list = sess.createQuery("from Kf04 where aaz107='" + kz21.getAaz107() + "'").list();
/* 46 */           for (Kf04 kf04 : kf04list) {
/* 47 */             sess.delete(kf04);
/*    */           }
/* 49 */           List<Kz24> kz24list = sess.createQuery("from Kz24 where aaz106='" + kz21.getAaz106() + "'").list();
/* 50 */           for (Kz24 kz24 : kz24list) {
/* 51 */             Kf04 kf04 = new Kf04();
/* 52 */             CopyIgnoreProperty.copy(kz24, kf04);
/* 53 */             sess.save(kf04);
/*    */           }
/*    */         
/*    */         } 
/*    */       } 
/* 58 */     } else if (momdto.getAuditflag().equals("2")) {
/* 59 */       for (int i = 0; i < jList.size(); i++) {
/* 60 */         JSONObject jo = jList.getJSONObject(i);
/* 61 */         if (jo.get("check") != null && !jo.get("check").equals("") && jo.getBoolean("check")) {
/* 62 */           Kz21 kz21 = (Kz21)sess.createQuery("from Kz21 where aaz106=" + jo.getString("aaz106")).uniqueResult();
/* 63 */           kz21.setAae016("2");
/* 64 */           kz21.setAae015(HBUtil.getSysdate());
/* 65 */           kz21.setAae014(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 66 */           sess.update(kz21);
/*    */         } 
/*    */       } 
/*    */     } 
/*    */   }
/*    */   
/*    */   public List<Kf04> findPersonTypeInfoVerify(Long aaz107, Long aaz106) throws AppException {
/* 73 */     HBSession sess = HBUtil.getHBSession();
/* 74 */     List<Kf04> list = sess.createQuery("select k.eae020,k.aaa138,k.ekf006,k.aae100,k.akb020,k.aae030,k.aaz109 from Kz24 k where k.aaz107 = '" + aaz107 + "'  and k.aaz106='" + aaz106 + "'and eae020 not in('24','29') order by aaa138").list();
/* 75 */     if (list.isEmpty()) {
/* 76 */       throw new AppException("鏌ヨ鏃犺褰?);
/*    */     }
/* 78 */     return list;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\medicalorganizationmgmtverify\bs\MedOrgMgmtVerifyBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
