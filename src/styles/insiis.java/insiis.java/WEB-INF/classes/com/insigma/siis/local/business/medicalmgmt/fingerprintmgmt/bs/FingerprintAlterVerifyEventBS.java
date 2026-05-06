/*    */ package WEB.com.insigma.siis.local.business.medicalmgmt.fingerprintmgmt.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.medicalmgmt.fingerprintmgmt.bs.FingerprintDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.fingerprintmgmt.bs.QueryFingerAlterDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.fingerprintmgmt.entity.Kc11;
/*    */ import com.insigma.siis.local.business.medicalmgmt.fingerprintmgmt.entity.Kc12;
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
/*    */ 
/*    */ 
/*    */ public class FingerprintAlterVerifyEventBS
/*    */   extends BSSupport
/*    */ {
/*    */   private FingerprintDTO fpDTO;
/*    */   
/*    */   public List<?> queryFingerVerify(QueryFingerAlterDTO qfDTO) throws AppException {
/* 36 */     StringBuffer sql = new StringBuffer();
/* 37 */     HBSession sess = HBUtil.getHBSession();
/* 38 */     sql.append("select e.eac001,e.aac003,d.aae044, a.akc190,a.ake023,a.ekc005,a.aae030,a.aae031,b.ekc006,c.ekc007,c.ekc008,b.aaz217,b.eke075,b.eke066,b.ekz023,a.ekz024 from Kci2 a , Kc12 b , Kc10 c, Kb01 d,Ac01 e where a.aaz217=b.aaz217 and b.ekc006=c.ekc006 and a.aaz107=d.aaz107 and a.aac001=e.aac001 and b.aae016='0' and a.ekz017='0'");
/* 39 */     if (!qfDTO.getEac001().equals("")) {
/* 40 */       sql.append(" and e.eac001='" + qfDTO.getEac001() + "'");
/*    */     }
/* 42 */     if (!qfDTO.getAkc190().equals("")) {
/* 43 */       sql.append(" and a.akc190='" + qfDTO.getAkc190() + "'");
/*    */     }
/* 45 */     if (qfDTO.getAaz107() != null) {
/* 46 */       sql.append(" and a.aaz107=" + qfDTO.getAaz107());
/*    */     }
/* 48 */     Query query = sess.createQuery(sql.toString());
/* 49 */     List<?> queryList = query.list();
/* 50 */     return queryList;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Object save(FingerprintDTO fpDTO) throws AppException {
/* 61 */     JSONArray jList = JSONArray.fromObject(fpDTO.getGrid1Data());
/* 62 */     for (int i = 0; i < jList.size(); i++) {
/* 63 */       JSONObject jObj = jList.getJSONObject(i);
/* 64 */       boolean checked = jObj.getBoolean("check");
/* 65 */       if (checked) {
/* 66 */         HBSession sess = HBUtil.getHBSession();
/* 67 */         List<Kc12> kc12List = sess.createQuery("from Kc12 where aae016='0' and aaz217=:aaz217").setLong("aaz217", jObj.getLong("aaz217")).list();
/* 68 */         List<Kc11> kc11List = sess.createQuery("from Kc11 where aaz217=:aaz217").setLong("aaz217", jObj.getLong("aaz217")).list();
/* 69 */         Kc12 kc12 = kc12List.get(0);
/* 70 */         Kc11 kc11 = kc11List.get(0);
/* 71 */         if (fpDTO.getBiaoji().toString().equals("1")) {
/* 72 */           kc12.setAae016("1");
/* 73 */           kc11.setEke066(jObj.getString("eke066"));
/* 74 */           sess.update(kc12);
/* 75 */           sess.update(kc11);
/*    */         } else {
/*    */           
/* 78 */           kc12.setAae016("2");
/* 79 */           sess.update(kc12);
/*    */         } 
/*    */       } 
/*    */     } 
/* 83 */     return null;
/*    */   }
/*    */   
/*    */   public FingerprintDTO getFpDTO() {
/* 87 */     return this.fpDTO;
/*    */   }
/*    */   
/*    */   public void setFpDTO(FingerprintDTO fpDTO) {
/* 91 */     this.fpDTO = fpDTO;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\fingerprintmgmt\bs\FingerprintAlterVerifyEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
