/*     */ package WEB.com.insigma.siis.local.business.oldage.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.SaveOrgInsDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitPayBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitPublicBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.FixBenefitItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Aa17;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Acd5;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Acd6;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Acd6Id;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.oldage.bs.AdjustEventDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.BenefitAdjustDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.BenefitProjectDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.GridItemDataDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.OldAgeArchivesAlterEventBS;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ public class BenefitAdjustBS extends BSSupport implements IEvent {
/*     */   private AdjustEventDTO adjustEventDTO;
/*     */   
/*     */   public List<GridItemDataDTO> getGridItemDataDTO() {
/*  36 */     return this.gridItemDataLst;
/*     */   } private List<GridItemDataDTO> gridItemDataLst;
/*     */   public void setGridItemDataDTO(List<GridItemDataDTO> gridItemDataLst) {
/*  39 */     this.gridItemDataLst = gridItemDataLst;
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
/*     */   public BenefitAdjustDTO retrievePayInfo(Long aac001, String param1) throws AppException {
/*  51 */     BenefitAdjustDTO benefitAdjustDTO = new BenefitAdjustDTO();
/*  52 */     HBSession sess = HBUtil.getHBSession();
/*  53 */     String hql = null;
/*     */     
/*  55 */     if (param1.equals("RTTRMT_CALC_CORP")) {
/*  56 */       hql = "from Ac60 t where t.id.aac001=:aac001 and t.id.eae003 in ('10','13','16')and t.id.eae003 not in (select b.eae003 from Acd7 b where b.aac001=:aac001 and b.eae003='10' and b.eac059='1003' and b.eac060='100305')";
/*     */     
/*     */     }
/*  59 */     else if (param1.equals("RTTRMT_CALC_GOV")) {
/*  60 */       hql = "from Ac60 t where t.id.aac001=:aac001 and t.id.eae003='11'";
/*  61 */     } else if (param1.equals("RTTRMT_CALC_JB")) {
/*  62 */       hql = "from Ac60 t where t.id.aac001=:aac001 and t.id.eae003='12'";
/*  63 */     } else if (param1.equals("RTTRMT_CALC_NB")) {
/*  64 */       hql = "from Ac60 t where t.id.aac001=:aac001 and t.id.eae003='14'";
/*  65 */     } else if (param1.equals("RTTRMT_CALC_JZ")) {
/*  66 */       hql = "from Ac60 t where t.id.aac001=:aac001 and t.id.eae003 like '9%'";
/*     */     } else {
/*  68 */       throw new AppException("寰呴亣璋冩暣(琛ュ彂)涓氬姟绫诲瀷璁剧疆涓嶆纭紒");
/*     */     } 
/*     */     
/*  71 */     Query query = sess.createQuery(hql);
/*  72 */     query.setLong("aac001", aac001.longValue());
/*  73 */     List<Ac60> Ac60List = query.list();
/*     */ 
/*     */     
/*  76 */     if (param1.equals("RTTRMT_CALC_CORP")) {
/*  77 */       if (!BenefitPublicBS.isUserArea(((Ac60)Ac60List.get(0)).getAaz001())) {
/*  78 */         throw new AppException("鎮ㄦ病鏈夎鍗曚綅鐨勬搷浣滄潈闄愶紒");
/*     */       }
/*  80 */     } else if (param1.equals("RTTRMT_CALC_GOV") && 
/*  81 */       !BenefitPublicBS.isUserAreaSYYL(((Ac60)Ac60List.get(0)).getAaz001())) {
/*  82 */       throw new AppException("鎮ㄦ病鏈夎鍗曚綅鐨勬搷浣滄潈闄愶紒");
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
/*  93 */     if (Ac60List.isEmpty()) {
/*  94 */       throw new AppException("璇ヤ汉鍛樹笉浜彈璇ュ吇鑰侀€€浼戝緟閬囷紒");
/*     */     }
/*  96 */     Ac60 ac60 = Ac60List.get(0);
/*  97 */     BeanUtil.propertyCopy(ac60, benefitAdjustDTO);
/*  98 */     benefitAdjustDTO.setEae003(ac60.getId().getEae003());
/*  99 */     benefitAdjustDTO.setAae116(ac60.getAae116());
/*     */     
/* 101 */     OldAgeArchivesAlterEventBS orgInfoPublicBS = new OldAgeArchivesAlterEventBS();
/* 102 */     SaveOrgInsDTO orgInfoPublicDTO = orgInfoPublicBS.getInfoByAaz001(ac60.getAaz001());
/* 103 */     benefitAdjustDTO.setAab001(orgInfoPublicDTO.getAab001());
/* 104 */     benefitAdjustDTO.setAab004(orgInfoPublicDTO.getAab004());
/*     */ 
/*     */ 
/*     */     
/* 108 */     String hql2 = "from Ac01 a where a.aac001=:aac001";
/* 109 */     Query query2 = sess.createQuery(hql2);
/* 110 */     query2.setLong("aac001", aac001.longValue());
/* 111 */     Ac01 ac01 = (Ac01)query2.uniqueResult();
/* 112 */     benefitAdjustDTO.setAac009(ac01.getAac009());
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 117 */     benefitAdjustDTO.setFlag1(new Long(1L));
/*     */     
/* 119 */     if (param1.equals("RTTRMT_CALC_JB")) {
/* 120 */       String hql_1 = "from Ac20 a where a.aac001=:aac001 and a.aae140='12' ";
/* 121 */       Query query_1 = sess.createQuery(hql_1);
/* 122 */       query_1.setLong("aac001", aac001.longValue());
/* 123 */       Ac20 ac20 = (Ac20)query_1.uniqueResult();
/* 124 */       if (ac20 != null) {
/* 125 */         CopyIgnoreProperty.copy(ac20, benefitAdjustDTO);
/*     */       }
/*     */ 
/*     */ 
/*     */       
/* 130 */       SysCal sysCal = new SysCal();
/* 131 */       Query query3 = HBUtil.getHBSession().createQuery("from Acd5 a where a.aac001=:aac001 and a.aae002=:aae002");
/* 132 */       query3.setLong("aac001", aac001.longValue());
/* 133 */       query3.setLong("aae002", sysCal.getPyym().longValue());
/*     */       
/* 135 */       if (query3.list().isEmpty()) {
/* 136 */         benefitAdjustDTO.setFlag1(new Long(1L));
/*     */       } else {
/* 138 */         benefitAdjustDTO.setFlag1(new Long(0L));
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 149 */     return benefitAdjustDTO;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public BenefitAdjustDTO retrieveProjectItems(Long aac001, String eae003) throws AppException {
/* 160 */     List<FixBenefitItemDTO> oldLst = BenefitPayBS.retrieveFixBenefitItemsWithout(aac001, eae003);
/* 161 */     List<OnceBenefitItemDTO> oldItem = new ArrayList<OnceBenefitItemDTO>();
/* 162 */     for (int i = 0; i < oldLst.size(); i++) {
/* 163 */       String aaa036 = ((FixBenefitItemDTO)oldLst.get(i)).getAaa036();
/* 164 */       Query aa17Query = HBUtil.getHBSession().createQuery("select t.aaa037 from Aa17 t where t.aaa036=:aaa036");
/* 165 */       aa17Query.setString("aaa036", aaa036);
/* 166 */       String aaa037 = aa17Query.list().get(0);
/* 167 */       ((FixBenefitItemDTO)oldLst.get(i)).setAaa037(aaa037);
/* 168 */       OnceBenefitItemDTO onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 169 */       BeanUtil.propertyCopy(oldLst.get(i), onceBenefitItemDTO);
/* 170 */       oldItem.add(onceBenefitItemDTO);
/*     */     } 
/* 172 */     BenefitAdjustDTO benefitAdjustDTO = new BenefitAdjustDTO();
/* 173 */     benefitAdjustDTO.setOldLst(oldItem);
/* 174 */     return benefitAdjustDTO;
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
/*     */   public List<OnceBenefitItemDTO> retrieveItemInfo(Long aac001, List<OnceBenefitItemDTO> items) throws AppException {
/* 187 */     BenefitPayBS.calcOnceBenefitCheck(aac001, items);
/* 188 */     return items;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<BenefitProjectDTO> addProj(String eae003) throws AppException {
/* 199 */     Query query = HBUtil.getHBSession().createQuery("from Aa17 t where t.eae003=:eae003 order by t.aaa036,t.aae140");
/* 200 */     query.setString("eae003", eae003);
/* 201 */     if (query.list().isEmpty()) {
/* 202 */       throw new AppException("鎵€杈撳叆鐨勫緟閬囩被鍒笉瀛樺湪");
/*     */     }
/* 204 */     List<Aa17> aa17Lst = query.list();
/* 205 */     List<BenefitProjectDTO> BenefitProjectLst = new ArrayList<BenefitProjectDTO>();
/* 206 */     for (int i = 0; i < aa17Lst.size(); i++) {
/* 207 */       BenefitProjectDTO benefitProjectDTO = new BenefitProjectDTO();
/* 208 */       BeanUtil.propertyCopy(aa17Lst.get(i), benefitProjectDTO);
/* 209 */       BenefitProjectLst.add(benefitProjectDTO);
/*     */     } 
/* 211 */     return BenefitProjectLst;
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
/* 226 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 228 */     Acd5 acd5 = new Acd5();
/* 229 */     BeanUtil.propertyCopy(this.adjustEventDTO, acd5);
/* 230 */     sess.save(acd5);
/*     */     
/* 232 */     for (int i = 0; i < this.gridItemDataLst.size(); i++) {
/* 233 */       GridItemDataDTO gridItemDataDTO = this.gridItemDataLst.get(i);
/* 234 */       Acd6Id acd6Id = new Acd6Id();
/* 235 */       BeanUtil.propertyCopy(gridItemDataDTO, acd6Id);
/* 236 */       Acd6 acd6 = new Acd6();
/* 237 */       acd6.setId(acd6Id);
/* 238 */       BeanUtil.propertyCopy(gridItemDataDTO, acd6);
/* 239 */       sess.save(acd6);
/*     */     } 
/* 241 */     return null;
/*     */   }
/*     */   public AdjustEventDTO getAdjustEventDTO() {
/* 244 */     return this.adjustEventDTO;
/*     */   }
/*     */   public void setAdjustEventDTO(AdjustEventDTO adjustEventDTO) {
/* 247 */     this.adjustEventDTO = adjustEventDTO;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\oldage\bs\BenefitAdjustBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
