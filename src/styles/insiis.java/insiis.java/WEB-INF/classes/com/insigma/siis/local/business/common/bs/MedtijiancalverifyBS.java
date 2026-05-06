/*    */ package WEB.com.insigma.siis.local.business.common.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.common.bs.MedtijiancalverifyBSDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.reimburseespecialexpensemgmt.entity.Kcid;
/*    */ import com.lbs.leaf.cp.util.SysUtil;
/*    */ import java.util.Date;
/*    */ import java.util.List;
/*    */ import net.sf.json.JSONArray;
/*    */ import net.sf.json.JSONObject;
/*    */ import org.hibernate.Query;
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
/*    */ public class MedtijiancalverifyBS
/*    */   extends BSSupport
/*    */ {
/*    */   public List<?> queryByType(String eke054, String eaz002, String aac001, String akc021) throws AppException {
/* 32 */     HBSession sess = HBUtil.getHBSession();
/* 33 */     StringBuffer sql = new StringBuffer();
/* 34 */     sql.append("select a.eac001,a.aac003,b.aab004,k.akc021,k.eke083,k.eke084,k.aaz308 from Ac01 a,Ae10 b,Kcid k where a.aac001 = k.aac001 and k.aaz001 = b.aaz001 and k.akc021 like '4%'");
/*    */     
/* 36 */     if (!eke054.equals("")) {
/* 37 */       sql.append("  and k.eke054 = '" + eke054 + "'");
/*    */     }
/* 39 */     if (!eaz002.equals("")) {
/* 40 */       sql.append("  and k.eaz002 = '" + eaz002 + "'");
/*    */     }
/*    */     
/* 43 */     if (!aac001.equals("")) {
/* 44 */       sql.append("  and k.aac001 = '" + aac001 + "'");
/*    */     }
/* 46 */     if (!akc021.equals("")) {
/* 47 */       sql.append("  and k.akc021 = '" + akc021 + "'");
/*    */     }
/* 49 */     Query query = sess.createQuery(sql.toString());
/* 50 */     List<?> queryList = query.list();
/* 51 */     if (queryList.size() < 0) {
/* 52 */       throw new AppException("娌℃湁淇℃伅锛?);
/*    */     }
/* 54 */     return queryList;
/*    */   }
/*    */ 
/*    */   
/*    */   public void saveVerify(MedtijiancalverifyBSDTO bsdto) throws AppException {
/* 59 */     HBSession sess = HBUtil.getHBSession();
/* 60 */     String eaz003 = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 61 */     Date eaz004 = HBUtil.getSysdate();
/* 62 */     String falg = bsdto.getFalg();
/* 63 */     JSONArray jList = JSONArray.fromObject(bsdto.getGrid1Data());
/* 64 */     if (falg.equals(Long.toString(1L))) {
/* 65 */       for (int i = 0; i < jList.size(); i++) {
/* 66 */         JSONObject jo = jList.getJSONObject(i);
/* 67 */         if (!jo.get("check").equals("") && jo.getBoolean("check")) {
/* 68 */           Kcid kcid = new Kcid();
/* 69 */           kcid = (Kcid)sess.load(Kcid.class, 
/* 70 */               Long.valueOf(jList.getJSONObject(i).getLong("aaz308")));
/* 71 */           kcid.setEaz002(Long.toString(1L));
/* 72 */           kcid.setEaz003(eaz003);
/* 73 */           kcid.setEaz004(eaz004);
/* 74 */           kcid.setAae016("0");
/* 75 */           sess.update(kcid);
/*    */         } 
/*    */       } 
/*    */     } else {
/* 79 */       for (int i = 0; i < jList.size(); i++) {
/* 80 */         JSONObject jo = jList.getJSONObject(i);
/* 81 */         if (jo.get("check") != null || jo.getBoolean("check")) {
/* 82 */           Kcid kcid = new Kcid();
/* 83 */           kcid = (Kcid)sess.load(Kcid.class, 
/* 84 */               Long.valueOf(jList.getJSONObject(i).getLong("aaz308")));
/* 85 */           kcid.setEaz002(null);
/* 86 */           kcid.setEaz003(eaz003);
/* 87 */           kcid.setEaz004(eaz004);
/* 88 */           sess.update(kcid);
/*    */         } 
/*    */       } 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\common\bs\MedtijiancalverifyBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
