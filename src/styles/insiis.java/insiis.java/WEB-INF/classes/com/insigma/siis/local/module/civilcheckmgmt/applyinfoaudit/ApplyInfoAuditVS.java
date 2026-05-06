/*    */ package WEB.com.insigma.siis.local.module.civilcheckmgmt.applyinfoaudit;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.civilcheckmgmt.applyinfoaudit.ApplyInfoAuditBS;
/*    */ import com.insigma.siis.local.business.civilcheckmgmt.flowinfo.FlowInfoBS;
/*    */ import com.insigma.siis.local.business.civilmgmt.bs.CivilUtil;
/*    */ import com.insigma.siis.local.business.civilmgmt.bs.HK25DTO;
/*    */ import com.insigma.siis.local.business.civilmgmt.bs.InterfaceQueryDTO;
/*    */ import com.insigma.siis.local.business.yewuyingxiang.ImanDTO;
/*    */ import com.insigma.siis.local.business.yewuyingxiang.ImanListDTO;
/*    */ import com.insigma.siis.local.module.civilcheckmgmt.applyinfoaudit.ApplyInfoAuditFormDTO;
/*    */ import com.insigma.siis.local.module.civilmgmt.inforegmodify.AlterInfoDTO;
/*    */ import java.util.List;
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
/*    */ public class ApplyInfoAuditVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<HK25DTO> takeHK25(Long aac001) throws AppException {
/* 33 */     return (new ApplyInfoAuditBS()).takeInfo(aac001);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public AlterInfoDTO checkPerson(InterfaceQueryDTO dto) throws AppException {
/* 43 */     return (new FlowInfoBS()).checkPerson(dto);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(ApplyInfoAuditFormDTO dto) throws AppException {
/* 54 */     dto.setHkc037((new CivilUtil()).takeUserArea());
/* 55 */     (new ApplyInfoAuditBS()).save(dto);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public ImanDTO getImanList(Long opseno, String aaa121) throws AppException {
/* 64 */     return (new ApplyInfoAuditBS()).GetImageList(opseno, aaa121);
/*    */   }
/*    */   
/*    */   public List<ImanListDTO> getImanList1(Long opseno, String aaa121) throws AppException {
/* 68 */     return (new ApplyInfoAuditBS()).getImanList(opseno, aaa121);
/*    */   }
/*    */ 
/*    */   
/*    */   public ImanDTO getImanAcceptNo(String businessType) {
/* 73 */     return (new ApplyInfoAuditBS()).getImanAcceptNo(businessType);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\civilcheckmgmt\applyinfoaudit\ApplyInfoAuditVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
