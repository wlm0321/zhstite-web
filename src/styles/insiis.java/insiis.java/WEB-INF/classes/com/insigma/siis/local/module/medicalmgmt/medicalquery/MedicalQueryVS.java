/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.medicalquery;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.civilmedical.entity.Hkm1;
/*    */ import com.insigma.siis.local.business.medicalmgmt.blacklistmgmt.entity.Kc53;
/*    */ import com.insigma.siis.local.business.medicalmgmt.common.entity.Ac58;
/*    */ import com.insigma.siis.local.business.medicalmgmt.common.entity.Ac59;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalquery.Ac58DTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalquery.AccountCardDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalquery.AccountDetailInfoDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalquery.Kc40DTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalquery.Kc51DTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalquery.MedicalFreeDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalquery.MedicalQueryBS;
/*    */ import java.util.List;
/*    */ 
/*    */ public class MedicalQueryVS
/*    */   extends VSSupport {
/*    */   public Kc40DTO queryByYear(Long aac001, String year, String eae020) throws AppException {
/* 21 */     return (new MedicalQueryBS()).queryByYear(aac001, year, eae020);
/*    */   }
/*    */   public List<Kc51DTO> getMedicalInfo(Long aac001) throws AppException {
/* 24 */     return (new MedicalQueryBS()).getMedicalInfo(aac001);
/*    */   }
/*    */   public AccountCardDTO getAccountInfo(Long aac001) throws AppException {
/* 27 */     return (new MedicalQueryBS()).getAccountInfo(aac001);
/*    */   }
/*    */   public List<Ac58> getPersonAccountInfo(Long aac001, String aae001) throws AppException {
/* 30 */     return (new MedicalQueryBS()).getPersonAccountInfo(aac001, aae001);
/*    */   }
/*    */   public List<Ac59> getAccountDetailInfo(AccountDetailInfoDTO dto) throws AppException {
/* 33 */     return (new MedicalQueryBS()).getAccountDetailInfo(dto);
/*    */   }
/*    */   public List<Kc53> getBlacklistInfo(Long aac001) throws AppException {
/* 36 */     return (new MedicalQueryBS()).getBlacklistInfo(aac001);
/*    */   }
/*    */   public List<?> getMedicalFreeInfo(MedicalFreeDTO dto) throws AppException {
/* 39 */     return (new MedicalQueryBS()).getMedicalFreeInfo(dto);
/*    */   }
/*    */   public Ac58DTO getAccountSum(Long aac001) throws AppException {
/* 42 */     return (new MedicalQueryBS()).getAccountSum(aac001);
/*    */   }
/*    */   public Hkm1 getRescueObject(Long aac001) throws AppException {
/* 45 */     return (new MedicalQueryBS()).getRescueObject(aac001);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\medicalquery\MedicalQueryVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
