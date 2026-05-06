/*    */ package WEB.com.insigma.siis.local.business.injury.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.business.benefitpay.entity.Ac72;
/*    */ import com.insigma.siis.local.business.injury.bs.AdisDTO;
/*    */ import com.insigma.siis.local.business.injury.bs.AdissDTO;
/*    */ import com.insigma.siis.local.business.injury.entity.Lc32;
/*    */ import com.insigma.siis.local.business.injury.entity.Lc35;
/*    */ import com.insigma.siis.local.business.injury.entity.Lc36;
/*    */ import com.insigma.siis.local.util.SysCal;
/*    */ import net.sf.json.JSONArray;
/*    */ import net.sf.json.JSONObject;
/*    */ import org.hibernate.Query;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class AdisBS
/*    */ {
/*    */   private AdissDTO adissdto;
/*    */   
/*    */   public AdissDTO getAdissdto() {
/* 26 */     return this.adissdto;
/*    */   }
/*    */   
/*    */   public void setAdissdto(AdissDTO adissdto) {
/* 30 */     this.adissdto = adissdto;
/*    */   }
/*    */   
/*    */   public AdisDTO query1(AdisDTO dto) throws AppException {
/* 34 */     HBSession session = HBUtil.getHBSession();
/*    */     
/* 36 */     String hql = "from Lc32 a where a.eaz134=:eaz134";
/* 37 */     Query query = session.createQuery(hql);
/* 38 */     query.setLong("eaz134", dto.getEaz134().longValue());
/* 39 */     Lc32 lc32 = (Lc32)query.uniqueResult();
/* 40 */     if (lc32 == null) {
/* 41 */       throw new AppException("璇ュ崟浣嶄笉瀛樺湪锛佽涓庣鐞嗗憳鑱旂郴锛?);
/*    */     }
/* 43 */     BeanUtil.propertyCopy(lc32, dto);
/* 44 */     return dto;
/*    */   }
/*    */   
/*    */   public Object save() throws AppException {
/* 48 */     HBSession sess = HBUtil.getHBSession();
/* 49 */     SysCal syscal = new SysCal();
/* 50 */     Lc35 lc35 = new Lc35();
/* 51 */     BeanUtil.propertyCopy(this.adissdto, lc35);
/* 52 */     sess.save(lc35);
/* 53 */     sess.flush();
/* 54 */     JSONArray jList = JSONArray.fromObject(this.adissdto.getGrid1Data());
/* 55 */     if (jList.size() > 0) {
/* 56 */       for (int i = 0; i < jList.size(); i++) {
/* 57 */         JSONObject jObj = jList.getJSONObject(i);
/* 58 */         if (!jObj.getString("aka020").equals("")) {
/* 59 */           Lc36 lc36 = new Lc36();
/* 60 */           lc36.setAae013(this.adissdto.getAae013());
/* 61 */           lc36.setAae019(Double.valueOf(jObj.getDouble("aae019")));
/* 62 */           lc36.setAaz308(this.adissdto.getAaz308());
/* 63 */           lc36.setAka020(jObj.getString("aka020"));
/* 64 */           lc36.setAkc228(Double.valueOf(jObj.getDouble("akc228")));
/* 65 */           lc36.setAkc401(jObj.getString("akc401"));
/* 66 */           lc36.setAkc402(jObj.getString("akc402"));
/* 67 */           sess.save(lc36);
/*    */         } 
/*    */       } 
/*    */     }
/*    */     
/* 72 */     Ac72 ac72 = new Ac72();
/* 73 */     BeanUtil.propertyCopy(this.adissdto, ac72);
/* 74 */     ac72.setAae145("21");
/* 75 */     sess.save(ac72);
/* 76 */     sess.flush();
/* 77 */     return this.adissdto;
/*    */   }
/*    */ 
/*    */   
/*    */   public void load(Long aaz308) throws AppException {
/* 82 */     HBSession sess = HBUtil.getHBSession();
/* 83 */     Lc35 lc35 = (Lc35)sess.load(Lc35.class, aaz308);
/* 84 */     Ac72 ac72 = (Ac72)sess.load(Ac72.class, aaz308);
/* 85 */     this.adissdto = new AdissDTO();
/* 86 */     BeanUtil.propertyCopy(lc35, this.adissdto);
/* 87 */     BeanUtil.propertyCopy(ac72, this.adissdto);
/*    */   }
/*    */   
/*    */   public void audit() throws AppException {}
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\injury\bs\AdisBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
