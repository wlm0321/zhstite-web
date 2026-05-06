/*    */ package WEB.com.insigma.siis.local.business.common.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.common.bs.FeereleasecalVerifyBSDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.common.entity.Kcic;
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
/*    */ public class FeereleasecalVerifyBS
/*    */   extends BSSupport
/*    */ {
/*    */   public List<?> queryByType(String eke054, String eaz002) throws AppException {
/* 32 */     HBSession sess = HBUtil.getHBSession();
/* 33 */     StringBuffer sql = new StringBuffer();
/* 34 */     sql.append("select a.eac001,a.aac003,b.aab004,k.akc021,k.eke083,k.eke084,k.aaz308 from Ac01 a,Ae10 b,Kcic k where a.aac001 = k.aac001 and k.aaz001 = b.aaz001 and k.akc021 like '4%'");
/*    */     
/* 36 */     if (!eke054.equals("")) {
/* 37 */       sql.append("  and k.eke054 = '" + eke054 + "'");
/*    */     }
/* 39 */     if (!eaz002.equals("")) {
/* 40 */       sql.append("  and k.eaz002 = '" + eaz002 + "'");
/*    */     }
/* 42 */     Query query = sess.createQuery(sql.toString());
/* 43 */     List<?> queryList = query.list();
/* 44 */     if (queryList.size() < 0) {
/* 45 */       throw new AppException("娌℃湁淇℃伅锛?);
/*    */     }
/* 47 */     return queryList;
/*    */   }
/*    */ 
/*    */   
/*    */   public void saveVerify(FeereleasecalVerifyBSDTO bsdto) throws AppException {
/* 52 */     HBSession sess = HBUtil.getHBSession();
/* 53 */     String eaz003 = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 54 */     Date eaz004 = HBUtil.getSysdate();
/* 55 */     String falg = bsdto.getFalg();
/* 56 */     JSONArray jList = JSONArray.fromObject(bsdto.getGrid1Data());
/* 57 */     if (falg.equals(Long.toString(1L))) {
/* 58 */       for (int i = 0; i < jList.size(); i++) {
/* 59 */         JSONObject jo = jList.getJSONObject(i);
/* 60 */         if (!jo.get("check").equals("") && jo.getBoolean("check")) {
/* 61 */           Kcic kcic = new Kcic();
/* 62 */           kcic = (Kcic)sess.load(Kcic.class, 
/* 63 */               Long.valueOf(jList.getJSONObject(i).getLong("aaz308")));
/* 64 */           kcic.setEaz002(Long.toString(1L));
/* 65 */           kcic.setEaz003(eaz003);
/* 66 */           kcic.setEaz004(eaz004);
/* 67 */           kcic.setAae016("0");
/* 68 */           sess.update(kcic);
/*    */         } 
/*    */       } 
/*    */     } else {
/* 72 */       for (int i = 0; i < jList.size(); i++) {
/* 73 */         JSONObject jo = jList.getJSONObject(i);
/* 74 */         if (jo.get("check") != null || jo.getBoolean("check")) {
/* 75 */           Kcic kcic = new Kcic();
/* 76 */           kcic = (Kcic)sess.load(Kcic.class, 
/* 77 */               Long.valueOf(jList.getJSONObject(i).getLong("aaz308")));
/* 78 */           kcic.setEaz002(null);
/* 79 */           kcic.setEaz003(eaz003);
/* 80 */           kcic.setEaz004(eaz004);
/* 81 */           sess.update(kcic);
/*    */         } 
/*    */       } 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\common\bs\FeereleasecalVerifyBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
