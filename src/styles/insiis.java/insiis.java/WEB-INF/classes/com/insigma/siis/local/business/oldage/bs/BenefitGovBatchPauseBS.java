/*    */ package WEB.com.insigma.siis.local.business.oldage.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*    */ import com.insigma.siis.local.business.benefitpay.entity.Ac61;
/*    */ import com.insigma.siis.local.business.common.entity.Ac01;
/*    */ import com.insigma.siis.local.business.oldage.bs.BenefitGovBatchAdjustBS;
/*    */ import com.insigma.siis.local.business.oldage.bs.PersonInfoDTO;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ import org.hibernate.Query;
/*    */ 
/*    */ 
/*    */ public class BenefitGovBatchPauseBS
/*    */   extends BSSupport
/*    */ {
/*    */   public List<PersonInfoDTO> loadPersonInfo(Long aaz001, String aaa036) throws AppException {
/* 22 */     HBSession session = HBUtil.getHBSession();
/* 23 */     String hql_ac60 = "from Ac60 a where a.id.eae003='11' and a.aaz001=:aaz001 and a.aae116='0'  and exists (select b from Ac61 b where a.id.aac001=b.aac001 and b.aaa036='" + 
/* 24 */       aaa036 + "' and b.aae042 is null)";
/* 25 */     Query query_ac60 = session.createQuery(hql_ac60);
/* 26 */     query_ac60.setLong("aaz001", aaz001.longValue());
/* 27 */     List<Ac60> list_ac60 = query_ac60.list();
/* 28 */     if (list_ac60.size() < 1) {
/* 29 */       throw new AppException("璇ュ崟浣嶆病鏈夎寰呴亣椤圭洰浜哄憳锛?);
/*    */     }
/* 31 */     List<PersonInfoDTO> list = new ArrayList<PersonInfoDTO>();
/* 32 */     BenefitGovBatchAdjustBS bs = new BenefitGovBatchAdjustBS();
/* 33 */     for (Ac60 i : list_ac60) {
/* 34 */       PersonInfoDTO dto = new PersonInfoDTO();
/*    */       
/* 36 */       Query query_Ac61 = session.createQuery("from Ac61 a where a.aaa036='" + aaa036 + "' and  a.aac001=:aac001").setLong("aac001", i.getId().getAac001().longValue());
/* 37 */       List<Ac61> list_ac61 = query_Ac61.list();
/* 38 */       if (list_ac61.size() != 1) {
/* 39 */         throw new AppException("浜哄憳锛? + i.getId().getAac001() + "鏌ヨ鍑洪敊锛?);
/*    */       }
/* 41 */       Ac61 ac61 = query_Ac61.list().get(0);
/* 42 */       dto.setEae007(ac61.getAae041());
/* 43 */       dto.setEic101(ac61.getAae019());
/* 44 */       Ac01 ac01 = (Ac01)session.load(Ac01.class, i.getId().getAac001());
/* 45 */       BeanUtil.propertyCopy(ac01, dto);
/* 46 */       list.add(dto);
/*    */     } 
/*    */     
/* 49 */     return list;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\oldage\bs\BenefitGovBatchPauseBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
