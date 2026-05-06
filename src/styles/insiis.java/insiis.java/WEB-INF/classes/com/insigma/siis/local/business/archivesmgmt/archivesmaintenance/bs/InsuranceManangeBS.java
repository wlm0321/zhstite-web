/*    */ package WEB.com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.CollectRuleDTO;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.UnitsPublicBS;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.PersonInsurancesDTO;
/*    */ import java.util.ArrayList;
/*    */ import java.util.Iterator;
/*    */ import java.util.List;
/*    */ import org.hibernate.SQLQuery;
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
/*    */ public class InsuranceManangeBS
/*    */ {
/*    */   public List<PersonInsurancesDTO> getPersonInsurance(Long aaz001, String eac066, Long aae035) throws AppException {
/* 26 */     UnitsPublicBS upbs = new UnitsPublicBS();
/* 27 */     List<PersonInsurancesDTO> list = null;
/* 28 */     HBSession session = HBUtil.getHBSession();
/* 29 */     SQLQuery query = session.createSQLQuery("Select a.aae140,a.ezd001,a.aab033,a.aaz289,a.eac086,a.eaa018 From Ab02 a,Ea34 b Where a.aae140 = b.aae140 And a.ezd001 = b.ezd001 And a.aaz001 = :aaz001 And a.aab051 = '1' And b.aae100 = '1' And b.eac066 = :eac066");
/*    */     
/* 31 */     query.setLong("aaz001", aaz001.longValue());
/* 32 */     query.setString("eac066", eac066);
/* 33 */     Iterator<Object[]> ite = query.list().iterator();
/* 34 */     if (ite.hasNext()) {
/* 35 */       list = new ArrayList<PersonInsurancesDTO>();
/* 36 */       while (ite.hasNext()) {
/* 37 */         PersonInsurancesDTO dto = new PersonInsurancesDTO();
/* 38 */         Object[] obj = ite.next();
/* 39 */         if (obj[0] != null)
/* 40 */           dto.setAae140(obj[0].toString()); 
/* 41 */         if (obj[1] != null)
/* 42 */           dto.setEzd001(obj[1].toString()); 
/* 43 */         if (obj[2] != null)
/* 44 */           dto.setAab033(obj[2].toString()); 
/* 45 */         if (obj[3] != null)
/* 46 */           dto.setAaz289(Long.valueOf(obj[3].toString())); 
/* 47 */         if (obj[4] != null)
/* 48 */           dto.setEac086(obj[4].toString()); 
/* 49 */         if (obj[5] != null) {
/* 50 */           dto.setEaa018(obj[5].toString());
/*    */         }
/* 52 */         CollectRuleDTO ruledto = upbs.getAic020ByPayBaseControl(dto.getAaz289(), aae035);
/* 53 */         if (ruledto != null) {
/* 54 */           dto.setAae180_lower(ruledto.getAae180_lower());
/* 55 */           dto.setAae180_upper(ruledto.getAae180_upper());
/*    */         } else {
/* 57 */           dto.setAae180_lower(Double.valueOf(0.0D));
/* 58 */           dto.setAae180_upper(Double.valueOf(0.0D));
/*    */         } 
/*    */         
/* 61 */         list.add(dto);
/*    */       } 
/*    */     } 
/* 64 */     return list;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\archivesmgmt\archivesmaintenance\bs\InsuranceManangeBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
