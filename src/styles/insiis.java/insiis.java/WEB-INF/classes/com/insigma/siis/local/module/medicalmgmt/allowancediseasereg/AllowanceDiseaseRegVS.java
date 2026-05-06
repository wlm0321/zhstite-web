/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.allowancediseasereg;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*    */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*    */ import com.insigma.siis.local.business.medicalmgmt.common.bs.MedicalCommonBS;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.bs.AllowanceDiseaseRegBS;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.bs.AllowanceDiseaseRegDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.bs.EgDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalorganizationmgmt.bs.OrgInstitusectionDTO;
/*    */ import com.insigma.siis.local.util.KeyAndValueDTO;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class AllowanceDiseaseRegVS
/*    */   extends VSSupport
/*    */ {
/*    */   private Long aaz002;
/*    */   private Long aaz308;
/*    */   
/*    */   public void audit(Long aaz002) throws AppException {
/* 26 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/*    */ 
/*    */ 
/*    */     
/*    */     try {
/* 46 */       BusinessLogBS.auditBusLog(aaz002, "1", "1");
/* 47 */     } catch (Exception e) {
/* 48 */       throw new AppException("瀹℃牳鍑洪敊", e);
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(AllowanceDiseaseRegDTO adrDTO) throws AppException {
/* 57 */     Long aaz3081 = adrDTO.getAaz308();
/* 58 */     BusinessLogDTO logDto = new BusinessLogDTO();
/* 59 */     logDto.setAaa121("K10014");
/*    */     try {
/* 61 */       this.aaz002 = BusinessLogBS.initializeBusLog("K10014", "2");
/* 62 */       this.aaz308 = BusinessLogBS.initializeBusEvent(this.aaz002, "KC41");
/* 63 */     } catch (Exception e) {
/* 64 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*    */     } 
/* 66 */     AllowanceDiseaseRegBS eBS = new AllowanceDiseaseRegBS();
/* 67 */     adrDTO.setAaz002(this.aaz002);
/* 68 */     adrDTO.setAaz308(this.aaz308);
/* 69 */     eBS.saveInfo(adrDTO);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public EgDTO checkMsgInfo(Long aac001) throws AppException {
/* 79 */     MedicalCommonBS mcBS = new MedicalCommonBS();
/* 80 */     String dylb = MedicalCommonBS.getPerMedType(aac001);
/* 81 */     if (dylb.equals("11") || dylb.equals("12") || dylb.equals("21") || dylb.equals("22")) {
/* 82 */       AllowanceDiseaseRegBS edrBS = new AllowanceDiseaseRegBS();
/* 83 */       return edrBS.isTheBody(aac001);
/*    */     } 
/* 85 */     throw new AppException("璇ヤ汉鍛樹笉鍏佽鐧昏!");
/*    */   }
/*    */ 
/*    */   
/*    */   public List<KeyAndValueDTO> getAka035KeyAndValue(OrgInstitusectionDTO oiDTO) throws AppException {
/* 90 */     return (new AllowanceDiseaseRegBS()).getAka035KeyAndValue(oiDTO);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\allowancediseasereg\AllowanceDiseaseRegVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
