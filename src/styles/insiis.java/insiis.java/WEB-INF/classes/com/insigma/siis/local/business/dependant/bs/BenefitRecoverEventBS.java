/*    */ package WEB.com.insigma.siis.local.business.dependant.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.business.benefitpay.bs.BenefitChangeEventBS;
/*    */ import com.insigma.siis.local.business.benefitpay.bs.BenefitPayBS;
/*    */ import com.insigma.siis.local.business.benefitpay.bs.FixBenefitItemDTO;
/*    */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitItemDTO;
/*    */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*    */ import com.insigma.siis.local.business.dependant.bs.BenefitRecoverDTO;
/*    */ import java.util.ArrayList;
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
/*    */ public class BenefitRecoverEventBS
/*    */   extends BenefitChangeEventBS
/*    */ {
/*    */   private BenefitRecoverDTO benefitRecoverDTO;
/*    */   
/*    */   public BenefitRecoverDTO canChange(Long aac001) throws AppException {
/* 30 */     Query query = HBUtil.getHBSession().createQuery("from Ac60 t where t.id.aac001=:aac001 and t.id.eae003 in ('90','91','92','93')");
/* 31 */     query.setLong("aac001", aac001.longValue());
/* 32 */     List<Ac60> Ac60Lst = query.list();
/* 33 */     if (Ac60Lst.isEmpty()) {
/* 34 */       throw new AppException("璇ヤ汉鍛樹笉浜彈渚涘吇寰呴亣!");
/*    */     }
/* 36 */     if (((Ac60)Ac60Lst.get(0)).getAae116().equals("0")) {
/* 37 */       throw new AppException("璇ヤ汉鍛樺浜庢仮澶嶇姸鎬侊紒");
/*    */     }
/* 39 */     if (((Ac60)Ac60Lst.get(0)).getAae116().equals("2")) {
/* 40 */       throw new AppException("璇ヤ汉鍛樺浜庣粓姝㈢姸鎬侊紒");
/*    */     }
/*    */     
/* 43 */     Query acd7Query = HBUtil.getHBSession().createQuery("select t.eac061 from Acd7 t where t.aac001=:aac001 and t.eae003 in ('90','91','92','93') order by t.eac061 desc");
/* 44 */     acd7Query.setLong("aac001", aac001.longValue());
/* 45 */     List<Long> eac061Lst = acd7Query.list();
/* 46 */     this.benefitRecoverDTO = new BenefitRecoverDTO();
/* 47 */     if (!eac061Lst.isEmpty()) {
/* 48 */       this.benefitRecoverDTO.setEac061(eac061Lst.get(0));
/*    */     }
/* 50 */     this.benefitRecoverDTO.setEae003(((Ac60)Ac60Lst.get(0)).getId().getEae003());
/* 51 */     this.benefitRecoverDTO.setAaz001(((Ac60)Ac60Lst.get(0)).getAaz001());
/* 52 */     this.benefitRecoverDTO.setEac059("2002");
/* 53 */     List<FixBenefitItemDTO> oldLst = BenefitPayBS.retrieveFixBenefitItems(aac001, ((Ac60)Ac60Lst.get(0)).getId().getEae003());
/* 54 */     for (int i = 0; i < oldLst.size(); i++) {
/* 55 */       String aaa036 = ((FixBenefitItemDTO)oldLst.get(i)).getAaa036();
/* 56 */       Query aa17Query = HBUtil.getHBSession().createQuery("select t.aaa037 from Aa17 t where t.aaa036=:aaa036");
/* 57 */       aa17Query.setString("aaa036", aaa036);
/* 58 */       String aaa037 = aa17Query.list().get(0);
/* 59 */       ((FixBenefitItemDTO)oldLst.get(i)).setAaa037(aaa037);
/*    */     } 
/* 61 */     Long aaz159 = new Long(0L);
/* 62 */     Query aaz159Query = HBUtil.getHBSession().createQuery("select t.aaz159 from Ac60 t where t.id.aac001=:aac001 and t.id.eae003 in ('90','91','92','93')");
/* 63 */     aaz159Query.setLong("aac001", aac001.longValue());
/* 64 */     List<Long> aaz159Lst = aaz159Query.list();
/* 65 */     if (!aaz159Lst.isEmpty()) {
/* 66 */       aaz159 = aaz159Lst.get(0);
/*    */     } else {
/*    */       
/* 69 */       throw new AppException("璇ヤ汉鍛樹笉浜彈渚涘吇寰呴亣!");
/*    */     } 
/* 71 */     this.benefitRecoverDTO.setAaz159(aaz159);
/* 72 */     this.benefitRecoverDTO.setOldLst(oldLst);
/* 73 */     return this.benefitRecoverDTO;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public BenefitRecoverDTO calcOnceBenefit(Long aac001, String eae003, Long eac061) throws AppException {
/* 84 */     List<FixBenefitItemDTO> oldLst = BenefitPayBS.retrieveFixBenefitItems(aac001, eae003);
/* 85 */     List<OnceBenefitItemDTO> items = new ArrayList<OnceBenefitItemDTO>();
/* 86 */     for (int i = 0; i < oldLst.size(); i++) {
/* 87 */       OnceBenefitItemDTO onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 88 */       BeanUtil.propertyCopy(oldLst.get(i), onceBenefitItemDTO);
/* 89 */       onceBenefitItemDTO.setAae041(eac061);
/* 90 */       onceBenefitItemDTO.setAae042(null);
/* 91 */       items.add(onceBenefitItemDTO);
/*    */     } 
/* 93 */     BenefitPayBS.calcOnceBenefit(aac001, items);
/* 94 */     this.benefitRecoverDTO = new BenefitRecoverDTO();
/* 95 */     this.benefitRecoverDTO.setItems(items);
/* 96 */     return this.benefitRecoverDTO;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\dependant\bs\BenefitRecoverEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
