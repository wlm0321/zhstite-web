/*    */ package WEB.com.insigma.siis.local.business.unemployment.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.business.benefitpay.bs.BenefitConfirmItemDTO;
/*    */ import com.insigma.siis.local.business.benefitpay.entity.Ac72;
/*    */ import com.insigma.siis.local.business.benefitpay.entity.Ac73;
/*    */ import com.insigma.siis.local.business.benefitpay.entity.Ac73Id;
/*    */ import com.insigma.siis.local.business.unemployment.bs.BenefitSpecialDTO;
/*    */ import com.insigma.siis.local.business.unemployment.bs.RelationDTO;
/*    */ import com.insigma.siis.local.business.unemployment.entity.Jca1;
/*    */ import java.util.List;
/*    */ import org.hibernate.Query;
/*    */ 
/*    */ public class BenefitSpecialEventBS
/*    */ {
/*    */   private BenefitSpecialDTO benefitSpecialDTO;
/*    */   
/*    */   public List<BenefitConfirmItemDTO> getAc73ItemLst() {
/* 22 */     return this.ac73ItemLst;
/*    */   } private List<BenefitConfirmItemDTO> ac73ItemLst; RelationDTO relationDTO;
/*    */   public void setAc73ItemLst(List<BenefitConfirmItemDTO> ac73ItemLst) {
/* 25 */     this.ac73ItemLst = ac73ItemLst;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean checkUnemploymentReg(Long aac001) throws AppException {
/* 35 */     HBSession sess = HBUtil.getHBSession();
/* 36 */     String queryString = "from Jc20 t where t.aac001=:aac001 order by t.ajc090 desc";
/* 37 */     Query query = sess.createQuery(queryString);
/* 38 */     query.setLong("aac001", aac001.longValue());
/* 39 */     List<?> list = query.list();
/* 40 */     if (list.size() == 0) {
/* 41 */       throw new AppException("姝や汉杩樻湭澶变笟鐧昏");
/*    */     }
/* 43 */     return true;
/*    */   }
/*    */   
/*    */   public Object save() throws AppException {
/* 47 */     Jca1 jca1 = new Jca1();
/* 48 */     BeanUtil.propertyCopy(this.benefitSpecialDTO, jca1);
/* 49 */     HBSession sess = HBUtil.getHBSession();
/* 50 */     sess.save(jca1);
/* 51 */     Ac72 ac72 = new Ac72();
/* 52 */     BeanUtil.propertyCopy(this.relationDTO, ac72);
/* 53 */     sess.save(ac72);
/* 54 */     for (int i = 0; i < this.ac73ItemLst.size(); i++) {
/* 55 */       Ac73 ac73 = new Ac73();
/* 56 */       Ac73Id ac73Id = new Ac73Id();
/* 57 */       ac73Id.setAaa036(((BenefitConfirmItemDTO)this.ac73ItemLst.get(i)).getAaa036());
/* 58 */       ac73Id.setAaz308(this.benefitSpecialDTO.getAaz308());
/* 59 */       ac73.setAae019(((BenefitConfirmItemDTO)this.ac73ItemLst.get(i)).getAae019());
/* 60 */       ac73.setId(ac73Id);
/* 61 */       sess.save(ac73);
/*    */     } 
/* 63 */     return null;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void load(Long aaz308) throws AppException {}
/*    */ 
/*    */   
/*    */   public void audit() throws AppException {}
/*    */ 
/*    */   
/*    */   public BenefitSpecialDTO getUnemploymentBenefitDTO() {
/* 75 */     return this.benefitSpecialDTO;
/*    */   }
/*    */ 
/*    */   
/*    */   public void setUnemploymentBenefitDTO(BenefitSpecialDTO benefitSpecialDTO) {
/* 80 */     this.benefitSpecialDTO = benefitSpecialDTO;
/*    */   }
/*    */   public RelationDTO getRelationDTO() {
/* 83 */     return this.relationDTO;
/*    */   }
/*    */   public void setRelationDTO(RelationDTO relationDTO) {
/* 86 */     this.relationDTO = relationDTO;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\busines\\unemployment\bs\BenefitSpecialEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
