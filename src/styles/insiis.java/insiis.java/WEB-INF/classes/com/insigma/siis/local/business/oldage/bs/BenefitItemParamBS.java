/*     */ package WEB.com.insigma.siis.local.business.oldage.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Aa17;
/*     */ import com.insigma.siis.local.business.oldage.bs.BenefitItemParamDTO;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public class BenefitItemParamBS
/*     */   extends BSSupport
/*     */   implements IEvent {
/*     */   List<BenefitItemParamDTO> AA17ParamLst;
/*     */   List<String> delLst;
/*     */   
/*     */   public List<String> getDelLst() {
/*  21 */     return this.delLst;
/*     */   }
/*     */   public void setDelLst(List<String> delLst) {
/*  24 */     this.delLst = delLst;
/*     */   }
/*     */   
/*     */   public List<BenefitItemParamDTO> getAA17ParamLst() {
/*  28 */     return this.AA17ParamLst;
/*     */   }
/*     */   public void setAA17ParamLst(List<BenefitItemParamDTO> paramLst) {
/*  31 */     this.AA17ParamLst = paramLst;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<BenefitItemParamDTO> retriveBenefitItemParam() throws AppException {
/*  40 */     List<BenefitItemParamDTO> aa17Lst = new ArrayList<BenefitItemParamDTO>();
/*  41 */     List<Aa17> aa17Data = HBUtil.getHBSession().createQuery("from Aa17 t order by t.aaa036,t.aae140,t.eae003,t.eae004,t.eae005").list();
/*  42 */     for (int i = 0; i < aa17Data.size(); i++) {
/*  43 */       BenefitItemParamDTO benefitItemParamDTO = new BenefitItemParamDTO();
/*  44 */       BeanUtil.propertyCopy(aa17Data.get(i), benefitItemParamDTO);
/*  45 */       aa17Lst.add(benefitItemParamDTO);
/*     */     } 
/*  47 */     return aa17Lst;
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
/*  62 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/*  64 */     for (int i = 0; i < this.AA17ParamLst.size(); i++) {
/*  65 */       if (((BenefitItemParamDTO)this.AA17ParamLst.get(i)).getFlag().longValue() == 0L) {
/*  66 */         Aa17 aa17 = new Aa17();
/*     */         
/*  68 */         aa17.setAaa036(((BenefitItemParamDTO)this.AA17ParamLst.get(i)).getAaa036());
/*  69 */         aa17.setAaa037(((BenefitItemParamDTO)this.AA17ParamLst.get(i)).getAaa037());
/*  70 */         aa17.setAaa157(((BenefitItemParamDTO)this.AA17ParamLst.get(i)).getAaa157());
/*  71 */         aa17.setAae140(((BenefitItemParamDTO)this.AA17ParamLst.get(i)).getAae140());
/*  72 */         aa17.setEae003(((BenefitItemParamDTO)this.AA17ParamLst.get(i)).getEae003());
/*  73 */         aa17.setEae004(((BenefitItemParamDTO)this.AA17ParamLst.get(i)).getEae004());
/*  74 */         aa17.setEae005(((BenefitItemParamDTO)this.AA17ParamLst.get(i)).getEae005());
/*  75 */         aa17.setEae036(((BenefitItemParamDTO)this.AA17ParamLst.get(i)).getEae036());
/*  76 */         aa17.setEae050(((BenefitItemParamDTO)this.AA17ParamLst.get(i)).getEae050());
/*  77 */         sess.save(aa17);
/*     */       } 
/*     */ 
/*     */       
/*  81 */       if (((BenefitItemParamDTO)this.AA17ParamLst.get(i)).getFlag().longValue() == 2L) {
/*  82 */         Aa17 aa17 = (Aa17)sess.load(Aa17.class, ((BenefitItemParamDTO)this.AA17ParamLst.get(i)).getAaa036());
/*  83 */         aa17.setAaa036(((BenefitItemParamDTO)this.AA17ParamLst.get(i)).getAaa036());
/*  84 */         aa17.setAaa037(((BenefitItemParamDTO)this.AA17ParamLst.get(i)).getAaa037());
/*  85 */         aa17.setAaa157(((BenefitItemParamDTO)this.AA17ParamLst.get(i)).getAaa157());
/*  86 */         aa17.setAae140(((BenefitItemParamDTO)this.AA17ParamLst.get(i)).getAae140());
/*  87 */         aa17.setEae003(((BenefitItemParamDTO)this.AA17ParamLst.get(i)).getEae003());
/*  88 */         aa17.setEae004(((BenefitItemParamDTO)this.AA17ParamLst.get(i)).getEae004());
/*  89 */         aa17.setEae005(((BenefitItemParamDTO)this.AA17ParamLst.get(i)).getEae005());
/*  90 */         aa17.setEae036(((BenefitItemParamDTO)this.AA17ParamLst.get(i)).getEae036());
/*  91 */         aa17.setEae050(((BenefitItemParamDTO)this.AA17ParamLst.get(i)).getEae050());
/*  92 */         sess.update(aa17);
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/*  97 */     if (this.delLst.size() > 0) {
/*  98 */       for (int m = 0; m < this.delLst.size(); m++) {
/*  99 */         Aa17 aa17 = (Aa17)sess.load(Aa17.class, this.delLst.get(m));
/* 100 */         sess.delete(aa17);
/*     */       } 
/*     */     }
/* 103 */     return null;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\oldage\bs\BenefitItemParamBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
