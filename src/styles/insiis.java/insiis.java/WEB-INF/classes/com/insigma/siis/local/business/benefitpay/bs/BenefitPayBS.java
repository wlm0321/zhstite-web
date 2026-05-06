/*     */ package WEB.com.insigma.siis.local.business.benefitpay.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.Arith;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.CalcOnceBenefitBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.FixBenefitArchiveDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.FixBenefitItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Aa17;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60Id;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac61;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.io.Serializable;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ public class BenefitPayBS
/*     */ {
/*     */   public static Double calcOnceBenefit(Long aac001, List<OnceBenefitItemDTO> items) throws AppException {
/*  28 */     double tot = 0.0D;
/*  29 */     for (int i = 0; i < items.size(); i++) {
/*  30 */       OnceBenefitItemDTO obiDTO = items.get(i);
/*  31 */       CalcOnceBenefitBS cobBS = new CalcOnceBenefitBS();
/*  32 */       cobBS.setAac001(aac001);
/*  33 */       cobBS.setAaa036(obiDTO.getAaa036());
/*  34 */       cobBS.setAae019(obiDTO.getAae019());
/*  35 */       cobBS.setAae041(obiDTO.getAae041());
/*  36 */       cobBS.setAae042(obiDTO.getAae042());
/*  37 */       cobBS.calc();
/*  38 */       obiDTO.setEac062(cobBS.getEac062());
/*  39 */       obiDTO.setEac063(cobBS.getEac063());
/*  40 */       tot = Arith.add(tot, cobBS.getEac063().doubleValue());
/*     */     } 
/*  42 */     return new Double(tot);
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
/*     */   public static Double calcOnceBenefitCheck(Long aac001, List<OnceBenefitItemDTO> items) throws AppException {
/*  54 */     double tot = 0.0D;
/*  55 */     for (int i = 0; i < items.size(); i++) {
/*  56 */       OnceBenefitItemDTO obiDTO = items.get(i);
/*  57 */       CalcOnceBenefitBS cobBS = new CalcOnceBenefitBS();
/*  58 */       cobBS.setIgnoreBenefitItem(false);
/*  59 */       cobBS.setAac001(aac001);
/*  60 */       cobBS.setAaa036(obiDTO.getAaa036());
/*  61 */       cobBS.setAae019(obiDTO.getAae019());
/*  62 */       cobBS.setAae041(obiDTO.getAae041());
/*  63 */       cobBS.setAae042(obiDTO.getAae042());
/*  64 */       cobBS.calc();
/*  65 */       obiDTO.setEac062(cobBS.getEac062());
/*  66 */       obiDTO.setEac063(cobBS.getEac063());
/*  67 */       tot = Arith.add(tot, cobBS.getEac063().doubleValue());
/*     */     } 
/*  69 */     return new Double(tot);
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
/*     */   public static Double calcOnceBenefitWithNoCheckTermYM(Long aac001, List<OnceBenefitItemDTO> items) throws AppException {
/*  82 */     double tot = 0.0D;
/*  83 */     for (int i = 0; i < items.size(); i++) {
/*  84 */       OnceBenefitItemDTO obiDTO = items.get(i);
/*  85 */       CalcOnceBenefitBS cobBS = new CalcOnceBenefitBS();
/*  86 */       cobBS.setCheckTermYM(false);
/*  87 */       cobBS.setAac001(aac001);
/*  88 */       cobBS.setAaa036(obiDTO.getAaa036());
/*  89 */       cobBS.setAae019(obiDTO.getAae019());
/*  90 */       cobBS.setAae041(obiDTO.getAae041());
/*  91 */       cobBS.setAae042(obiDTO.getAae042());
/*  92 */       cobBS.calc();
/*  93 */       obiDTO.setEac062(cobBS.getEac062());
/*  94 */       obiDTO.setEac063(cobBS.getEac063());
/*  95 */       tot = Arith.add(tot, cobBS.getEac063().doubleValue());
/*     */     } 
/*  97 */     return new Double(tot);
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
/*     */   public static List<FixBenefitItemDTO> retrieveFixBenefitItems(Long aac001, String eae003) throws AppException {
/* 109 */     List<FixBenefitItemDTO> items = new ArrayList<FixBenefitItemDTO>();
/* 110 */     HBSession sess = HBUtil.getHBSession();
/* 111 */     List<Ac61> ac61List = sess.createQuery("from Ac61 a where a.aac001=" + aac001 + " and a.aaa036 in (select b.aaa036 from Aa17 b where b.eae003='" + eae003 + "') order by a.aae041 desc,a.aaa036").list();
/* 112 */     for (int i = 0; i < ac61List.size(); i++) {
/* 113 */       Ac61 ac61 = ac61List.get(i);
/* 114 */       FixBenefitItemDTO item = new FixBenefitItemDTO();
/* 115 */       BeanUtil.propertyCopy(ac61, item);
/* 116 */       items.add(item);
/*     */     } 
/* 118 */     return items;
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
/*     */   public static List<FixBenefitItemDTO> retrieveFixBenefitItemsWithout(Long aac001, String eae003) throws AppException {
/* 130 */     List<FixBenefitItemDTO> items = new ArrayList<FixBenefitItemDTO>();
/* 131 */     HBSession sess = HBUtil.getHBSession();
/* 132 */     List<Ac61> ac61List = sess.createQuery("from Ac61 a where a.aac001=" + aac001 + " and a.aaa036 in (select b.aaa036 from Aa17 b where b.eae003='" + eae003 + "')" + 
/* 133 */         " and (a.aae042 is null or a.aae042>=" + (new SysCal()).getPyym() + ") order by a.aae041 desc,a.aaa036").list();
/* 134 */     for (int i = 0; i < ac61List.size(); i++) {
/* 135 */       Ac61 ac61 = ac61List.get(i);
/* 136 */       FixBenefitItemDTO item = new FixBenefitItemDTO();
/* 137 */       BeanUtil.propertyCopy(ac61, item);
/* 138 */       items.add(item);
/*     */     } 
/* 140 */     return items;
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
/*     */   public static List<FixBenefitItemDTO> retrieveHistoryItems(Long aac001, String eae003) throws AppException {
/* 153 */     List<FixBenefitItemDTO> items = new ArrayList<FixBenefitItemDTO>();
/* 154 */     HBSession sess = HBUtil.getHBSession();
/* 155 */     String sql = "select distinct m.aaa036 from Ac82 t,Ac83 m where t.eae003 in ('10','11','13','16') and t.aac001=" + aac001 + " and t.eaz047=m.eaz047 order by m.aaa036";
/* 156 */     Query query = sess.createQuery(sql);
/* 157 */     Iterator<?> iterator_s = query.iterate();
/*     */     
/* 159 */     while (iterator_s.hasNext()) {
/* 160 */       FixBenefitItemDTO item = new FixBenefitItemDTO();
/* 161 */       item.setAaa036((String)iterator_s.next());
/* 162 */       items.add(item);
/*     */     } 
/*     */     
/* 165 */     return items;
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
/*     */   public static List<FixBenefitItemDTO> retrieveHistoryItems1(Long aac001, String eae003) throws AppException {
/* 177 */     List<FixBenefitItemDTO> items = new ArrayList<FixBenefitItemDTO>();
/* 178 */     HBSession sess = HBUtil.getHBSession();
/* 179 */     String sql = "select distinct m.aaa036 from Ac82 t,Ac83 m where t.eae003 in ('12') and t.aac001=" + aac001 + " and t.eaz047=m.eaz047 order by m.aaa036";
/* 180 */     Query query = sess.createQuery(sql);
/* 181 */     Iterator<?> iterator_s = query.iterate();
/*     */     
/* 183 */     while (iterator_s.hasNext()) {
/* 184 */       FixBenefitItemDTO item = new FixBenefitItemDTO();
/* 185 */       item.setAaa036((String)iterator_s.next());
/* 186 */       items.add(item);
/*     */     } 
/*     */     
/* 189 */     return items;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static BenefitItemDTO getFixBenefitItem(String aaa036) throws AppException {
/* 200 */     BenefitItemDTO dto = new BenefitItemDTO();
/* 201 */     HBSession sess = HBUtil.getHBSession();
/* 202 */     Aa17 aa17 = (Aa17)sess.get(Aa17.class, aaa036);
/* 203 */     if (aa17 == null) {
/* 204 */       throw new AppException("寰呴亣椤圭洰锛? + aaa036 + "锛変笉瀛樺湪锛?);
/*     */     }
/* 206 */     BeanUtil.propertyCopy(aa17, dto);
/*     */     
/* 208 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static FixBenefitArchiveDTO getFixBenefitArchive(Long aac001, String eae003) throws AppException {
/* 219 */     FixBenefitArchiveDTO dto = new FixBenefitArchiveDTO();
/* 220 */     HBSession sess = HBUtil.getHBSession();
/* 221 */     Ac60Id id = new Ac60Id();
/* 222 */     id.setAac001(aac001);
/* 223 */     id.setEae003(eae003);
/* 224 */     Ac60 ac60 = (Ac60)sess.get(Ac60.class, (Serializable)id);
/* 225 */     if (ac60 == null) {
/* 226 */       throw new AppException("瀹氭湡寰呴亣鍙戞斁妗ｆ涓嶅瓨鍦紒");
/*     */     }
/* 228 */     BeanUtil.propertyCopy(ac60, dto);
/* 229 */     BeanUtil.propertyCopy(ac60.getId(), dto);
/*     */     
/* 231 */     return dto;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\benefitpay\bs\BenefitPayBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
