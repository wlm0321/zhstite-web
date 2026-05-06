/*     */ package WEB.com.insigma.siis.local.business.injury.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.Arith;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.odin.framework.util.DateUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitChangeEventBS;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac72;
/*     */ import com.insigma.siis.local.business.common.bs.YearPolicyParaBS;
/*     */ import com.insigma.siis.local.business.injury.bs.FixOncePayDTO;
/*     */ import com.insigma.siis.local.business.injury.bs.FixOncePaySaveDTO;
/*     */ import com.insigma.siis.local.business.injury.entity.Lc31;
/*     */ import com.insigma.siis.local.business.injury.entity.Lcb2;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ public class FixOncePayBS
/*     */   extends BenefitChangeEventBS implements IEvent {
/*     */   private FixOncePaySaveDTO fixOncePaySaveDTO;
/*     */   
/*     */   public FixOncePaySaveDTO getFixOncePaySaveDTO() {
/*  25 */     return this.fixOncePaySaveDTO;
/*     */   }
/*     */   
/*     */   public void setFixOncePaySaveDTO(FixOncePaySaveDTO fixOncePaySaveDTO) {
/*  29 */     this.fixOncePaySaveDTO = fixOncePaySaveDTO;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<String> getLdsj(Long aac001, Long aaz127) {
/*  38 */     HBSession sess = HBUtil.getHBSession();
/*  39 */     List<String> li = null;
/*  40 */     if (aaz127 == null) {
/*  41 */       String sql = "select to_char(ac20.aae036,'yyyy-mm-dd')||','||ab01.aab001||','||ae10.aab004 from lc31 lc31,ac20 ac20,ab01 ab01,ae10 ae10 where";
/*  42 */       sql = String.valueOf(sql) + " lc31.aaz001=ac20.aaz001 and lc31.aac001=ac20.aac001 and lc31.aaz001=ab01.aaz001 and lc31.aaz001=ae10.aaz001 and ac20.aae140='30' and ac20.aac031='3' ";
/*  43 */       sql = String.valueOf(sql) + " and lc31.aac001=" + aac001 + "order by lc31.aaz127";
/*  44 */       li = sess.createSQLQuery(sql).list();
/*     */     } else {
/*  46 */       String sql = "select to_char(ac20.aae036,'yyyy-mm-dd')||','||ab01.aab001||','||ae10.aab004 from lc31 lc31,ac20 ac20,ab01 ab01,ae10 ae10 where";
/*  47 */       sql = String.valueOf(sql) + " lc31.aaz001=ac20.aaz001 and lc31.aac001=ac20.aac001 and lc31.aaz001=ab01.aaz001 and lc31.aaz001=ae10.aaz001 and ac20.aae140='30' and ac20.aac031='3' ";
/*  48 */       sql = String.valueOf(sql) + " and lc31.aac001=" + aac001 + " and lc31.aaz127=" + aaz127 + " order by lc31.aaz127";
/*  49 */       li = sess.createSQLQuery(sql).list();
/*     */     } 
/*  51 */     return li;
/*     */   }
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
/*     */   public FixOncePayDTO loadBasicMessage(Long aac001, String ldsj, Long aaz127) throws AppException {
/*  65 */     HBSession sess = HBUtil.getHBSession();
/*  66 */     String hql = "from Lc31 lc where lc.aac001=:aac001 and lc.aaz127=:aaz127 and lc.ala040 in ('05','06','07','08','09','10')";
/*  67 */     Query query = sess.createQuery(hql);
/*  68 */     query.setLong("aac001", aac001.longValue());
/*  69 */     query.setLong("aaz127", aaz127.longValue());
/*     */     
/*  71 */     Lc31 lc31 = (Lc31)query.uniqueResult();
/*  72 */     if (lc31 == null) {
/*  73 */       throw new AppException("璇ヤ汉鍛樹笉鏄?鈥斺€?0绾т激娈嬭亴宸ワ紒");
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*  78 */     FixOncePayDTO fixOncePayDTO = new FixOncePayDTO();
/*     */     
/*  80 */     YearPolicyParaBS yearPolicyParaBS = new YearPolicyParaBS();
/*     */     
/*  82 */     String str = ldsj;
/*     */     
/*  84 */     Double localavg = Double.valueOf(yearPolicyParaBS.getYearPolicyPara("02", 
/*  85 */           Long.valueOf(str.replaceAll("-", "").substring(0, 6))));
/*     */ 
/*     */     
/*  88 */     if (lc31.getAla040().equals("05")) {
/*  89 */       fixOncePayDTO.setElc014(Double.valueOf(Arith.round((Math.round(Arith.div(localavg.doubleValue(), 12.0D)) * 30L), 2)));
/*  90 */     } else if (lc31.getAla040().equals("06")) {
/*  91 */       fixOncePayDTO.setElc014(Double.valueOf(Arith.round((Math.round(Arith.div(localavg.doubleValue(), 12.0D)) * 25L), 2)));
/*  92 */     } else if (lc31.getAla040().equals("07")) {
/*  93 */       fixOncePayDTO.setElc014(Double.valueOf(Arith.round((Math.round(Arith.div(localavg.doubleValue(), 12.0D)) * 10L), 2)));
/*  94 */     } else if (lc31.getAla040().equals("08")) {
/*  95 */       fixOncePayDTO.setElc014(Double.valueOf(Arith.round((Math.round(Arith.div(localavg.doubleValue(), 12.0D)) * 7L), 2)));
/*  96 */     } else if (lc31.getAla040().equals("09")) {
/*  97 */       fixOncePayDTO.setElc014(Double.valueOf(Arith.round((Math.round(Arith.div(localavg.doubleValue(), 12.0D)) * 4L), 2)));
/*     */     } else {
/*  99 */       fixOncePayDTO.setElc014(Double.valueOf(Arith.round((Math.round(Arith.div(localavg.doubleValue(), 12.0D)) * 2L), 2)));
/*     */     } 
/*     */     
/* 102 */     fixOncePayDTO.setAaz001(lc31.getAaz001());
/* 103 */     fixOncePayDTO.setAlc020(DateUtil.formatDate(lc31.getAlc020()));
/* 104 */     fixOncePayDTO.setAla040(lc31.getAla040());
/* 105 */     fixOncePayDTO.setAlc060(lc31.getAlc060());
/* 106 */     fixOncePayDTO.setAae013(lc31.getAae013());
/* 107 */     fixOncePayDTO.setAaz127(lc31.getAaz127());
/* 108 */     return fixOncePayDTO;
/*     */   }
/*     */   
/*     */   public Object save() throws AppException {
/* 112 */     HBSession sess = HBUtil.getHBSession();
/* 113 */     Lcb2 lcb2 = new Lcb2();
/* 114 */     BeanUtil.propertyCopy(this.fixOncePaySaveDTO, lcb2);
/* 115 */     sess.save(lcb2);
/*     */     
/* 117 */     Ac72 ac72 = new Ac72();
/* 118 */     BeanUtil.propertyCopy(this.fixOncePaySaveDTO, ac72);
/* 119 */     sess.save(ac72);
/*     */     
/* 121 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public void load(Long aaz308) throws AppException {
/* 126 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 128 */     String hql = "from Lcb2 t where t.aaz308=:aaz308";
/* 129 */     Query query = sess.createQuery(hql);
/* 130 */     query.setLong("aaz308", aaz308.longValue());
/* 131 */     Lcb2 lcb2 = (Lcb2)query.uniqueResult();
/* 132 */     Ac72 ac72 = (Ac72)sess.load(Ac72.class, aaz308);
/* 133 */     this.fixOncePaySaveDTO = new FixOncePaySaveDTO();
/* 134 */     BeanUtil.propertyCopy(lcb2, this.fixOncePaySaveDTO);
/* 135 */     BeanUtil.propertyCopy(ac72, this.fixOncePaySaveDTO);
/*     */   }
/*     */   
/*     */   public void audit() throws AppException {}
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\injury\bs\FixOncePayBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
