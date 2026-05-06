/*    */ package WEB.com.insigma.siis.local.module.unemploymentmgmt.insuretransout;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.odin.framework.sys.print.PrintManager;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PeopleInsuranceDTO;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.fundcollect.bs.PersonnelCollectBS;
/*    */ import com.insigma.siis.local.business.unemployment.bs.InsureTransInDTO;
/*    */ import com.insigma.siis.local.business.unemployment.bs.InsureTransOutEventBS;
/*    */ import com.insigma.siis.local.util.SysCal;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class InsureTransOutVS
/*    */   extends VSSupport
/*    */ {
/*    */   public InsureTransInDTO retriveInfo(Long aac001) throws AppException {
/* 21 */     return (new InsureTransOutEventBS()).retriveInfo(aac001);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Long save(InsureTransInDTO insureTransInDTO) throws AppException {
/* 29 */     Long aaz002 = BusinessLogBS.initializeBusLog("J10018", "2");
/* 30 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "JCA7");
/* 31 */     Long aae002 = (new SysCal()).getPyym();
/* 32 */     PersonnelCollectBS personnelCollectBS = new PersonnelCollectBS();
/* 33 */     PeopleInsuranceDTO personelDto = personnelCollectBS.getPersonInsureInfo(insureTransInDTO.getAac001(), "50");
/*    */     
/* 35 */     Long aaz159 = personelDto.getAaz159();
/* 36 */     if (personelDto.getAaz159() == null) {
/* 37 */       aaz159 = Long.valueOf(0L);
/*    */     }
/* 39 */     insureTransInDTO.setAaz308(aaz308);
/* 40 */     insureTransInDTO.setAaz002(aaz002);
/* 41 */     insureTransInDTO.setAae002(aae002);
/* 42 */     insureTransInDTO.setAaz159(aaz159);
/* 43 */     InsureTransOutEventBS insureTransInEventBS = new InsureTransOutEventBS();
/* 44 */     insureTransInEventBS.setInsureTransInDTO(insureTransInDTO);
/* 45 */     insureTransInEventBS.save();
/* 46 */     AuditManager.addAudit(aaz002);
/* 47 */     PrintManager.addBillPrint("YW02010015", "", "YWRZID " + aaz002, true, 1);
/* 48 */     return aaz002;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\modul\\unemploymentmgmt\insuretransout\InsureTransOutVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
