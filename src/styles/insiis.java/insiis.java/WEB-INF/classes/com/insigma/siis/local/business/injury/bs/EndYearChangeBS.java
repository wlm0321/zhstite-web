/*     */ package WEB.com.insigma.siis.local.business.injury.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.odin.framework.util.DateUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitPayBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Aa17;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60Id;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac61;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.injury.bs.EndYearsChangeDTO;
/*     */ import com.insigma.siis.local.business.injury.entity.Lc01;
/*     */ import com.insigma.siis.local.business.injury.entity.Lc34;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.io.Serializable;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Vector;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ public class EndYearChangeBS
/*     */   extends BSSupport implements IEvent {
/*     */   private EndYearsChangeDTO endYearsChangeDTO;
/*     */   
/*     */   public EndYearsChangeDTO getEndYearsChangeDTO() {
/*  35 */     return this.endYearsChangeDTO;
/*     */   }
/*     */   public void setEndYearsChangeDTO(EndYearsChangeDTO endYearsChangeDTO) {
/*  38 */     this.endYearsChangeDTO = endYearsChangeDTO;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public EndYearsChangeDTO loadBasicMessage(Long aac001, Long eac061) throws AppException {
/*  44 */     HBSession sess = HBUtil.getHBSession();
/*  45 */     String hql = "from Ac60 ac where ac.id.aac001=:aac001 and ac.id.eae003=:eae003";
/*  46 */     Query query = sess.createQuery(hql);
/*  47 */     query.setLong("aac001", aac001.longValue());
/*  48 */     query.setString("eae003", "30");
/*  49 */     Ac60 ac60 = (Ac60)query.uniqueResult();
/*     */     
/*  51 */     if (ac60 == null) {
/*  52 */       throw new AppException("璇ヤ汉鍛樹笉鏄伐浼ゅ畾鏈熶韩鍙椾汉鍛橈紒");
/*     */     }
/*     */     
/*  55 */     SysCal sysCal = new SysCal();
/*  56 */     int date = DateUtil.addMonths(sysCal.getPjym().intValue(), 1);
/*     */     
/*  58 */     hql = "from Lc01 lc where lc.aac001=:aac001";
/*  59 */     query = sess.createQuery(hql);
/*  60 */     query.setLong("aac001", aac001.longValue());
/*  61 */     Lc01 lc01 = (Lc01)query.uniqueResult();
/*     */     
/*  63 */     EndYearsChangeDTO endYearsChangeDTO = new EndYearsChangeDTO();
/*  64 */     endYearsChangeDTO.setAaz001(ac60.getAaz001());
/*  65 */     endYearsChangeDTO.setAaz159(ac60.getAaz159());
/*  66 */     endYearsChangeDTO.setAla040(lc01.getAla040());
/*  67 */     endYearsChangeDTO.setAlc020(DateUtil.formatDate(lc01.getAlc020()));
/*  68 */     endYearsChangeDTO.setAlc060(lc01.getAlc060());
/*  69 */     endYearsChangeDTO.setEae007(ac60.getEae007());
/*  70 */     endYearsChangeDTO.setEae008(ac60.getEae008());
/*  71 */     endYearsChangeDTO.setAae145(ac60.getAae145());
/*  72 */     if (eac061 == null) {
/*  73 */       endYearsChangeDTO.setEac061(Long.valueOf(date));
/*     */     } else {
/*  75 */       endYearsChangeDTO.setEac061(eac061);
/*     */     } 
/*  77 */     endYearsChangeDTO.setAae116(ac60.getAae116());
/*  78 */     hql = "from Ac61 ac where ac.aac001=:aac001 and ac.aaa036 in (select a.aaa036 from Aa17 a where a.eae003='30')";
/*  79 */     query = sess.createQuery(hql);
/*  80 */     query.setLong("aac001", aac001.longValue());
/*  81 */     List<Ac61> list = query.list();
/*     */ 
/*     */     
/*  84 */     List<OnceBenefitItemDTO> items = new ArrayList<OnceBenefitItemDTO>();
/*     */     
/*  86 */     for (Ac61 ac : list) {
/*     */       
/*  88 */       hql = "from Aa17 a where a.aaa036=:aaa036";
/*  89 */       query = sess.createQuery(hql);
/*  90 */       query.setString("aaa036", ac.getAaa036());
/*  91 */       Aa17 aa17 = (Aa17)query.uniqueResult();
/*     */       
/*  93 */       OnceBenefitItemDTO onceBenefitItemDTO = new OnceBenefitItemDTO();
/*  94 */       onceBenefitItemDTO.setAaa036(ac.getAaa036());
/*  95 */       onceBenefitItemDTO.setAaa037(aa17.getAaa037());
/*  96 */       onceBenefitItemDTO.setAae019(ac.getAae019());
/*  97 */       onceBenefitItemDTO.setAae042(eac061);
/*  98 */       onceBenefitItemDTO.setAae041(ac60.getEae007());
/*  99 */       items.add(onceBenefitItemDTO);
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 104 */     endYearsChangeDTO.setEac046(new Double("0"));
/* 105 */     endYearsChangeDTO.setList(items);
/*     */ 
/*     */     
/* 108 */     hql = "from Ac02 ac where ac.aac001=:aac001 and ac.aae140='10'";
/* 109 */     query = sess.createQuery(hql);
/* 110 */     query.setLong("aac001", aac001.longValue());
/* 111 */     Ac02 ac02 = (Ac02)query.uniqueResult();
/* 112 */     endYearsChangeDTO.setAac033(ac02.getAac033());
/*     */ 
/*     */     
/* 115 */     Long ryjfnx = Long.valueOf(0L);
/* 116 */     Long eac003 = Long.valueOf(0L);
/* 117 */     Long aic001 = Long.valueOf(0L);
/* 118 */     CommonQueryBS query8 = new CommonQueryBS();
/* 119 */     query8.setConnection(sess.connection());
/*     */     
/* 121 */     String sql = "select (eac003+aic079) eac003 from (select sum(eac003) eac003 from (select distinct aae003,eac003 from ac43 where eac002='0' and aae017 = '0' and aae140 in ('10','13') and aac001 = " + 
/*     */       
/* 123 */       aac001 + ")) a," + 
/* 124 */       "(select nvl(sum(a.aic079),0) aic079 from  ica5 a where a.aae001 <1998 and a.aac001 = " + aac001 + ") b";
/* 125 */     query8.setQuerySQL(sql);
/* 126 */     Vector<?> vector = query8.query();
/* 127 */     Iterator<?> iterator = vector.iterator();
/* 128 */     if (iterator != null)
/*     */     {
/* 130 */       while (iterator.hasNext()) {
/*     */         
/* 132 */         HashMap tmp = (HashMap)iterator.next();
/* 133 */         eac003 = Long.valueOf(Long.parseLong(tmp.get("eac003").toString()));
/*     */       } 
/*     */     }
/*     */     
/* 137 */     CommonQueryBS query1 = new CommonQueryBS();
/* 138 */     query1.setConnection(sess.connection());
/* 139 */     String sql1 = "select nvl(sum(aic001),0) aic001 from ac02 where aac001=" + aac001 + " and aae140 in ('10','13')";
/* 140 */     query1.setQuerySQL(sql1);
/* 141 */     Vector<?> vector1 = query1.query();
/* 142 */     Iterator<?> iterator1 = vector1.iterator();
/* 143 */     if (iterator1 != null)
/*     */     {
/* 145 */       while (iterator1.hasNext()) {
/*     */         
/* 147 */         HashMap tmp = (HashMap)iterator1.next();
/* 148 */         aic001 = Long.valueOf(Long.parseLong(tmp.get("aic001").toString()));
/*     */       } 
/*     */     }
/* 151 */     ryjfnx = Long.valueOf(eac003.longValue() + aic001.longValue());
/* 152 */     endYearsChangeDTO.setAic001(aic001);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 157 */     endYearsChangeDTO.setLjjfnx(ryjfnx);
/*     */ 
/*     */     
/* 160 */     Long betMonth = Long.valueOf(180L - endYearsChangeDTO.getLjjfnx().longValue());
/* 161 */     Long addMonth = Long.valueOf(0L);
/* 162 */     if (endYearsChangeDTO.getAac033().longValue() < 20110701L) {
/* 163 */       if (betMonth.longValue() > 60L) {
/* 164 */         addMonth = Long.valueOf(60L);
/*     */       } else {
/* 166 */         addMonth = betMonth;
/*     */       } 
/*     */     } else {
/* 169 */       addMonth = betMonth;
/*     */     } 
/* 171 */     int eac061c = Integer.parseInt(String.valueOf(endYearsChangeDTO.getEae008()).substring(0, 6));
/* 172 */     int addMonthc = Integer.parseInt(String.valueOf(addMonth));
/* 173 */     Long eac061n = Long.valueOf(Long.parseLong(String.valueOf(DateUtil.addMonths(eac061c, addMonthc))));
/* 174 */     endYearsChangeDTO.setEac061n(eac061n);
/*     */     
/* 176 */     return endYearsChangeDTO;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public EndYearsChangeDTO doCount(Long aac001, Long eac061, Long eae007) throws AppException {
/* 187 */     EndYearsChangeDTO endYearsChangeDTO = new EndYearsChangeDTO();
/* 188 */     HBSession sess = HBUtil.getHBSession();
/* 189 */     String hql = null;
/* 190 */     Query query = null;
/* 191 */     hql = "from Ac61 ac where ac.aac001=:aac001 and ac.aaa036 in (select a.aaa036 from Aa17 a where a.eae003='30')";
/* 192 */     query = sess.createQuery(hql);
/* 193 */     query.setLong("aac001", aac001.longValue());
/* 194 */     List<Ac61> list = query.list();
/*     */ 
/*     */     
/* 197 */     List<OnceBenefitItemDTO> items = new ArrayList<OnceBenefitItemDTO>();
/*     */     
/* 199 */     for (Ac61 ac : list) {
/*     */       
/* 201 */       hql = "from Aa17 a where a.aaa036=:aaa036";
/* 202 */       query = sess.createQuery(hql);
/* 203 */       query.setString("aaa036", ac.getAaa036());
/* 204 */       Aa17 aa17 = (Aa17)query.uniqueResult();
/*     */       
/* 206 */       OnceBenefitItemDTO onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 207 */       onceBenefitItemDTO.setAaa036(ac.getAaa036());
/* 208 */       onceBenefitItemDTO.setAaa037(aa17.getAaa037());
/* 209 */       onceBenefitItemDTO.setAae019(ac.getAae019());
/*     */       
/* 211 */       onceBenefitItemDTO.setAae041(eae007);
/* 212 */       items.add(onceBenefitItemDTO);
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 217 */     endYearsChangeDTO.setEac046(BenefitPayBS.calcOnceBenefit(aac001, items));
/* 218 */     endYearsChangeDTO.setList(items);
/* 219 */     return endYearsChangeDTO;
/*     */   }
/*     */ 
/*     */   
/*     */   public Object save() throws AppException {
/* 224 */     HBSession sess = HBUtil.getHBSession();
/* 225 */     Lc34 lc34 = new Lc34();
/* 226 */     BeanUtil.propertyCopy(this.endYearsChangeDTO, lc34);
/* 227 */     sess.save(lc34);
/* 228 */     return null;
/*     */   }
/*     */   
/*     */   public void audit() throws AppException {
/* 232 */     HBSession sess = HBUtil.getHBSession();
/* 233 */     Ac60Id id = new Ac60Id();
/* 234 */     id.setAac001(this.endYearsChangeDTO.getAac001());
/* 235 */     id.setEae003("30");
/* 236 */     Ac60 ac60 = (Ac60)sess.load(Ac60.class, (Serializable)id);
/* 237 */     ac60.setEae008(this.endYearsChangeDTO.getEac061());
/* 238 */     ac60.setAae116("0");
/* 239 */     sess.update(ac60);
/*     */   }
/*     */   
/*     */   public void load(Long aaz308) throws AppException {
/* 243 */     HBSession sess = HBUtil.getHBSession();
/* 244 */     Lc34 lc34 = (Lc34)sess.load(Lc34.class, aaz308);
/* 245 */     this.endYearsChangeDTO = new EndYearsChangeDTO();
/* 246 */     BeanUtil.propertyCopy(lc34, this.endYearsChangeDTO);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\injury\bs\EndYearChangeBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
