/*    */ package WEB.com.insigma.siis.local.business.medicalmgmt.medicalorganizationmgmt.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalorganizationmgmt.bs.QueryMedOrgDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalorganizationmgmt.entity.Kb01;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class MedOrgQueryBS
/*    */   extends BSSupport
/*    */ {
/*    */   public Kb01 quryMedOrqInf(String aaz107) throws AppException {
/* 29 */     Kb01 kb01 = new Kb01();
/* 30 */     kb01 = (Kb01)HBUtil.getHBSession().get(Kb01.class, aaz107);
/* 31 */     return kb01;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public List<Kb01> quryMedOrqInf(QueryMedOrgDTO queryMedOrgDTO) throws AppException {
/* 44 */     Query query = HBUtil.getHBSession().createQuery(
/* 45 */         " from Kb01 where 1=1 and aae044 =:aae044 and ake020 =:ake020");
/* 46 */     query.setString("aae044", queryMedOrgDTO.getAae044());
/* 47 */     query.setString("ake020", queryMedOrgDTO.getAae044());
/* 48 */     List<Kb01> listKb01 = query.list();
/* 49 */     if (listKb01.size() <= 0) {
/* 50 */       throw new AppException("鎵句笉鍒板畾鐐瑰尰鐤楁満鏋勪俊鎭俊鎭?);
/*    */     }
/* 52 */     return listKb01;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\medicalorganizationmgmt\bs\MedOrgQueryBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
