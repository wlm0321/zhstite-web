/*    */ package WEB.com.insigma.siis.local.business.ruralmgmt.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.SaveOrgInsDTO;
/*    */ import com.insigma.siis.local.business.benefitpay.bs.BenefitChangeEventBS;
/*    */ import com.insigma.siis.local.business.benefitpay.bs.BenefitPayBS;
/*    */ import com.insigma.siis.local.business.benefitpay.bs.FixBenefitItemDTO;
/*    */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*    */ import com.insigma.siis.local.business.benefitpay.entity.Acd7;
/*    */ import com.insigma.siis.local.business.common.entity.Ae02;
/*    */ import com.insigma.siis.local.business.oldage.bs.BenefitPauseDTO;
/*    */ import com.insigma.siis.local.business.oldage.bs.OldAgeArchivesAlterEventBS;
/*    */ import java.util.List;
/*    */ import org.hibernate.Query;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class BenefitPauseEventBS
/*    */   extends BenefitChangeEventBS
/*    */ {
/*    */   private BenefitPauseDTO benefitPauseDTO;
/*    */   
/*    */   public BenefitPauseDTO canChange(Long aac001) throws AppException {
/* 32 */     HBSession sess = HBUtil.getHBSession();
/* 33 */     this.benefitPauseDTO = new BenefitPauseDTO();
/* 34 */     String hql = null;
/*    */     
/* 36 */     hql = "from Ac60 t where t.id.aac001=:aac001 and t.id.eae003='14'";
/*    */     
/* 38 */     Query query = sess.createQuery(hql);
/* 39 */     query.setLong("aac001", aac001.longValue());
/* 40 */     List<Ac60> Ac60List = query.list();
/*    */     
/* 42 */     if (Ac60List.isEmpty()) {
/* 43 */       throw new AppException("璇ヤ汉鍛樹笉浜彈璇ュ吇鑰侀€€浼戝緟閬囷紒");
/*    */     }
/* 45 */     if (((Ac60)Ac60List.get(0)).getAae116().equals("1")) {
/* 46 */       throw new AppException("璇ヤ汉鍛樺浜庢殏鍋滅姸鎬侊紒");
/*    */     }
/* 48 */     if (((Ac60)Ac60List.get(0)).getAae116().equals("2")) {
/* 49 */       throw new AppException("璇ヤ汉鍛樺浜庣粓姝㈢姸鎬侊紒");
/*    */     }
/* 51 */     this.benefitPauseDTO.setAaz159(((Ac60)Ac60List.get(0)).getAaz159());
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 56 */     String hql_acd7 = "from Acd7 a where a.aac001=:aac001 and a.eae003=:eae003 and a.eac059='9001' order by a.aaz308 desc";
/* 57 */     Query query_acd7 = sess.createQuery(hql_acd7);
/* 58 */     query_acd7.setLong("aac001", aac001.longValue());
/* 59 */     query_acd7.setString("eae003", ((Ac60)Ac60List.get(0)).getId().getEae003());
/* 60 */     List<Acd7> Acd7List = query_acd7.list();
/*    */     
/* 62 */     if (Acd7List.size() > 0) {
/* 63 */       Long aaz002 = ((Acd7)Acd7List.get(0)).getAaz002();
/* 64 */       Ae02 ae02 = (Ae02)sess.load(Ae02.class, aaz002);
/* 65 */       if (ae02.getAae016().equals("0")) {
/* 66 */         throw new AppException("璇ヤ汉鍛橀€€浼戝緟閬囧凡缁忔殏鍋滐紝浣嗚繕鏈鏍革紝璇峰姞蹇鏍歌繘搴︼紒");
/*    */       }
/*    */     } 
/*    */     
/* 70 */     this.benefitPauseDTO.setEae003(((Ac60)Ac60List.get(0)).getId().getEae003());
/* 71 */     this.benefitPauseDTO.setAaz001(((Ac60)Ac60List.get(0)).getAaz001());
/* 72 */     this.benefitPauseDTO.setEac059("9001");
/*    */ 
/*    */ 
/*    */     
/* 76 */     OldAgeArchivesAlterEventBS orgInfoPublicBS = new OldAgeArchivesAlterEventBS();
/* 77 */     SaveOrgInsDTO orgInfoPublicDTO = orgInfoPublicBS.getInfoByAaz001(((Ac60)Ac60List.get(0)).getAaz001());
/* 78 */     this.benefitPauseDTO.setAab001(orgInfoPublicDTO.getAab001());
/* 79 */     this.benefitPauseDTO.setAab004(orgInfoPublicDTO.getAab004());
/*    */     
/* 81 */     List<FixBenefitItemDTO> oldLst = BenefitPayBS.retrieveFixBenefitItems(aac001, ((Ac60)Ac60List.get(0)).getId().getEae003());
/* 82 */     for (int i = 0; i < oldLst.size(); i++) {
/* 83 */       String aaa036 = ((FixBenefitItemDTO)oldLst.get(i)).getAaa036();
/* 84 */       Query aa17Query = HBUtil.getHBSession().createQuery("select t.aaa037 from Aa17 t where t.aaa036=:aaa036");
/* 85 */       aa17Query.setString("aaa036", aaa036);
/* 86 */       String aaa037 = aa17Query.list().get(0);
/* 87 */       ((FixBenefitItemDTO)oldLst.get(i)).setAaa037(aaa037);
/*    */     } 
/* 89 */     this.benefitPauseDTO.setOldLst(oldLst);
/* 90 */     return this.benefitPauseDTO;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\ruralmgmt\bs\BenefitPauseEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
