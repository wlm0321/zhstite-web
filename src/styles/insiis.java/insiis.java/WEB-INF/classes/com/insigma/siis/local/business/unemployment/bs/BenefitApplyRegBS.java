/*     */ package WEB.com.insigma.siis.local.business.unemployment.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.unemployment.bs.BenefitApplyRegDTO;
/*     */ import com.insigma.siis.local.business.unemployment.entity.Jca4;
/*     */ import com.insigma.siis.local.business.unemployment.entity.Jca4Id;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class BenefitApplyRegBS
/*     */   implements IEvent
/*     */ {
/*     */   List<BenefitApplyRegDTO> benefitApplyRegDTOLst;
/*     */   
/*     */   public Boolean canApplyReg(Long aac001) throws AppException {
/*  31 */     Long aae002 = (new SysCal()).getOpym();
/*  32 */     Query query = HBUtil.getHBSession().createQuery("from Ac60 t where t.id.aac001=?銆€and t.id.eae003='50' and t.aae116='0'");
/*  33 */     query.setLong(0, aac001.longValue());
/*  34 */     Ac60 ac60 = new Ac60();
/*  35 */     if (!query.list().isEmpty()) {
/*  36 */       ac60 = query.list().get(0);
/*  37 */       if (ac60.getEae008() == null || ac60.getEae008().equals("")) {
/*  38 */         throw new AppException("璇ヤ汉鍛樿繕鏈牳瀹氳繃,璇峰厛鏍稿畾");
/*     */       }
/*     */     } else {
/*  41 */       throw new AppException("璇ヤ汉鍛樹笉鏄け涓氬緟閬囦韩鍙椾汉鍛?);
/*     */     } 
/*  43 */     Query queryReg = HBUtil.getHBSession().createQuery("from Jca4 t where t.id.aac001=?銆€and t.aae002=:aae002");
/*  44 */     queryReg.setLong(0, aac001.longValue());
/*  45 */     queryReg.setLong("aae002", aae002.longValue());
/*  46 */     if (!queryReg.list().isEmpty()) {
/*  47 */       throw new AppException("璇ヤ汉鍛樻湰鏈堝凡缁忕敵棰嗙櫥璁拌繃浜?);
/*     */     }
/*     */     
/*  50 */     Long time = new Long(DateUtil.addMonths((new SysCal()).getPjym().intValue(), 1));
/*  51 */     if (time.longValue() >= ac60.getEae007().longValue() && time.longValue() <= ac60.getEae008().longValue()) {
/*  52 */       return Boolean.valueOf(true);
/*     */     }
/*  54 */     return Boolean.valueOf(false);
/*     */   }
/*     */   public Long retriveAaz159(Long aac001) {
/*  57 */     Long aaz159 = HBUtil.getHBSession().createQuery("select t.aaz159 from Ac60 t where t.id.aac001=:aac001 and t.id.eae003='50'").setLong("aac001", aac001.longValue()).list().get(0);
/*  58 */     return aaz159;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit() throws AppException {
/*  64 */     HBSession sess = HBUtil.getHBSession();
/*  65 */     for (int i = 0; i < this.benefitApplyRegDTOLst.size(); i++) {
/*  66 */       Long aaz308 = ((BenefitApplyRegDTO)this.benefitApplyRegDTOLst.get(i)).getAaz308();
/*  67 */       Long aac001 = ((BenefitApplyRegDTO)this.benefitApplyRegDTOLst.get(i)).getAac001();
/*  68 */       Jca4 jca4 = sess.createQuery("from Jca4 m where m.id.aac001=? and m.id.aaz308=:aaz308 ").setLong("aaz308", aaz308.longValue()).setLong(0, aac001.longValue()).list().get(0);
/*  69 */       jca4.setAae100("1");
/*  70 */       sess.update(jca4);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void load(Long aaz308) throws AppException {
/*  79 */     HBSession sess = HBUtil.getHBSession();
/*  80 */     List<Jca4> jca4Lst = new ArrayList<Jca4>();
/*  81 */     this.benefitApplyRegDTOLst = new ArrayList<BenefitApplyRegDTO>();
/*  82 */     jca4Lst = sess.createQuery("from Jca4 m where m.id.aaz308=:aaz308").setLong("aaz308", aaz308.longValue()).list();
/*  83 */     for (int i = 0; i < jca4Lst.size(); i++) {
/*  84 */       BenefitApplyRegDTO benefitApplyRegDTO = new BenefitApplyRegDTO();
/*  85 */       benefitApplyRegDTO.setAaz308(aaz308);
/*  86 */       benefitApplyRegDTO.setAac001(((Jca4)jca4Lst.get(i)).getId().getAac001());
/*  87 */       BeanUtil.propertyCopy(jca4Lst.get(i), benefitApplyRegDTO);
/*  88 */       this.benefitApplyRegDTOLst.add(benefitApplyRegDTO);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save() throws AppException {
/*  98 */     for (int i = 0; i < this.benefitApplyRegDTOLst.size(); i++) {
/*  99 */       Jca4 jca4 = new Jca4();
/* 100 */       Jca4Id id = new Jca4Id();
/* 101 */       id.setAac001(((BenefitApplyRegDTO)this.benefitApplyRegDTOLst.get(i)).getAac001());
/* 102 */       id.setAaz308(((BenefitApplyRegDTO)this.benefitApplyRegDTOLst.get(i)).getAaz308());
/* 103 */       jca4.setId(id);
/* 104 */       BeanUtil.propertyCopy(this.benefitApplyRegDTOLst.get(i), jca4);
/* 105 */       HBSession sess = HBUtil.getHBSession();
/* 106 */       jca4.setAae100("0");
/* 107 */       sess.save(jca4);
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 184 */     return null;
/*     */   }
/*     */   public List<BenefitApplyRegDTO> getBenefitApplyRegDTOLst() {
/* 187 */     return this.benefitApplyRegDTOLst;
/*     */   }
/*     */   
/*     */   public void setBenefitApplyRegDTOLst(List<BenefitApplyRegDTO> benefitApplyRegDTOLst) {
/* 191 */     this.benefitApplyRegDTOLst = benefitApplyRegDTOLst;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\busines\\unemployment\bs\BenefitApplyRegBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
