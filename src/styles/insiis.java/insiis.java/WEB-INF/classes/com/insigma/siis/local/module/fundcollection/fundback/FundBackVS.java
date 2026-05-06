/*     */ package WEB.com.insigma.siis.local.module.fundcollection.fundback;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.sys.print.PrintManager;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ArchiveQueryDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.OrgArchiveregEventBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.FillmedYearApplyBS;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.FundBackBS;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.OrgDeferredContrApplyBS;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.StaffFill;
/*     */ import com.insigma.siis.local.module.fundcollection.fundback.FundBackDTO;
/*     */ import com.insigma.siis.local.util.KeyAndValueDTO;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class FundBackVS
/*     */   extends VSSupport
/*     */ {
/*     */   public String getInsState(Long aac001) throws AppException {
/*  34 */     FundBackBS bs = new FundBackBS();
/*  35 */     return bs.getInsState(aac001);
/*     */   }
/*     */   
/*     */   public String getEab014(Long aaz001) throws AppException {
/*  39 */     return (new StaffFill()).getEab014(aaz001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<KeyAndValueDTO<Long, String>> getOrg(Long aac001) throws AppException {
/*  49 */     FundBackBS bs = new FundBackBS();
/*  50 */     List<KeyAndValueDTO<Long, String>> list = bs.getPersonnelInsuranceCompany(aac001.longValue());
/*  51 */     return list;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getAab033(Long aaz001) throws AppException {
/*  61 */     String aab454 = (new FillmedYearApplyBS()).getAab454(aaz001);
/*  62 */     String aab033 = "";
/*  63 */     if (aab454.equals("1") || aab454.equals("2")) {
/*  64 */       aab033 = "2";
/*     */     } else {
/*     */       
/*  67 */       String aab033_org = (new OrgDeferredContrApplyBS()).getAab033("10", aaz001);
/*  68 */       if (aab033_org.equals("2") || aab033_org.equals("4")) {
/*  69 */         aab033 = aab033_org;
/*     */       }
/*     */     } 
/*  72 */     return aab033;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<KeyAndValueDTO> getInsureType(Long aaz001, Long aac001) throws AppException {
/*  82 */     FundBackBS bs = new FundBackBS();
/*  83 */     List<KeyAndValueDTO> list_dto = bs.getAae140KeyAndValue(aaz001, aac001);
/*  84 */     List<KeyAndValueDTO> list_back = new ArrayList<KeyAndValueDTO>();
/*  85 */     for (int i = 0; i < list_dto.size(); i++) {
/*     */       
/*  87 */       KeyAndValueDTO dto = list_dto.get(i);
/*     */       
/*  89 */       list_back.add(dto);
/*     */     } 
/*     */     
/*  92 */     return list_back;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ArchiveQueryDTO getAc43Info(Long aac001, Long aae041, Long aae042, String ezd001, Long aaz001, String aae140) throws AppException {
/* 106 */     FundBackBS bs = new FundBackBS();
/* 107 */     return bs.getAc43Info(aac001, aae041, aae042, ezd001, aaz001, aae140);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Long save(FundBackDTO dto) throws AppException {
/* 116 */     Long aaz002 = null;
/*     */     try {
/* 118 */       aaz002 = BusinessLogBS.initializeBusLog("A20022", "1");
/* 119 */     } catch (Exception e) {
/* 120 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*     */     } 
/* 122 */     dto.setAaz002(aaz002);
/* 123 */     OrgArchiveregEventBS orgbs = new OrgArchiveregEventBS();
/*     */     try {
/* 125 */       dto.setAaz308(orgbs.getAaz308(dto.getAaz002(), "AC13"));
/* 126 */     } catch (Exception e) {
/* 127 */       throw new AppException("鐢熸垚閫€璐逛簨浠舵棩蹇椾俊鎭紝杩斿洖浜嬩欢ID鍑洪敊!", e);
/*     */     } 
/* 129 */     FundBackBS bs = new FundBackBS();
/*     */     
/* 131 */     bs.save(dto);
/* 132 */     AuditManager.addAudit(aaz002);
/* 133 */     if (dto.getAab033().equalsIgnoreCase("3")) {
/*     */ 
/*     */ 
/*     */       
/* 137 */       PrintManager.addBillPrint("JX01010019", "", "aaz002 " + aaz002, true, 1);
/* 138 */       PrintManager.addBillPrint("JX01010020", "", "aaz002 " + aaz002, true, 2);
/* 139 */       PrintManager.addBillPrint("JX01010021", "", "aaz002 " + aaz002, true, 3);
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 202 */     return aaz002;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long businessID) throws AppException {
/* 209 */     BusinessLogBS.eventAudit(businessID, (IEventAudit)new Object(this));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 224 */     PrintManager.addBillPrint("JX01010019", "", "aaz002 " + businessID, true, 1);
/* 225 */     PrintManager.addBillPrint("JX01010020", "", "aaz002 " + businessID, true, 2);
/* 226 */     PrintManager.addBillPrint("JX01010021", "", "aaz002 " + businessID, true, 3);
/* 227 */     BusinessLogBS.auditBusLog(businessID, "1", "1");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\fundcollection\fundback\FundBackVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
