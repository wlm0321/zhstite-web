/*    */ package WEB.com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.medicalmgmt.common.bs.MedicalCommonBS;
/*    */ import com.insigma.siis.local.common.IEvent;
/*    */ import com.insigma.siis.local.module.medicalmgmt.chronicdiseaserecord.ChronicDiseaseRecordDTO;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ public class ChronicDiseaseRecordBS
/*    */   extends BSSupport
/*    */   implements IEvent
/*    */ {
/*    */   public ChronicDiseaseRecordDTO queryHistory(Long aac001) throws AppException {
/* 18 */     ChronicDiseaseRecordDTO dto = new ChronicDiseaseRecordDTO();
/*    */     try {
/* 20 */       MedicalCommonBS.getQualification1(aac001, HBUtil.getSysdate());
/* 21 */     } catch (Exception e) {
/* 22 */       if (e instanceof AppException) {
/* 23 */         dto.setFlag(-1);
/*    */       }
/*    */     } 
/* 26 */     HBSession sess = HBUtil.getHBSession();
/* 27 */     List<?> kc66List = sess
/* 28 */       .createQuery(
/* 29 */         " from Kc41 a, Kc66 b,Kb01 c where a.aaz267 = b.aaz267 and c.aaz107=b.aaz107 and a.aka083 = '37'  and a.aae140 in('20','25') and a.aae016='1' and a.aac001 =" + 
/*    */         
/* 31 */         aac001 + " order by a.aaz267").list();
/* 32 */     if (kc66List.isEmpty()) {
/* 33 */       dto.setFlag2(-1);
/*    */     }
/* 35 */     dto.setKc66List(kc66List);
/* 36 */     return dto;
/*    */   }
/*    */ 
/*    */   
/*    */   public Object save() throws AppException {
/* 41 */     return null;
/*    */   }
/*    */   
/*    */   public void load(Long aaz308) throws AppException {}
/*    */   
/*    */   public void audit() throws AppException {}
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\medicalbenefitapplymgmt\bs\ChronicDiseaseRecordBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
