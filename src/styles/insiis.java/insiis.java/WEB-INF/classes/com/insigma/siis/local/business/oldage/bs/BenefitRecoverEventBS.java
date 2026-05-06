/*     */ package WEB.com.insigma.siis.local.business.oldage.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.SaveOrgInsDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitChangeEventBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitPayBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitPublicBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.FixBenefitItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Acd7;
/*     */ import com.insigma.siis.local.business.common.entity.Ae02;
/*     */ import com.insigma.siis.local.business.oldage.bs.BenefitRecoverDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.OldAgeArchivesAlterEventBS;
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
/*     */ public class BenefitRecoverEventBS
/*     */   extends BenefitChangeEventBS
/*     */ {
/*     */   private BenefitRecoverDTO benefitRecoverDTO;
/*     */   
/*     */   public BenefitRecoverDTO canChange(Long aac001, String param1) throws AppException {
/*  35 */     HBSession sess = HBUtil.getHBSession();
/*  36 */     this.benefitRecoverDTO = new BenefitRecoverDTO();
/*  37 */     String hql = null;
/*     */     
/*  39 */     if (param1.equals("RTTRMT_CALC_CORP")) {
/*  40 */       hql = "from Ac60 t where t.id.aac001=:aac001 and t.id.eae003 in ('10','13','16')";
/*  41 */     } else if (param1.equals("RTTRMT_CALC_GOV")) {
/*  42 */       hql = "from Ac60 t where t.id.aac001=:aac001 and t.id.eae003='11'";
/*     */     } else {
/*  44 */       throw new AppException("鎭㈠涓氬姟绫诲瀷璁剧疆涓嶆纭紒");
/*     */     } 
/*     */     
/*  47 */     Query query = sess.createQuery(hql);
/*  48 */     query.setLong("aac001", aac001.longValue());
/*  49 */     List<Ac60> Ac60List = query.list();
/*     */     
/*  51 */     if (Ac60List.isEmpty()) {
/*  52 */       throw new AppException("璇ヤ汉鍛樹笉浜彈璇ュ吇鑰侀€€浼戝緟閬囷紒");
/*     */     }
/*  54 */     if (((Ac60)Ac60List.get(0)).getAae116().equals("0")) {
/*  55 */       throw new AppException("璇ヤ汉鍛樺浜庢甯哥姸鎬侊紒");
/*     */     }
/*  57 */     if (((Ac60)Ac60List.get(0)).getAae116().equals("2")) {
/*  58 */       throw new AppException("璇ヤ汉鍛樺浜庣粓姝㈢姸鎬侊紒");
/*     */     }
/*  60 */     this.benefitRecoverDTO.setAaz159(((Ac60)Ac60List.get(0)).getAaz159());
/*     */ 
/*     */     
/*  63 */     if (param1.equals("RTTRMT_CALC_CORP")) {
/*  64 */       if (!BenefitPublicBS.isUserArea(((Ac60)Ac60List.get(0)).getAaz001())) {
/*  65 */         throw new AppException("鎮ㄦ病鏈夎鍗曚綅鐨勬搷浣滄潈闄愶紒");
/*     */       }
/*  67 */     } else if (param1.equals("RTTRMT_CALC_GOV")) {
/*     */       
/*  69 */       if (!BenefitPublicBS.isUserAreaSYYL(((Ac60)Ac60List.get(0)).getAaz001())) {
/*  70 */         throw new AppException("鎮ㄦ病鏈夎鍗曚綅鐨勬搷浣滄潈闄愶紒");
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
/*     */ 
/*     */     
/*  83 */     String hql_acd7 = "from Acd7 a where a.aac001=:aac001 and a.eae003=:eae003 and a.eac059='1002' order by a.aaz308 desc";
/*  84 */     Query query_acd7 = sess.createQuery(hql_acd7);
/*  85 */     query_acd7.setLong("aac001", aac001.longValue());
/*  86 */     query_acd7.setString("eae003", ((Ac60)Ac60List.get(0)).getId().getEae003());
/*  87 */     List<Acd7> Acd7List = query_acd7.list();
/*     */     
/*  89 */     if (Acd7List.size() > 0) {
/*  90 */       Long aaz002 = ((Acd7)Acd7List.get(0)).getAaz002();
/*  91 */       Ae02 ae02 = (Ae02)sess.load(Ae02.class, aaz002);
/*  92 */       if (ae02.getAae016().equals("0")) {
/*  93 */         throw new AppException("璇ヤ汉鍛橀€€浼戝緟閬囧凡缁忔仮澶嶏紝浣嗚繕鏈鏍革紝璇峰姞蹇鏍歌繘搴︼紒");
/*     */       }
/*     */     } 
/*     */     
/*  97 */     Query acd7Query = HBUtil.getHBSession().createQuery("select t.eac061 from Acd7 t where t.aac001=:aac001 and t.eac059='1001' order by t.eac061 desc");
/*  98 */     acd7Query.setLong("aac001", aac001.longValue());
/*  99 */     List<Long> eac061List = acd7Query.list();
/* 100 */     if (!eac061List.isEmpty()) {
/* 101 */       this.benefitRecoverDTO.setEac061(eac061List.get(0));
/*     */     }
/*     */     
/* 104 */     this.benefitRecoverDTO.setEae003(((Ac60)Ac60List.get(0)).getId().getEae003());
/* 105 */     this.benefitRecoverDTO.setAaz001(((Ac60)Ac60List.get(0)).getAaz001());
/* 106 */     this.benefitRecoverDTO.setEac059("1002");
/*     */ 
/*     */ 
/*     */     
/* 110 */     OldAgeArchivesAlterEventBS orgInfoPublicBS = new OldAgeArchivesAlterEventBS();
/* 111 */     SaveOrgInsDTO orgInfoPublicDTO = orgInfoPublicBS.getInfoByAaz001(((Ac60)Ac60List.get(0)).getAaz001());
/* 112 */     this.benefitRecoverDTO.setAab001(orgInfoPublicDTO.getAab001());
/* 113 */     this.benefitRecoverDTO.setAab004(orgInfoPublicDTO.getAab004());
/*     */ 
/*     */ 
/*     */     
/* 117 */     List<FixBenefitItemDTO> oldLst = BenefitPayBS.retrieveFixBenefitItemsWithout(aac001, ((Ac60)Ac60List.get(0)).getId().getEae003());
/* 118 */     for (int i = 0; i < oldLst.size(); i++) {
/* 119 */       String aaa036 = ((FixBenefitItemDTO)oldLst.get(i)).getAaa036();
/* 120 */       Query aa17Query = HBUtil.getHBSession().createQuery("select t.aaa037 from Aa17 t where t.aaa036=:aaa036");
/* 121 */       aa17Query.setString("aaa036", aaa036);
/* 122 */       String aaa037 = aa17Query.list().get(0);
/* 123 */       ((FixBenefitItemDTO)oldLst.get(i)).setAaa037(aaa037);
/*     */     } 
/*     */     
/* 126 */     this.benefitRecoverDTO.setOldLst(oldLst);
/* 127 */     return this.benefitRecoverDTO;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public BenefitRecoverDTO calcOnceBenefit(Long aac001, String eae003, Long eac061) throws AppException {
/* 138 */     List<FixBenefitItemDTO> oldLst = BenefitPayBS.retrieveFixBenefitItemsWithout(aac001, eae003);
/* 139 */     List<OnceBenefitItemDTO> items = new ArrayList<OnceBenefitItemDTO>();
/* 140 */     for (int i = 0; i < oldLst.size(); i++) {
/* 141 */       OnceBenefitItemDTO onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 142 */       BeanUtil.propertyCopy(oldLst.get(i), onceBenefitItemDTO);
/* 143 */       onceBenefitItemDTO.setAae041(eac061);
/* 144 */       onceBenefitItemDTO.setAae042(null);
/* 145 */       items.add(onceBenefitItemDTO);
/*     */     } 
/* 147 */     BenefitPayBS.calcOnceBenefit(aac001, items);
/* 148 */     this.benefitRecoverDTO = new BenefitRecoverDTO();
/* 149 */     this.benefitRecoverDTO.setItems(items);
/* 150 */     return this.benefitRecoverDTO;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\oldage\bs\BenefitRecoverEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
