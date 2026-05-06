/*     */ package WEB.com.insigma.siis.local.business.oldage.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.oldage.bs.BenefitDeadParamDTO;
/*     */ import com.insigma.siis.local.business.oldage.entity.Iaa3;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ public class BenefitDeadParamBS
/*     */   extends BSSupport
/*     */   implements IEvent
/*     */ {
/*     */   List<BenefitDeadParamDTO> iaa3ParamLst;
/*     */   List<Long> delLst;
/*     */   
/*     */   public List<Long> getDelLst() {
/*  23 */     return this.delLst;
/*     */   }
/*     */   public void setDelLst(List<Long> delLst) {
/*  26 */     this.delLst = delLst;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<BenefitDeadParamDTO> retriveDeadParam() throws AppException {
/*  36 */     List<BenefitDeadParamDTO> iaa3Lst = new ArrayList<BenefitDeadParamDTO>();
/*  37 */     List<Iaa3> iaa3Data = HBUtil.getHBSession().createQuery("from Iaa3 t order by t.eac045,t.aae041").list();
/*  38 */     for (int i = 0; i < iaa3Data.size(); i++) {
/*  39 */       BenefitDeadParamDTO benefitDeadParamDTO = new BenefitDeadParamDTO();
/*  40 */       BeanUtil.propertyCopy(iaa3Data.get(i), benefitDeadParamDTO);
/*  41 */       iaa3Lst.add(benefitDeadParamDTO);
/*     */     } 
/*  43 */     return iaa3Lst;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit() throws AppException {}
/*     */ 
/*     */ 
/*     */   
/*     */   public void load(Long aaz308) throws AppException {}
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save() throws AppException {
/*  58 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/*  60 */     for (int i = 0; i < this.iaa3ParamLst.size(); i++) {
/*     */       
/*  62 */       if (((BenefitDeadParamDTO)this.iaa3ParamLst.get(i)).getFlag().longValue() == 0L) {
/*  63 */         Query query = sess.createQuery("select max(t.eaz046) from Iaa3 t");
/*  64 */         Long eaz046 = Long.valueOf(0L);
/*  65 */         if (query.list().size() == 0) {
/*  66 */           eaz046 = Long.valueOf(0L);
/*     */         } else {
/*  68 */           eaz046 = Long.valueOf(String.valueOf(query.list().get(0)));
/*     */         } 
/*  70 */         Iaa3 iaa3 = new Iaa3();
/*  71 */         BeanUtil.propertyCopy(this.iaa3ParamLst.get(i), iaa3);
/*  72 */         iaa3.setEaz046(Long.valueOf(eaz046.longValue() + 1L));
/*  73 */         sess.save(iaa3);
/*     */       } 
/*     */       
/*  76 */       if (((BenefitDeadParamDTO)this.iaa3ParamLst.get(i)).getFlag().longValue() == 2L) {
/*  77 */         Iaa3 iaa3 = (Iaa3)sess.load(Iaa3.class, ((BenefitDeadParamDTO)this.iaa3ParamLst.get(i)).getEaz046());
/*  78 */         iaa3.setEaz046(((BenefitDeadParamDTO)this.iaa3ParamLst.get(i)).getEaz046());
/*  79 */         iaa3.setAae041(((BenefitDeadParamDTO)this.iaa3ParamLst.get(i)).getAae041());
/*  80 */         iaa3.setAae042(((BenefitDeadParamDTO)this.iaa3ParamLst.get(i)).getAae042());
/*  81 */         iaa3.setAic249(((BenefitDeadParamDTO)this.iaa3ParamLst.get(i)).getAic249());
/*  82 */         iaa3.setAic250(((BenefitDeadParamDTO)this.iaa3ParamLst.get(i)).getAic250());
/*  83 */         iaa3.setEac045(((BenefitDeadParamDTO)this.iaa3ParamLst.get(i)).getEac045());
/*  84 */         sess.update(iaa3);
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/*  89 */     if (this.delLst.size() > 0) {
/*  90 */       for (int m = 0; m < this.delLst.size(); m++) {
/*  91 */         Iaa3 iaa3 = (Iaa3)sess.load(Iaa3.class, this.delLst.get(m));
/*  92 */         sess.delete(iaa3);
/*     */       } 
/*     */     }
/*  95 */     return null;
/*     */   }
/*     */   public List<BenefitDeadParamDTO> getIaa3ParamLst() {
/*  98 */     return this.iaa3ParamLst;
/*     */   }
/*     */   public void setIaa3ParamLst(List<BenefitDeadParamDTO> iaa3ParamLst) {
/* 101 */     this.iaa3ParamLst = iaa3ParamLst;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\oldage\bs\BenefitDeadParamBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
