/*    */ package WEB.com.insigma.siis.local.business.oldage.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.util.DateUtil;
/*    */ import com.insigma.siis.local.business.benefitpay.bs.BenefitChangeDTO;
/*    */ import com.insigma.siis.local.business.benefitpay.bs.BenefitChangeEventBS;
/*    */ import com.insigma.siis.local.business.oldage.bs.BenefitBatchPauseDTO;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ import org.hibernate.Query;
/*    */ import org.hibernate.SQLQuery;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class BenefitBatchPauseEventBS
/*    */   extends BenefitChangeEventBS
/*    */ {
/*    */   public BenefitChangeDTO retriveInfo(Long aac001) {
/* 24 */     Query query = HBUtil.getHBSession().createQuery("select m.aaz159,m.id.eae003,m.aaz001 from Ac60 m where m.id.aac001=:aac001 ").setLong("aac001", aac001.longValue());
/* 25 */     BenefitChangeDTO benefitChangeDTO = new BenefitChangeDTO();
/* 26 */     benefitChangeDTO.setAaz159(Long.valueOf(String.valueOf(((Object[])query.list().get(0))[0])));
/* 27 */     benefitChangeDTO.setEae003(String.valueOf(((Object[])query.list().get(0))[1]));
/* 28 */     benefitChangeDTO.setAaz001(Long.valueOf(String.valueOf(((Object[])query.list().get(0))[2])));
/* 29 */     return benefitChangeDTO;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public List<BenefitBatchPauseDTO> retrivePerson(String aae002) throws AppException {
/* 38 */     String sql = "select a.aac001,c.eac001,c.aac003,c.aae135,a.aic161,a.aic162,b.eae007 ,b.aaz159   from ic10 a,ac60 b,ac01 c \twhere a.aac001=b.aac001 and a.aac001=c.aac001 and a.aae140 in ('10','11')    and a.aac001 in (select aac001 from ic09 where aae002=" + 
/*    */ 
/*    */ 
/*    */       
/* 42 */       aae002 + ")" + 
/* 43 */       "\tand b.eae003 in ('10','11') and b.aae116='0' and b.eae007<=sbp_common.F_GetSysPyym(sysdate)" + 
/* 44 */       "\tand exists (select 1 from ac43 x where x.aac001=a.aac001 and x.aae140 in ('10','11') and x.aae078='0')" + 
/* 45 */       "  order by c.eac001";
/* 46 */     SQLQuery sQLQuery = HBUtil.getHBSession().createSQLQuery(sql);
/* 47 */     List<BenefitBatchPauseDTO> BenefitBatchPauseLst = new ArrayList<BenefitBatchPauseDTO>();
/* 48 */     if (!sQLQuery.list().isEmpty()) {
/* 49 */       List<?> list = sQLQuery.list();
/* 50 */       for (int i = 0; i < list.size(); i++) {
/* 51 */         BenefitBatchPauseDTO benefitBatchPauseDTO = new BenefitBatchPauseDTO();
/* 52 */         benefitBatchPauseDTO.setAac001(Long.valueOf(String.valueOf(((Object[])list.get(i))[0])));
/* 53 */         benefitBatchPauseDTO.setEac001(String.valueOf(((Object[])list.get(i))[1]));
/* 54 */         benefitBatchPauseDTO.setAac003(String.valueOf(((Object[])list.get(i))[2]));
/* 55 */         benefitBatchPauseDTO.setAae135(String.valueOf(((Object[])list.get(i))[3]));
/* 56 */         benefitBatchPauseDTO.setAic161(String.valueOf(((Object[])list.get(i))[4]));
/* 57 */         benefitBatchPauseDTO.setAic162(DateUtil.parseDate(String.valueOf(((Object[])list.get(i))[5])));
/* 58 */         benefitBatchPauseDTO.setEae007(Long.valueOf(String.valueOf(((Object[])list.get(i))[6])));
/* 59 */         benefitBatchPauseDTO.setAaz159(Long.valueOf(String.valueOf(((Object[])list.get(i))[7])));
/* 60 */         BenefitBatchPauseLst.add(benefitBatchPauseDTO);
/*    */       } 
/*    */     } 
/*    */     
/* 64 */     return BenefitBatchPauseLst;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\oldage\bs\BenefitBatchPauseEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
