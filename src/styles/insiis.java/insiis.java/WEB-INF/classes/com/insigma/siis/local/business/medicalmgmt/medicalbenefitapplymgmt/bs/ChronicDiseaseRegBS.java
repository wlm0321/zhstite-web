/*    */ package WEB.com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.medicalmgmt.common.bs.MedicalCommonBS;
/*    */ import com.insigma.siis.local.common.IEvent;
/*    */ import com.insigma.siis.local.module.medicalmgmt.chronicdiseasereg.ChronicDiseaseDTO;
/*    */ import java.util.List;
/*    */ 
/*    */ public class ChronicDiseaseRegBS
/*    */   extends BSSupport
/*    */   implements IEvent
/*    */ {
/*    */   public ChronicDiseaseDTO queryHistory(Long aac001) throws AppException {
/* 17 */     ChronicDiseaseDTO dto = new ChronicDiseaseDTO();
/*    */     try {
/* 19 */       MedicalCommonBS.getQualification1(aac001, HBUtil.getSysdate());
/* 20 */     } catch (Exception e) {
/* 21 */       if (e instanceof AppException) {
/* 22 */         dto.setFlag(-1);
/*    */       }
/*    */     } 
/* 25 */     HBSession sess = HBUtil.getHBSession();
/* 26 */     List<?> kc66List = sess
/* 27 */       .createQuery(
/* 28 */         " from Kc41 a, Kc66 b,Kb01 c where a.aaz267 = b.aaz267 and c.aaz107=b.aaz107 and a.aka083 = '37'  and a.aae140 in('20','25') and a.aae016='1' and a.aac001 =" + 
/*    */         
/* 30 */         aac001 + " order by a.aaz267").list();
/* 31 */     if (kc66List.isEmpty()) {
/* 32 */       dto.setFlag2(-1);
/*    */     }
/* 34 */     dto.setKc66List(kc66List);
/* 35 */     return dto;
/*    */   }
/*    */ 
/*    */   
/*    */   public Object save() throws AppException {
/* 40 */     return null;
/*    */   }
/*    */   
/*    */   public void load(Long aaz308) throws AppException {}
/*    */   
/*    */   public void audit() throws AppException {}
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\medicalbenefitapplymgmt\bs\ChronicDiseaseRegBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
