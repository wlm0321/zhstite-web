/*     */ package WEB.com.insigma.siis.local.business.oldage.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.SaveOrgInsDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitChangeEventBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitPayBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitPublicBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.FixBenefitItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Acd7;
/*     */ import com.insigma.siis.local.business.common.entity.Ae02;
/*     */ import com.insigma.siis.local.business.oldage.bs.BenefitPauseDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.OldAgeArchivesAlterEventBS;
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
/*     */ public class BenefitPauseEventBS
/*     */   extends BenefitChangeEventBS
/*     */ {
/*     */   private BenefitPauseDTO benefitPauseDTO;
/*     */   
/*     */   public BenefitPauseDTO canChange(Long aac001, String param1) throws AppException {
/*  33 */     HBSession sess = HBUtil.getHBSession();
/*  34 */     this.benefitPauseDTO = new BenefitPauseDTO();
/*  35 */     String hql = null;
/*     */     
/*  37 */     if (param1.equals("RTTRMT_CALC_CORP")) {
/*  38 */       hql = "from Ac60 t where t.id.aac001=:aac001 and t.id.eae003 in ('10','13','16')";
/*  39 */     } else if (param1.equals("RTTRMT_CALC_GOV")) {
/*  40 */       hql = "from Ac60 t where t.id.aac001=:aac001 and t.id.eae003='11'";
/*     */     } else {
/*  42 */       throw new AppException("鏆傚仠涓氬姟绫诲瀷璁剧疆涓嶆纭紒");
/*     */     } 
/*     */     
/*  45 */     Query query = sess.createQuery(hql);
/*  46 */     query.setLong("aac001", aac001.longValue());
/*  47 */     List<Ac60> Ac60List = query.list();
/*     */     
/*  49 */     if (Ac60List.isEmpty()) {
/*  50 */       throw new AppException("璇ヤ汉鍛樹笉浜彈璇ュ吇鑰侀€€浼戝緟閬囷紒");
/*     */     }
/*  52 */     if (((Ac60)Ac60List.get(0)).getAae116().equals("1")) {
/*  53 */       throw new AppException("璇ヤ汉鍛樺浜庢殏鍋滅姸鎬侊紒");
/*     */     }
/*  55 */     if (((Ac60)Ac60List.get(0)).getAae116().equals("2")) {
/*  56 */       throw new AppException("璇ヤ汉鍛樺浜庣粓姝㈢姸鎬侊紒");
/*     */     }
/*  58 */     this.benefitPauseDTO.setAaz159(((Ac60)Ac60List.get(0)).getAaz159());
/*     */ 
/*     */     
/*  61 */     if (param1.equals("RTTRMT_CALC_CORP")) {
/*  62 */       if (!BenefitPublicBS.isUserArea(((Ac60)Ac60List.get(0)).getAaz001())) {
/*  63 */         throw new AppException("鎮ㄦ病鏈夎鍗曚綅鐨勬搷浣滄潈闄愶紒");
/*     */       }
/*  65 */     } else if (param1.equals("RTTRMT_CALC_GOV") && 
/*  66 */       !BenefitPublicBS.isUserAreaSYYL(((Ac60)Ac60List.get(0)).getAaz001())) {
/*  67 */       throw new AppException("鎮ㄦ病鏈夎鍗曚綅鐨勬搷浣滄潈闄愶紒");
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  73 */     String hql_acd7 = "from Acd7 a where a.aac001=:aac001 and a.eae003=:eae003 and a.eac059='1001' order by a.aaz308 desc";
/*  74 */     Query query_acd7 = sess.createQuery(hql_acd7);
/*  75 */     query_acd7.setLong("aac001", aac001.longValue());
/*  76 */     query_acd7.setString("eae003", ((Ac60)Ac60List.get(0)).getId().getEae003());
/*  77 */     List<Acd7> Acd7List = query_acd7.list();
/*     */     
/*  79 */     if (Acd7List.size() > 0) {
/*  80 */       Long aaz002 = ((Acd7)Acd7List.get(0)).getAaz002();
/*  81 */       Ae02 ae02 = (Ae02)sess.load(Ae02.class, aaz002);
/*  82 */       if (ae02.getAae016().equals("0")) {
/*  83 */         throw new AppException("璇ヤ汉鍛橀€€浼戝緟閬囧凡缁忔殏鍋滐紝浣嗚繕鏈鏍革紝璇峰姞蹇鏍歌繘搴︼紒");
/*     */       }
/*     */     } 
/*     */     
/*  87 */     this.benefitPauseDTO.setEae003(((Ac60)Ac60List.get(0)).getId().getEae003());
/*  88 */     this.benefitPauseDTO.setAaz001(((Ac60)Ac60List.get(0)).getAaz001());
/*  89 */     this.benefitPauseDTO.setEac059("1001");
/*     */ 
/*     */ 
/*     */     
/*  93 */     OldAgeArchivesAlterEventBS orgInfoPublicBS = new OldAgeArchivesAlterEventBS();
/*  94 */     SaveOrgInsDTO orgInfoPublicDTO = orgInfoPublicBS.getInfoByAaz001(((Ac60)Ac60List.get(0)).getAaz001());
/*  95 */     this.benefitPauseDTO.setAab001(orgInfoPublicDTO.getAab001());
/*  96 */     this.benefitPauseDTO.setAab004(orgInfoPublicDTO.getAab004());
/*     */     
/*  98 */     List<FixBenefitItemDTO> oldLst = BenefitPayBS.retrieveFixBenefitItemsWithout(aac001, ((Ac60)Ac60List.get(0)).getId().getEae003());
/*  99 */     for (int i = 0; i < oldLst.size(); i++) {
/* 100 */       String aaa036 = ((FixBenefitItemDTO)oldLst.get(i)).getAaa036();
/* 101 */       Query aa17Query = HBUtil.getHBSession().createQuery("select t.aaa037 from Aa17 t where t.aaa036=:aaa036");
/* 102 */       aa17Query.setString("aaa036", aaa036);
/* 103 */       String aaa037 = aa17Query.list().get(0);
/* 104 */       ((FixBenefitItemDTO)oldLst.get(i)).setAaa037(aaa037);
/*     */     } 
/* 106 */     this.benefitPauseDTO.setOldLst(oldLst);
/* 107 */     return this.benefitPauseDTO;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\oldage\bs\BenefitPauseEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
