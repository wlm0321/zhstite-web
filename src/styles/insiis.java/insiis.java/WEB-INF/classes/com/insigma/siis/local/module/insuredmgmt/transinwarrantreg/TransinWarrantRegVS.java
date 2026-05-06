/*     */ package WEB.com.insigma.siis.local.module.insuredmgmt.transinwarrantreg;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.sys.print.PrintManager;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.TransinWarrantRegEventBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.finance.bs.PublicDefrayal;
/*     */ import com.insigma.siis.local.module.insuredmgmt.transinwarrantreg.TransinWarrantInsureDTO;
/*     */ import com.insigma.siis.local.module.insuredmgmt.transinwarrantreg.TransinWarrantRegDTO;
/*     */ import com.insigma.siis.local.util.KeyAndValueDTO;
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
/*     */ public class TransinWarrantRegVS
/*     */   extends VSSupport
/*     */ {
/*     */   public List<KeyAndValueDTO<Long, String>> getCommunityBulwarkAccount(String aaa121) throws AppException {
/*  30 */     PublicDefrayal defrayal = new PublicDefrayal();
/*  31 */     return defrayal.getCommunityBulwarkAccount(aaa121);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getPersonTransinWarrantInfo(Long aac001) throws AppException {
/*  41 */     PersonPublicBS bs = new PersonPublicBS();
/*  42 */     return bs.getPersonTransinWarrantInfo(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Long save(TransinWarrantRegDTO dto) throws AppException {
/*  51 */     Long aaz002 = null;
/*     */     try {
/*  53 */       aaz002 = BusinessLogBS.initializeBusLog("A20102", "1");
/*  54 */     } catch (Exception e) {
/*  55 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*     */     } 
/*  57 */     dto.setAaz002(aaz002);
/*  58 */     TransinWarrantRegEventBS bs = new TransinWarrantRegEventBS();
/*  59 */     dto.setEzz004(bs.getEzz004());
/*  60 */     bs.setDto(dto);
/*  61 */     boolean flag = false;
/*  62 */     if ("10".equalsIgnoreCase(dto.getAae140qiye()) && dto.getEad014qiye() != null) {
/*  63 */       TransinWarrantInsureDTO insureDto = new TransinWarrantInsureDTO();
/*  64 */       insureDto.setAae140(dto.getAae140qiye());
/*  65 */       insureDto.setEad014(dto.getEad014qiye());
/*  66 */       bs.setInsureDto(insureDto);
/*  67 */       bs.save();
/*  68 */       flag = true;
/*     */     } 
/*  70 */     if ("11".equalsIgnoreCase(dto.getAae140jiguan()) && dto.getEad014jiguan() != null) {
/*  71 */       TransinWarrantInsureDTO insureDto = new TransinWarrantInsureDTO();
/*  72 */       insureDto.setAae140(dto.getAae140jiguan());
/*  73 */       insureDto.setEad014(dto.getEad014jiguan());
/*  74 */       bs.setInsureDto(insureDto);
/*  75 */       bs.save();
/*  76 */       flag = true;
/*     */     } 
/*  78 */     if ("20".equalsIgnoreCase(dto.getAae140yiliao()) && dto.getEad014yiliao() != null) {
/*  79 */       TransinWarrantInsureDTO insureDto = new TransinWarrantInsureDTO();
/*  80 */       insureDto.setAae140(dto.getAae140yiliao());
/*  81 */       insureDto.setEad014(dto.getEad014yiliao());
/*  82 */       bs.setInsureDto(insureDto);
/*  83 */       bs.save();
/*  84 */       flag = true;
/*     */     } 
/*  86 */     if (!flag) {
/*  87 */       throw new AppException("寮傚湴杞叆蹇呴』鏈夎浆鍏ョ殑闄╃锛侊紒锛?);
/*     */     }
/*  89 */     AuditManager.addAudit(aaz002);
/*  90 */     return aaz002;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/*  98 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/* 117 */     BusinessLogBS.auditBusLog(aaz002, "1", "1");
/* 118 */     PrintManager.addBillPrint("YW01010041", "", "AAZ002 " + aaz002, true, 1);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\insuredmgmt\transinwarrantreg\TransinWarrantRegVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
