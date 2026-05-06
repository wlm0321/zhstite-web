/*     */ package WEB.com.insigma.siis.local.business.oldage.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.SaveOrgInsDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitPayBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitPublicBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.FixBenefitItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.IndividualRolloutEventBS;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Acd7;
/*     */ import com.insigma.siis.local.business.common.entity.Ae02;
/*     */ import com.insigma.siis.local.business.oldage.bs.IndividualRolloutDTO;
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
/*     */ 
/*     */ public class IndividualRolloutBS
/*     */   extends IndividualRolloutEventBS
/*     */ {
/*     */   private IndividualRolloutDTO individualRolloutDTO;
/*     */   
/*     */   public IndividualRolloutDTO canChange(Long aac001, String param1) throws AppException {
/*  34 */     HBSession sess = HBUtil.getHBSession();
/*  35 */     this.individualRolloutDTO = new IndividualRolloutDTO();
/*  36 */     String hql = null;
/*  37 */     Double aae020 = Double.valueOf(0.0D);
/*     */     
/*  39 */     if (param1.equals("RTTRMT_CALC_CORP")) {
/*  40 */       hql = "from Ac60 t where t.id.aac001=:aac001 and t.id.eae003 in ('10','13','16')";
/*  41 */     } else if (param1.equals("RTTRMT_CALC_GOV")) {
/*  42 */       hql = "from Ac60 t where t.id.aac001=:aac001 and t.id.eae003='11'";
/*     */     } else {
/*  44 */       throw new AppException("鏆傚仠涓氬姟绫诲瀷璁剧疆涓嶆纭紒");
/*     */     } 
/*     */     
/*  47 */     Query query = sess.createQuery(hql);
/*  48 */     query.setLong("aac001", aac001.longValue());
/*  49 */     List<Ac60> Ac60List = query.list();
/*     */     
/*  51 */     if (Ac60List.isEmpty()) {
/*  52 */       throw new AppException("璇ヤ汉鍛樹笉浜彈璇ュ吇鑰侀€€浼戝緟閬囷紒");
/*     */     }
/*  54 */     if (((Ac60)Ac60List.get(0)).getAae116().equals("1")) {
/*  55 */       throw new AppException("璇ヤ汉鍛樺浜庢殏鍋滅姸鎬侊紒");
/*     */     }
/*  57 */     if (((Ac60)Ac60List.get(0)).getAae116().equals("2")) {
/*  58 */       throw new AppException("璇ヤ汉鍛樺浜庣粓姝㈢姸鎬侊紒");
/*     */     }
/*  60 */     this.individualRolloutDTO.setAaz159(((Ac60)Ac60List.get(0)).getAaz159());
/*     */ 
/*     */     
/*  63 */     if (param1.equals("RTTRMT_CALC_CORP")) {
/*  64 */       if (!BenefitPublicBS.isUserArea(((Ac60)Ac60List.get(0)).getAaz001())) {
/*  65 */         throw new AppException("鎮ㄦ病鏈夎鍗曚綅鐨勬搷浣滄潈闄愶紒");
/*     */       }
/*  67 */     } else if (param1.equals("RTTRMT_CALC_GOV") && 
/*  68 */       !BenefitPublicBS.isUserAreaSYYL(((Ac60)Ac60List.get(0)).getAaz001())) {
/*  69 */       throw new AppException("鎮ㄦ病鏈夎鍗曚綅鐨勬搷浣滄潈闄愶紒");
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  75 */     String hql_acd7 = "from Acd7 a where a.aac001=:aac001 and a.eae003=:eae003 and a.eac059='1001' order by a.aaz308 desc";
/*  76 */     Query query_acd7 = sess.createQuery(hql_acd7);
/*  77 */     query_acd7.setLong("aac001", aac001.longValue());
/*  78 */     query_acd7.setString("eae003", ((Ac60)Ac60List.get(0)).getId().getEae003());
/*  79 */     List<Acd7> Acd7List = query_acd7.list();
/*     */     
/*  81 */     if (Acd7List.size() > 0) {
/*  82 */       Long aaz002 = ((Acd7)Acd7List.get(0)).getAaz002();
/*  83 */       Ae02 ae02 = (Ae02)sess.load(Ae02.class, aaz002);
/*  84 */       if (ae02.getAae016().equals("0")) {
/*  85 */         throw new AppException("璇ヤ汉鍛橀€€浼戝緟閬囧凡缁忔殏鍋滐紝浣嗚繕鏈鏍革紝璇峰姞蹇鏍歌繘搴︼紒");
/*     */       }
/*     */     } 
/*     */     
/*  89 */     this.individualRolloutDTO.setEae003(((Ac60)Ac60List.get(0)).getId().getEae003());
/*  90 */     this.individualRolloutDTO.setAaz001(((Ac60)Ac60List.get(0)).getAaz001());
/*  91 */     this.individualRolloutDTO.setEac059("1001");
/*     */ 
/*     */ 
/*     */     
/*  95 */     OldAgeArchivesAlterEventBS orgInfoPublicBS = new OldAgeArchivesAlterEventBS();
/*  96 */     SaveOrgInsDTO orgInfoPublicDTO = orgInfoPublicBS.getInfoByAaz001(((Ac60)Ac60List.get(0)).getAaz001());
/*  97 */     this.individualRolloutDTO.setAab001(orgInfoPublicDTO.getAab001());
/*  98 */     this.individualRolloutDTO.setAab004(orgInfoPublicDTO.getAab004());
/*     */     
/* 100 */     List<FixBenefitItemDTO> oldLst = BenefitPayBS.retrieveFixBenefitItemsWithout(aac001, ((Ac60)Ac60List.get(0)).getId().getEae003()); int i;
/* 101 */     for (i = 0; i < oldLst.size(); i++) {
/* 102 */       String aaa036 = ((FixBenefitItemDTO)oldLst.get(i)).getAaa036();
/* 103 */       Query aa17Query = HBUtil.getHBSession().createQuery("select t.aaa037 from Aa17 t where t.aaa036=:aaa036");
/* 104 */       aa17Query.setString("aaa036", aaa036);
/* 105 */       String aaa037 = aa17Query.list().get(0);
/* 106 */       ((FixBenefitItemDTO)oldLst.get(i)).setAaa037(aaa037);
/*     */     } 
/* 108 */     this.individualRolloutDTO.setOldLst(oldLst);
/* 109 */     for (i = 0; i < oldLst.size(); i++) {
/* 110 */       Double aae019 = ((FixBenefitItemDTO)oldLst.get(i)).getAae019();
/* 111 */       aae020 = Double.valueOf(aae019.doubleValue() + aae020.doubleValue());
/*     */     } 
/* 113 */     this.individualRolloutDTO.setAae020(aae020);
/* 114 */     return this.individualRolloutDTO;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\oldage\bs\IndividualRolloutBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
