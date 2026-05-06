/*    */ package WEB.com.insigma.siis.local.business.unemployment.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.business.common.entity.Ab01;
/*    */ import com.insigma.siis.local.business.unemployment.bs.InsureTransInDTO;
/*    */ import com.insigma.siis.local.business.unemployment.bs.UnemploymentBenefitConfirmEventBS;
/*    */ import com.insigma.siis.local.business.unemployment.entity.Jca7;
/*    */ import org.hibernate.Query;
/*    */ 
/*    */ public class InsureTransOutEventBS
/*    */   extends BSSupport
/*    */ {
/*    */   InsureTransInDTO insureTransInDTO;
/*    */   
/*    */   public InsureTransInDTO getInsureTransInDTO() {
/* 20 */     return this.insureTransInDTO;
/*    */   }
/*    */   
/*    */   public void setInsureTransInDTO(InsureTransInDTO insureTransInDTO) {
/* 24 */     this.insureTransInDTO = insureTransInDTO;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public InsureTransInDTO retriveInfo(Long aac001) throws AppException {
/* 33 */     HBSession sess = HBUtil.getHBSession();
/* 34 */     Query ac02 = sess.createQuery("from Ac02 t where t.aac001=:aac001 and t.aae140='50' and t.aac008='4'").setLong("aac001", aac001.longValue());
/* 35 */     if (ac02.list().isEmpty()) {
/* 36 */       throw new AppException("璇ヤ汉鍛樻湭缁堟鍙備繚");
/*    */     }
/* 38 */     Query jca7 = sess.createQuery("from Jca7 t where t.aac001=:aac001 and t.eac071 in('2','3')").setLong("aac001", aac001.longValue());
/* 39 */     if (!jca7.list().isEmpty()) {
/* 40 */       throw new AppException("璇ヤ汉鍛樺凡缁忓仛杩囧弬淇濆叧绯昏浆鍑猴紒");
/*    */     }
/* 42 */     this.insureTransInDTO = new InsureTransInDTO();
/* 43 */     int ejc002 = (new UnemploymentBenefitConfirmEventBS()).calcLastBenefit(aac001);
/* 44 */     this.insureTransInDTO.setEjc002(Long.valueOf(ejc002));
/* 45 */     Long aae033 = Long.valueOf(0L);
/* 46 */     Long aaz001 = Long.valueOf(0L);
/* 47 */     Query ac43 = sess.createQuery("select t.aae003 from Ac43 t where t.aac001=:aac001 and t.aae140='50' and t.aae078='1' order by aae002 desc").setLong("aac001", aac001.longValue());
/* 48 */     if (ac43.list().isEmpty()) {
/* 49 */       throw new AppException("鎵句笉鍒扮即璐硅褰?);
/*    */     }
/* 51 */     aae033 = ac43.list().get(0);
/*    */     
/* 53 */     Query jc10 = sess.createQuery("select t.aaz001 from Ac20 t where t.aac001=:aac001 and t.aae140='50'").setLong("aac001", aac001.longValue());
/* 54 */     if (jc10.list().isEmpty()) {
/* 55 */       throw new AppException("鎵句笉鍒拌浜哄憳鐨勫け涓氫俊鎭?);
/*    */     }
/* 57 */     aaz001 = jc10.list().get(0);
/*    */     
/* 59 */     Ab01 ab01 = (Ab01)sess.load(Ab01.class, aaz001);
/* 60 */     this.insureTransInDTO.setEab001(ab01.getAab001());
/* 61 */     this.insureTransInDTO.setAae033(aae033);
/* 62 */     return this.insureTransInDTO;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public Object save() throws AppException {
/* 68 */     HBSession sess = HBUtil.getHBSession();
/* 69 */     Jca7 jca7 = new Jca7();
/* 70 */     BeanUtil.propertyCopy(this.insureTransInDTO, jca7);
/* 71 */     sess.save(jca7);
/*    */     
/* 73 */     return null;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\busines\\unemployment\bs\InsureTransOutEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
