/*     */ package WEB.com.insigma.siis.local.business.injury.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.ArchivesAlterDetailDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.ArchivesAlterEventBS;
/*     */ import com.insigma.siis.local.business.common.entity.Aa01;
/*     */ import com.insigma.siis.local.business.common.entity.Ab01;
/*     */ import com.insigma.siis.local.business.common.entity.Ae10;
/*     */ import com.insigma.siis.local.business.injury.bs.CompanyInfoDTO;
/*     */ import com.insigma.siis.local.business.injury.bs.TimeDTO;
/*     */ import com.insigma.siis.local.business.injury.entity.Lc04;
/*     */ import com.insigma.siis.local.business.injury.entity.Lc31;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import org.hibernate.Query;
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
/*     */ public class InjuryRegAlterBS
/*     */   extends ArchivesAlterEventBS
/*     */ {
/*     */   public CompanyInfoDTO findCompanyCode(CompanyInfoDTO dto) throws AppException {
/*  33 */     HBSession session = HBUtil.getHBSession();
/*     */     
/*  35 */     String hql = "from Ab01 a where a.aaz001=:aaz001";
/*  36 */     Query query = session.createQuery(hql);
/*  37 */     query.setLong("aaz001", dto.getAaz001().longValue());
/*  38 */     Ab01 ab01 = (Ab01)query.uniqueResult();
/*  39 */     if (ab01 == null) {
/*  40 */       throw new AppException("璇ュ崟浣嶄笉瀛樺湪锛佽涓庣鐞嗗憳鑱旂郴锛?);
/*     */     }
/*  42 */     dto.setAab001(ab01.getAab001());
/*     */     
/*  44 */     hql = "from Ae10 a where a.aaz001=:aaz001";
/*  45 */     query = session.createQuery(hql);
/*  46 */     query.setLong("aaz001", dto.getAaz001().longValue());
/*  47 */     Ae10 ae10 = (Ae10)query.uniqueResult();
/*  48 */     if (ae10 == null) {
/*  49 */       throw new AppException("璇ュ崟浣嶄笉瀛樺湪锛佽涓庣鐞嗗憳鑱旂郴锛?);
/*     */     }
/*  51 */     dto.setAab004(ae10.getAab004());
/*     */     
/*  53 */     return dto;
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
/*     */   public void checkAlreadyConfirm(Long aaz127) throws AppException {
/*  65 */     HBSession session = HBUtil.getHBSession();
/*  66 */     String hql = "from Lc04 a where a.aaz127=:aaz127";
/*  67 */     Query query = session.createQuery(hql);
/*  68 */     query.setLong("aaz127", aaz127.longValue());
/*  69 */     Lc04 lc04 = (Lc04)query.uniqueResult();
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
/*     */ 
/*     */   
/*     */   public String loadInjuryTimeFlag() throws AppException {
/*  85 */     HBSession session = HBUtil.getHBSession();
/*  86 */     Aa01 aa01 = (Aa01)session.get(Aa01.class, "INJURY_TIME_FLAG");
/*     */     
/*  88 */     return aa01.getAaa005();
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
/*     */   public Object loadEntity(Long aaz127) {
/* 101 */     HBSession sess = HBUtil.getHBSession();
/* 102 */     String hql = "from Lc31 a where a.aaz127=:aaz127";
/* 103 */     Query query = sess.createQuery(hql);
/* 104 */     query.setLong("aaz127", aaz127.longValue());
/* 105 */     return query.uniqueResult();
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
/*     */   public void setValidFlag(Long aaz127) throws AppException {
/* 117 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 119 */     String hql = "from Lc31 lc where lc.aaz127=:aaz127";
/* 120 */     Query query = sess.createQuery(hql);
/* 121 */     query.setLong("aaz127", aaz127.longValue());
/* 122 */     Lc31 lc31 = (Lc31)query.uniqueResult();
/*     */     
/* 124 */     lc31.setAae100("0");
/* 125 */     sess.update(lc31);
/* 126 */     sess.flush();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit() throws AppException {
/* 136 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 138 */     String hql = "from Lc31 lc where lc.aac001=:aac001 and lc.aae100=:aae100";
/* 139 */     Query query = sess.createQuery(hql);
/* 140 */     query.setLong("aac001", getArchivesAlterDTO().getAac001().longValue());
/* 141 */     query.setString("aae100", "0");
/* 142 */     Lc31 lc31 = (Lc31)query.uniqueResult();
/*     */     
/* 144 */     setNewValue(lc31, "LC31");
/*     */     
/* 146 */     for (ArchivesAlterDetailDTO dto : getItems()) {
/* 147 */       if (dto.getEae015().equals("ALC019")) {
/* 148 */         lc31.setAlc019(DateUtil.parseDateTime(dto.getEae018()));
/*     */       }
/* 150 */       if (dto.getEae015().equals("ALC020")) {
/* 151 */         lc31.setAlc020(DateUtil.parseDateTime(dto.getEae018()));
/*     */       }
/* 153 */       if (dto.getEae015().equals("ALC040")) {
/* 154 */         lc31.setAlc040(DateUtil.parseDateTime(dto.getEae018()));
/*     */       }
/*     */     } 
/*     */     
/* 158 */     lc31.setAae100("1");
/*     */     
/* 160 */     sess.update(lc31);
/*     */   }
/*     */   public TimeDTO selectTime(TimeDTO dto) {
/* 163 */     HBSession sess = HBUtil.getHBSession();
/* 164 */     String hql = "from Lc31 a where a.aaz127=" + dto.getAaz127() + " order by a.alc020 desc";
/* 165 */     Query query = sess.createQuery(hql);
/* 166 */     Lc31 lc31 = (Lc31)query.uniqueResult();
/*     */ 
/*     */     
/* 169 */     String alc020c = DateUtil.formatDateTime(lc31.getAlc020());
/* 170 */     String alc019c = DateUtil.formatDateTime(lc31.getAlc019());
/*     */ 
/*     */     
/* 173 */     String alc020 = alc020c.substring(0, 10);
/* 174 */     String alc020y = alc020c.substring(11, 13);
/* 175 */     String alc020m = alc020c.substring(14, 16);
/* 176 */     String alc020s = alc020c.substring(17, 19);
/* 177 */     dto.setAlc020(alc020);
/* 178 */     dto.setAlc020y(alc020y);
/* 179 */     dto.setAlc020m(alc020m);
/* 180 */     dto.setAlc020s(alc020s);
/*     */     
/* 182 */     String alc019 = alc019c.substring(0, 10);
/* 183 */     String alc019y = alc019c.substring(11, 13);
/* 184 */     String alc019m = alc019c.substring(14, 16);
/* 185 */     String alc019s = alc019c.substring(17, 19);
/* 186 */     dto.setAlc019(alc019);
/* 187 */     dto.setAlc019y(alc019y);
/* 188 */     dto.setAlc019m(alc019m);
/* 189 */     dto.setAlc019s(alc019s);
/*     */     
/* 191 */     if (lc31.getAlc040() != null && !lc31.getAlc040().equals("")) {
/*     */ 
/*     */       
/* 194 */       String alc040c = DateUtil.formatDateTime(lc31.getAlc040());
/* 195 */       String alc040 = alc040c.substring(0, 10);
/* 196 */       String alc040y = alc040c.substring(11, 13);
/* 197 */       String alc040m = alc040c.substring(14, 16);
/* 198 */       String alc040s = alc040c.substring(17, 19);
/* 199 */       dto.setAlc040(alc040);
/* 200 */       dto.setAlc040y(alc040y);
/* 201 */       dto.setAlc040m(alc040m);
/* 202 */       dto.setAlc040s(alc040s);
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 212 */     return dto;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\injury\bs\InjuryRegAlterBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
