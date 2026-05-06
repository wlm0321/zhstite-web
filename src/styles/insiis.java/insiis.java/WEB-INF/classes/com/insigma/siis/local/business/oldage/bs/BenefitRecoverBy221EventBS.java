/*     */ package WEB.com.insigma.siis.local.business.oldage.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.SaveOrgInsDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitPayBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitPublicBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.FixBenefitItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Acd7;
/*     */ import com.insigma.siis.local.business.common.entity.Ae02;
/*     */ import com.insigma.siis.local.business.oldage.bs.BenefitRecoverBy221DTO;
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
/*     */ public class BenefitRecoverBy221EventBS
/*     */ {
/*     */   public BenefitRecoverBy221DTO canChange(Long aac001, String param1) throws AppException {
/*  27 */     HBSession sess = HBUtil.getHBSession();
/*  28 */     BenefitRecoverBy221DTO benefitRecoverby221DTO = new BenefitRecoverBy221DTO();
/*  29 */     String hql = null;
/*     */ 
/*     */     
/*  32 */     hql = "from Ac60 t where t.id.aac001=:aac001 and t.id.eae003='13'";
/*     */ 
/*     */     
/*  35 */     Query query = sess.createQuery(hql);
/*  36 */     query.setLong("aac001", aac001.longValue());
/*  37 */     List<Ac60> Ac60List = query.list();
/*     */     
/*  39 */     if (Ac60List.isEmpty()) {
/*  40 */       throw new AppException("璇ヤ汉鍛樹笉浜彈璇ュ湡寰侀€€浼戝緟閬囷紒");
/*     */     }
/*     */     
/*  43 */     if (!((Ac60)Ac60List.get(0)).getAae116().equals("2")) {
/*  44 */       throw new AppException("璇ヤ汉鍛樺湡寰佸浜庢湭缁堟鐘舵€侊紒");
/*     */     }
/*  46 */     benefitRecoverby221DTO.setAaz159_land(((Ac60)Ac60List.get(0)).getAaz159());
/*     */ 
/*     */     
/*  49 */     if (param1.equals("RTTRMT_CALC_CORP")) {
/*  50 */       if (!BenefitPublicBS.isUserArea(((Ac60)Ac60List.get(0)).getAaz001())) {
/*  51 */         throw new AppException("鎮ㄦ病鏈夎鍗曚綅鐨勬搷浣滄潈闄愶紒");
/*     */       }
/*  53 */     } else if (param1.equals("RTTRMT_CALC_GOV") && 
/*  54 */       !BenefitPublicBS.isUserArea(((Ac60)Ac60List.get(0)).getAaz001())) {
/*  55 */       throw new AppException("鎮ㄦ病鏈夎鍗曚綅鐨勬搷浣滄潈闄愶紒");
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
/*  66 */     String hql_acd7 = "from Acd7 a where a.aac001=:aac001 and a.eae003=:eae003 and a.eac059='1002' order by a.aaz308 desc";
/*  67 */     Query query_acd7 = sess.createQuery(hql_acd7);
/*  68 */     query_acd7.setLong("aac001", aac001.longValue());
/*  69 */     query_acd7.setString("eae003", ((Ac60)Ac60List.get(0)).getId().getEae003());
/*  70 */     List<Acd7> Acd7List = query_acd7.list();
/*     */     
/*  72 */     if (Acd7List.size() > 0) {
/*  73 */       Long aaz002 = ((Acd7)Acd7List.get(0)).getAaz002();
/*  74 */       Ae02 ae02 = (Ae02)sess.load(Ae02.class, aaz002);
/*  75 */       if (ae02.getAae016().equals("0")) {
/*  76 */         throw new AppException("璇ヤ汉鍛橀€€浼戝緟閬囧凡缁忔仮澶嶏紝浣嗚繕鏈鏍革紝璇峰姞蹇鏍歌繘搴︼紒");
/*     */       }
/*     */     } 
/*     */ 
/*     */     
/*  81 */     benefitRecoverby221DTO.setEae003_land(((Ac60)Ac60List.get(0)).getId().getEae003());
/*  82 */     benefitRecoverby221DTO.setAaz001_land(((Ac60)Ac60List.get(0)).getAaz001());
/*  83 */     benefitRecoverby221DTO.setEac059("1002");
/*     */ 
/*     */ 
/*     */     
/*  87 */     OldAgeArchivesAlterEventBS orgInfoPublicBS = new OldAgeArchivesAlterEventBS();
/*  88 */     SaveOrgInsDTO orgInfoPublicDTO = orgInfoPublicBS.getInfoByAaz001(((Ac60)Ac60List.get(0)).getAaz001());
/*  89 */     benefitRecoverby221DTO.setAab001_land(orgInfoPublicDTO.getAab001());
/*  90 */     benefitRecoverby221DTO.setAab004_land(orgInfoPublicDTO.getAab004());
/*     */ 
/*     */ 
/*     */     
/*  94 */     List<FixBenefitItemDTO> landList = BenefitPayBS.retrieveFixBenefitItemsWithout(aac001, ((Ac60)Ac60List.get(0)).getId().getEae003());
/*  95 */     for (int i = 0; i < landList.size(); i++) {
/*  96 */       String aaa036 = ((FixBenefitItemDTO)landList.get(i)).getAaa036();
/*  97 */       Query aa17Query = HBUtil.getHBSession().createQuery("select t.aaa037 from Aa17 t where t.aaa036=:aaa036");
/*  98 */       aa17Query.setString("aaa036", aaa036);
/*  99 */       String aaa037 = aa17Query.list().get(0);
/* 100 */       ((FixBenefitItemDTO)landList.get(i)).setAaa037(aaa037);
/*     */     } 
/*     */     
/* 103 */     benefitRecoverby221DTO.setLandlist(landList);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 109 */     hql = "from Ac60 t where t.id.aac001=:aac001 and t.id.eae003='10' and t.aae116='0'";
/* 110 */     query = sess.createQuery(hql);
/* 111 */     query.setLong("aac001", aac001.longValue());
/* 112 */     Ac60List = query.list();
/* 113 */     if (Ac60List.isEmpty()) {
/* 114 */       throw new AppException("璇ヤ汉鍛樹笉浜彈鍏昏€侀€€浼戝緟閬囷紒");
/*     */     }
/*     */     
/* 117 */     benefitRecoverby221DTO.setEae003_old(((Ac60)Ac60List.get(0)).getId().getEae003());
/* 118 */     benefitRecoverby221DTO.setAaz001_old(((Ac60)Ac60List.get(0)).getAaz001());
/* 119 */     benefitRecoverby221DTO.setAaz159_old(((Ac60)Ac60List.get(0)).getAaz159());
/*     */     
/* 121 */     orgInfoPublicDTO = orgInfoPublicBS.getInfoByAaz001(((Ac60)Ac60List.get(0)).getAaz001());
/* 122 */     benefitRecoverby221DTO.setAab001_old(orgInfoPublicDTO.getAab001());
/* 123 */     benefitRecoverby221DTO.setAab004_old(orgInfoPublicDTO.getAab004());
/*     */ 
/*     */ 
/*     */     
/* 127 */     List<FixBenefitItemDTO> oldList = BenefitPayBS.retrieveFixBenefitItemsWithout(aac001, ((Ac60)Ac60List.get(0)).getId().getEae003());
/* 128 */     for (int j = 0; j < oldList.size(); j++) {
/* 129 */       String aaa036 = ((FixBenefitItemDTO)oldList.get(j)).getAaa036();
/* 130 */       Query aa17Query = HBUtil.getHBSession().createQuery("select t.aaa037 from Aa17 t where t.aaa036=:aaa036");
/* 131 */       aa17Query.setString("aaa036", aaa036);
/* 132 */       String aaa037 = aa17Query.list().get(0);
/* 133 */       ((FixBenefitItemDTO)oldList.get(j)).setAaa037(aaa037);
/*     */     } 
/*     */     
/* 136 */     benefitRecoverby221DTO.setOldlist(oldList);
/* 137 */     return benefitRecoverby221DTO;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\oldage\bs\BenefitRecoverBy221EventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
