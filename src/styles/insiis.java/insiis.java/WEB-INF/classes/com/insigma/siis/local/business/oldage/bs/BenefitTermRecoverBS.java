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
/*     */ 
/*     */ 
/*     */ public class BenefitTermRecoverBS
/*     */   extends BenefitChangeEventBS
/*     */ {
/*     */   private BenefitRecoverDTO benefitRecoverDTO;
/*     */   
/*     */   public BenefitRecoverDTO canChange(Long aac001, String param1) throws AppException {
/*  38 */     HBSession sess = HBUtil.getHBSession();
/*  39 */     this.benefitRecoverDTO = new BenefitRecoverDTO();
/*  40 */     String hql = null;
/*     */     
/*  42 */     if (param1.equals("RTTRMT_CALC_CORP")) {
/*  43 */       hql = "from Ac60 t where t.id.aac001=:aac001 and t.id.eae003 in ('10','13','16')";
/*  44 */     } else if (param1.equals("RTTRMT_CALC_GOV")) {
/*  45 */       hql = "from Ac60 t where t.id.aac001=:aac001 and t.id.eae003='11'";
/*  46 */     } else if (param1.equals("RTTRMT_CALC_JB")) {
/*  47 */       hql = "from Ac60 t where t.id.aac001=:aac001 and t.id.eae003='12'";
/*     */     } else {
/*  49 */       throw new AppException("鎭㈠涓氬姟绫诲瀷璁剧疆涓嶆纭紒");
/*     */     } 
/*     */     
/*  52 */     Query query = sess.createQuery(hql);
/*  53 */     query.setLong("aac001", aac001.longValue());
/*  54 */     List<Ac60> Ac60List = query.list();
/*     */     
/*  56 */     if (Ac60List.isEmpty()) {
/*  57 */       throw new AppException("璇ヤ汉鍛樹笉浜彈璇ュ吇鑰侀€€浼戝緟閬囷紒");
/*     */     }
/*  59 */     if (!((Ac60)Ac60List.get(0)).getAae116().equals("2")) {
/*  60 */       throw new AppException("璇ヤ汉鍛樹笉鏄粓姝㈢姸鎬侊紒");
/*     */     }
/*  62 */     this.benefitRecoverDTO.setAaz159(((Ac60)Ac60List.get(0)).getAaz159());
/*     */ 
/*     */     
/*  65 */     if (param1.equals("RTTRMT_CALC_CORP")) {
/*  66 */       if (!BenefitPublicBS.isUserArea(((Ac60)Ac60List.get(0)).getAaz001())) {
/*  67 */         throw new AppException("鎮ㄦ病鏈夎鍗曚綅鐨勬搷浣滄潈闄愶紒");
/*     */       }
/*  69 */     } else if (param1.equals("RTTRMT_CALC_GOV") && 
/*  70 */       !BenefitPublicBS.isUserArea(((Ac60)Ac60List.get(0)).getAaz001())) {
/*  71 */       throw new AppException("鎮ㄦ病鏈夎鍗曚綅鐨勬搷浣滄潈闄愶紒");
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/*  76 */     if (!param1.equals("RTTRMT_CALC_JB")) {
/*     */       
/*  78 */       String hql_acd7 = "from Acd7 a where a.aac001=:aac001 and a.eae003=:eae003 and a.eac059='1002' order by a.aaz308 desc";
/*  79 */       Query query_acd7 = sess.createQuery(hql_acd7);
/*  80 */       query_acd7.setLong("aac001", aac001.longValue());
/*  81 */       query_acd7.setString("eae003", ((Ac60)Ac60List.get(0)).getId().getEae003());
/*  82 */       List<Acd7> Acd7List = query_acd7.list();
/*     */       
/*  84 */       if (Acd7List.size() > 0) {
/*  85 */         Long aaz002 = ((Acd7)Acd7List.get(0)).getAaz002();
/*  86 */         Ae02 ae02 = (Ae02)sess.load(Ae02.class, aaz002);
/*  87 */         if (ae02.getAae016().equals("0")) {
/*  88 */           throw new AppException("璇ヤ汉鍛橀€€浼戝緟閬囧凡缁忔仮澶嶏紝浣嗚繕鏈鏍革紝璇峰姞蹇鏍歌繘搴︼紒");
/*     */         }
/*     */       } 
/*  91 */       Query acd7Query = HBUtil.getHBSession().createQuery("select t.eac061 from Acd7 t where t.aac001=:aac001 and t.eac059='1001' order by t.eac061 desc");
/*  92 */       acd7Query.setLong("aac001", aac001.longValue());
/*  93 */       List<Long> eac061List = acd7Query.list();
/*  94 */       this.benefitRecoverDTO.setEac059("1002");
/*  95 */       this.benefitRecoverDTO.setEae003(((Ac60)Ac60List.get(0)).getId().getEae003());
/*  96 */       this.benefitRecoverDTO.setAaz001(((Ac60)Ac60List.get(0)).getAaz001());
/*  97 */       if (!eac061List.isEmpty()) {
/*  98 */         this.benefitRecoverDTO.setEac061(eac061List.get(0));
/*     */       }
/*     */     } 
/*     */ 
/*     */     
/* 103 */     if (param1.equals("RTTRMT_CALC_JB")) {
/*     */       
/* 105 */       String hql_acd7 = "from Acd7 a where a.aac001=:aac001 and a.eae003=:eae003 and a.eac059='8002' order by a.aaz308 desc";
/* 106 */       Query query_acd7 = sess.createQuery(hql_acd7);
/* 107 */       query_acd7.setLong("aac001", aac001.longValue());
/* 108 */       query_acd7.setString("eae003", ((Ac60)Ac60List.get(0)).getId().getEae003());
/* 109 */       List<Acd7> Acd7List = query_acd7.list();
/*     */       
/* 111 */       if (Acd7List.size() > 0) {
/* 112 */         Long aaz002 = ((Acd7)Acd7List.get(0)).getAaz002();
/* 113 */         Ae02 ae02 = (Ae02)sess.load(Ae02.class, aaz002);
/* 114 */         if (ae02.getAae016().equals("0")) {
/* 115 */           throw new AppException("璇ヤ汉鍛橀€€浼戝緟閬囧凡缁忔仮澶嶏紝浣嗚繕鏈鏍革紝璇峰姞蹇鏍歌繘搴︼紒");
/*     */         }
/*     */       } 
/* 118 */       Query acd7Query1 = HBUtil.getHBSession().createQuery("select t.eac061 from Acd7 t where t.aac001=:aac001 and t.eac059='8001' order by t.eac061 desc");
/* 119 */       acd7Query1.setLong("aac001", aac001.longValue());
/* 120 */       List<Long> eac061List1 = acd7Query1.list();
/* 121 */       this.benefitRecoverDTO.setEac059("6002");
/* 122 */       this.benefitRecoverDTO.setEae003(((Ac60)Ac60List.get(0)).getId().getEae003());
/* 123 */       this.benefitRecoverDTO.setAaz001(((Ac60)Ac60List.get(0)).getAaz001());
/*     */ 
/*     */       
/* 126 */       if (!eac061List1.isEmpty()) {
/* 127 */         this.benefitRecoverDTO.setEac061(eac061List1.get(0));
/*     */       }
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 134 */     OldAgeArchivesAlterEventBS orgInfoPublicBS = new OldAgeArchivesAlterEventBS();
/* 135 */     SaveOrgInsDTO orgInfoPublicDTO = orgInfoPublicBS.getInfoByAaz001(((Ac60)Ac60List.get(0)).getAaz001());
/* 136 */     this.benefitRecoverDTO.setAab001(orgInfoPublicDTO.getAab001());
/* 137 */     this.benefitRecoverDTO.setAab004(orgInfoPublicDTO.getAab004());
/*     */ 
/*     */ 
/*     */     
/* 141 */     List<FixBenefitItemDTO> oldLst = BenefitPayBS.retrieveFixBenefitItemsWithout(aac001, ((Ac60)Ac60List.get(0)).getId().getEae003());
/* 142 */     for (int i = 0; i < oldLst.size(); i++) {
/* 143 */       String aaa036 = ((FixBenefitItemDTO)oldLst.get(i)).getAaa036();
/* 144 */       Query aa17Query = HBUtil.getHBSession().createQuery("select t.aaa037 from Aa17 t where t.aaa036=:aaa036");
/* 145 */       aa17Query.setString("aaa036", aaa036);
/* 146 */       String aaa037 = aa17Query.list().get(0);
/* 147 */       ((FixBenefitItemDTO)oldLst.get(i)).setAaa037(aaa037);
/*     */     } 
/*     */     
/* 150 */     this.benefitRecoverDTO.setOldLst(oldLst);
/* 151 */     return this.benefitRecoverDTO;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public BenefitRecoverDTO save(Long aac001, String param1) throws AppException {
/* 159 */     SysCal sysCal = new SysCal();
/* 160 */     Long nowTime = sysCal.getPjym();
/* 161 */     if (param1.equals("RTTRMT_CALC_JB"))
/*     */     {
/* 163 */       HBSession hBSession = HBUtil.getHBSession();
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
/* 195 */     save();
/* 196 */     return null;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public BenefitRecoverDTO calcOnceBenefit(Long aac001, String eae003, Long eac061) throws AppException {
/* 217 */     List<FixBenefitItemDTO> oldLst = BenefitPayBS.retrieveFixBenefitItemsWithout(aac001, eae003);
/* 218 */     List<OnceBenefitItemDTO> items = new ArrayList<OnceBenefitItemDTO>();
/* 219 */     for (int i = 0; i < oldLst.size(); i++) {
/* 220 */       OnceBenefitItemDTO onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 221 */       BeanUtil.propertyCopy(oldLst.get(i), onceBenefitItemDTO);
/* 222 */       onceBenefitItemDTO.setAae041(eac061);
/* 223 */       onceBenefitItemDTO.setAae042(null);
/* 224 */       items.add(onceBenefitItemDTO);
/*     */     } 
/* 226 */     BenefitPayBS.calcOnceBenefit(aac001, items);
/* 227 */     this.benefitRecoverDTO = new BenefitRecoverDTO();
/* 228 */     this.benefitRecoverDTO.setItems(items);
/* 229 */     return this.benefitRecoverDTO;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\oldage\bs\BenefitTermRecoverBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
