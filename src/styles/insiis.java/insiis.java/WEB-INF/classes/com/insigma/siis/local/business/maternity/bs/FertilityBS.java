/*     */ package WEB.com.insigma.siis.local.business.maternity.bs;
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac72;
/*     */ import com.insigma.siis.local.business.common.entity.Ab01;
/*     */ import com.insigma.siis.local.business.common.entity.Ae10;
/*     */ import com.insigma.siis.local.business.maternity.bs.BeneficSelectItrmDTO;
/*     */ import com.insigma.siis.local.business.maternity.bs.CalcMaternityBenefitDTO;
/*     */ import com.insigma.siis.local.business.maternity.bs.CheckAreadyConfirmOutDTO;
/*     */ import com.insigma.siis.local.business.maternity.bs.CompanyInfoDTO;
/*     */ import com.insigma.siis.local.business.maternity.bs.FertilityDTO;
/*     */ import com.insigma.siis.local.business.maternity.bs.SelectDTO;
/*     */ import com.insigma.siis.local.business.maternity.entity.Ma01;
/*     */ import com.insigma.siis.local.business.maternity.entity.Mc02;
/*     */ import com.insigma.siis.local.business.maternity.entity.Mc03;
/*     */ import com.insigma.siis.local.business.maternity.entity.Mc05;
/*     */ import com.insigma.siis.local.business.maternity.entity.Mc06;
/*     */ import com.insigma.siis.local.business.maternity.entity.Mc07;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import java.text.SimpleDateFormat;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ public class FertilityBS implements IEvent {
/*     */   private List<BeneficSelectItrmDTO> items1;
/*     */   
/*     */   public FertilityDTO getFertilityDTO() {
/*  31 */     return this.fertilityDTO;
/*     */   }
/*     */   private FertilityDTO fertilityDTO;
/*     */   public void setFertilityDTO(FertilityDTO fertilityDTO) {
/*  35 */     this.fertilityDTO = fertilityDTO;
/*     */   }
/*     */   
/*     */   public List<BeneficSelectItrmDTO> getItems1() {
/*  39 */     return this.items1;
/*     */   }
/*     */   
/*     */   public void setItems1(List<BeneficSelectItrmDTO> items1) {
/*  43 */     this.items1 = items1;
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
/*     */   public CompanyInfoDTO findCompanyCode(CompanyInfoDTO dto) throws AppException {
/*  55 */     HBSession session = HBUtil.getHBSession();
/*  56 */     String hql = "from Ab01 a where a.aaz001=:aaz001";
/*  57 */     Query query = session.createQuery(hql);
/*  58 */     query.setLong("aaz001", dto.getAaz001().longValue());
/*  59 */     Ab01 ab01 = (Ab01)query.uniqueResult();
/*  60 */     if (ab01 == null) {
/*  61 */       throw new AppException("璇ュ崟浣嶄笉瀛樺湪锛佽涓庣鐞嗗憳鑱旂郴锛?);
/*     */     }
/*  63 */     dto.setAab001(ab01.getAab001());
/*     */     
/*  65 */     hql = "from Ae10 a where a.aaz001=:aaz001";
/*  66 */     query = session.createQuery(hql);
/*  67 */     query.setLong("aaz001", dto.getAaz001().longValue());
/*  68 */     Ae10 ae10 = (Ae10)query.uniqueResult();
/*  69 */     if (ae10 == null) {
/*  70 */       throw new AppException("璇ュ崟浣嶄笉瀛樺湪锛佽涓庣鐞嗗憳鑱旂郴锛?);
/*     */     }
/*  72 */     dto.setAab004(ae10.getAab004());
/*     */     
/*  74 */     return dto;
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
/*     */   public List<CheckAreadyConfirmOutDTO> checkAreadyConfirm(Long aac001) throws AppException {
/*  86 */     List<CheckAreadyConfirmOutDTO> checkAreadyConfirmOutList = new ArrayList<CheckAreadyConfirmOutDTO>();
/*  87 */     HBSession sess = HBUtil.getHBSession();
/*  88 */     String queryString = "from Mc02 where aac001 =:aac001 order by amc020 desc";
/*  89 */     Query query = sess.createQuery(queryString);
/*  90 */     query.setLong("aac001", aac001.longValue());
/*  91 */     List<Mc02> mc02List = query.list();
/*  92 */     for (int i = 0; i < mc02List.size(); i++) {
/*  93 */       CheckAreadyConfirmOutDTO checkAreadyConfirmOutDTO = new CheckAreadyConfirmOutDTO();
/*  94 */       Mc02 mc02 = mc02List.get(i);
/*  95 */       checkAreadyConfirmOutDTO.setAac001(aac001);
/*  96 */       checkAreadyConfirmOutDTO.setAmc020String(DateUtil.formatDate(mc02.getAmc020()));
/*  97 */       checkAreadyConfirmOutDTO.setAmc026Name(CodeManager.getValueByCode("AMC026", mc02.getAmc026()));
/*     */       
/*  99 */       checkAreadyConfirmOutList.add(checkAreadyConfirmOutDTO);
/*     */     } 
/* 101 */     return checkAreadyConfirmOutList;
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
/*     */   public CalcMaternityBenefitDTO selectBenefit(Long aac001, String amc020) throws AppException {
/* 113 */     CalcMaternityBenefitDTO calcMaternityBenefitDTO = new CalcMaternityBenefitDTO();
/* 114 */     Long maternityTime = Long.valueOf(DateUtil.getYM(amc020).intValue());
/* 115 */     List<SelectDTO> selectList = new ArrayList<SelectDTO>();
/* 116 */     HBSession sess = HBUtil.getHBSession();
/* 117 */     String amc024 = "400003";
/* 118 */     String query1 = "from Ma01 where aaa036=:amc024 and aae041<=:maternityTime and (:maternityTime<=aae042 or aae042 is null)";
/* 119 */     Query query2 = sess.createQuery(query1);
/* 120 */     query2.setString("amc024", amc024);
/* 121 */     query2.setLong("maternityTime", maternityTime.longValue());
/* 122 */     List<Ma01> list1 = query2.list();
/* 123 */     if (list1.size() <= 0) {
/* 124 */       throw new AppException("娌℃湁绗﹀悎鏉′欢鐨勫緟閬囦俊鎭紒");
/*     */     }
/* 126 */     for (int j = 0; j < list1.size(); j++) {
/* 127 */       Ma01 ma = list1.get(j);
/* 128 */       SelectDTO selectDTO = new SelectDTO();
/* 129 */       selectDTO.setAmc029(ma.getAmc026());
/* 130 */       selectDTO.setBenefit(ma.getEae010());
/* 131 */       selectList.add(selectDTO);
/*     */     } 
/* 133 */     calcMaternityBenefitDTO.setSelectList(selectList);
/* 134 */     return calcMaternityBenefitDTO;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save() throws AppException {
/* 143 */     Mc05 mc05 = new Mc05();
/* 144 */     BeanUtil.propertyCopy(this.fertilityDTO, mc05);
/* 145 */     HBSession sess = HBUtil.getHBSession();
/* 146 */     sess.save(mc05);
/* 147 */     sess.flush();
/*     */     
/* 149 */     Ac72 ac72 = new Ac72();
/* 150 */     BeanUtil.propertyCopy(this.fertilityDTO, ac72);
/* 151 */     sess.save(ac72);
/* 152 */     for (int i = 0; i < this.items1.size(); i++) {
/* 153 */       BeneficSelectItrmDTO dto1 = this.items1.get(i);
/* 154 */       Mc03 mc03 = new Mc03();
/* 155 */       mc03.setAae019(dto1.getAae019());
/* 156 */       mc03.setAaz308(dto1.getAaz308());
/* 157 */       mc03.setAaz317(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ317"))));
/* 158 */       mc03.setAmc029(dto1.getAmc029());
/* 159 */       sess.save(mc03);
/*     */     } 
/*     */     
/* 162 */     SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");
/* 163 */     Long ymd = Long.valueOf(sdf.format(HBUtil.getSysdate()));
/*     */     
/* 165 */     String hql = "from Mc07 a where a.maz062<=" + ymd + " and a.maz063>=" + ymd;
/* 166 */     Query query = sess.createQuery(hql);
/* 167 */     List<Mc07> list = query.list();
/* 168 */     Long aae002 = ((Mc07)list.get(0)).getAae002();
/*     */ 
/*     */ 
/*     */     
/* 172 */     Query query2 = sess.createQuery("from Mc06 a where a.aaz308=:aaz308").setLong("aaz308", this.fertilityDTO.getAaz308().longValue());
/* 173 */     List<Mc06> list2 = query2.list();
/* 174 */     if (list2.size() > 0)
/*     */     {
/* 176 */       throw new AppException("宸插瓨鍦ㄦ嫧浠樺崟鍙凤紒");
/*     */     }
/*     */ 
/*     */     
/* 180 */     Mc06 mc06 = new Mc06();
/* 181 */     mc06.setEmc004(Long.valueOf(HBUtil.getSequence("SQ_EMC004")));
/* 182 */     mc06.setAaz308(this.fertilityDTO.getAaz308());
/* 183 */     mc06.setAae002(aae002);
/* 184 */     Query query3 = sess.createQuery("from Mc06 a where a.aae002=:aae002 order by a.emc005").setLong("aae002", aae002.longValue());
/* 185 */     List<Mc06> list3 = query3.list();
/* 186 */     if (list3.size() == 0) {
/*     */       
/* 188 */       mc06.setEmc005(Long.valueOf(10001L));
/*     */     }
/*     */     else {
/*     */       
/* 192 */       mc06.setEmc005(Long.valueOf(((Mc06)list3.get(list3.size() - 1)).getEmc005().longValue() + 1L));
/*     */     } 
/* 194 */     sess.save(mc06);
/*     */     
/* 196 */     return null;
/*     */   }
/*     */   
/*     */   public void load(Long aaz308) throws AppException {}
/*     */   
/*     */   public void audit() throws AppException {}
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\maternity\bs\FertilityBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
