/*     */ package WEB.com.insigma.siis.local.module.accoutmgmt.oldagetransout;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.sys.print.PrintManager;
/*     */ import com.insigma.odin.framework.util.Arith;
/*     */ import com.insigma.siis.local.business.accountmanage.bs.OldAgeTransOutDTO;
/*     */ import com.insigma.siis.local.business.accountmanage.bs.OldagePayBaseParaDTO;
/*     */ import com.insigma.siis.local.business.accountmanage.bs.OldageTransOutBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.BeneFitOnlinePayBS;
/*     */ import com.insigma.siis.local.business.oldage.bs.BenefitDTO;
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
/*     */ 
/*     */ 
/*     */ public class OldageTransOutVS
/*     */   extends VSSupport
/*     */ {
/*     */   private Long aaz002;
/*     */   
/*     */   public KeyAndValueDTO<String, List<KeyAndValueDTO<String, String>>> getCheckPerson(Long aac001) throws AppException {
/*  37 */     return (new OldageTransOutBS()).getCheckPerson(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Long checkPersonInsure(Long aac001, String aae140) throws AppException {
/*  48 */     return (new BeneFitOnlinePayBS()).checkPersonInsure(aac001, aae140, null);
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
/*     */   public OldAgeTransOutDTO calculateOldAgeTransOut(Long aac001, String aae140, Long aae030, String eac071, String eac165) throws AppException {
/*  61 */     BeneFitOnlinePayBS bs = new BeneFitOnlinePayBS();
/*  62 */     OldageTransOutBS bsout = new OldageTransOutBS();
/*  63 */     Long aaz159 = bs.checkPersonInsure(aac001, aae140, null);
/*  64 */     List<BenefitDTO> list_aaz159 = new ArrayList<BenefitDTO>();
/*  65 */     BenefitDTO dto = new BenefitDTO();
/*  66 */     dto.setAae140(aae140);
/*  67 */     dto.setAaz159(aaz159);
/*  68 */     list_aaz159.add(dto);
/*  69 */     String eac040 = null;
/*  70 */     if ("2".equals(eac071)) {
/*  71 */       eac040 = "3";
/*  72 */     } else if ("3".equals(eac071)) {
/*  73 */       eac040 = "6";
/*     */     } 
/*  75 */     bs.OldAccountAccrual(list_aaz159, eac040, aae030);
/*     */     
/*  77 */     bs.createElementInfo(aac001, aae030);
/*     */     
/*  79 */     OldAgeTransOutDTO olddto = bsout.getIncumbencyPersonnelAccount(aaz159, aac001, aae140);
/*     */     
/*  81 */     Long aae042 = bs.getAae041(list_aaz159, aac001, eac040);
/*  82 */     olddto.setLasttime(aae042);
/*     */     
/*  84 */     Double uniformraise = bsout.getUniformRaise(aaz159, eac040, eac165);
/*  85 */     olddto.setTcbf(uniformraise);
/*     */     
/*  87 */     List<OldagePayBaseParaDTO> list = bsout.getOldAgePayBaseInfo(aac001);
/*  88 */     olddto.setList(list);
/*  89 */     double zyze = Arith.add(olddto.getLateryearmoney().doubleValue(), olddto.getTcbf().doubleValue());
/*  90 */     olddto.setZyze(Double.valueOf(zyze));
/*  91 */     return olddto;
/*     */   }
/*     */   
/*     */   public Long save(OldAgeTransOutDTO dto) throws AppException {
/*  95 */     BusinessLogDTO logDto = new BusinessLogDTO();
/*  96 */     if ("10".equals(dto.getAae140()) && "2".equals(dto.getEac071())) {
/*  97 */       logDto.setAaa121("A20027");
/*  98 */     } else if ("10".equals(dto.getAae140()) && "3".equals(dto.getEac071())) {
/*  99 */       logDto.setAaa121("A20029");
/* 100 */     } else if ("11".equals(dto.getAae140()) && "2".equals(dto.getEac071())) {
/* 101 */       logDto.setAaa121("A20028");
/* 102 */     } else if ("11".equals(dto.getAae140()) && "3".equals(dto.getEac071())) {
/* 103 */       logDto.setAaa121("A20120");
/*     */     } 
/*     */     try {
/* 106 */       this.aaz002 = BusinessLogBS.initializeBusLog(logDto.getAaa121(), "2");
/* 107 */     } catch (Exception e) {
/* 108 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*     */     } 
/* 110 */     OldageTransOutBS bs = new OldageTransOutBS(this.aaz002, dto);
/* 111 */     bs.save();
/* 112 */     AuditManager.addAudit(this.aaz002);
/* 113 */     if ("2".equalsIgnoreCase(dto.getEac071())) {
/* 114 */       PrintManager.addBillPrint("JX04210001", "", "aaz002 " + this.aaz002, true, 1);
/* 115 */       PrintManager.addBillPrint("JX04210002", "", "aaz002 " + this.aaz002, true, 2);
/*     */     }
/* 117 */     else if ("3".equalsIgnoreCase(dto.getEac071())) {
/* 118 */       PrintManager.addBillPrint("JX04210005", "", "aaz002 " + this.aaz002, true, 1);
/* 119 */       PrintManager.addBillPrint("JX04210008", "", "aaz002 " + this.aaz002, true, 2);
/*     */     } 
/* 121 */     return this.aaz002;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public OldAgeTransOutDTO getTransinformation(String aac078, String aae140) throws AppException {
/* 131 */     OldageTransOutBS bsout = new OldageTransOutBS();
/* 132 */     OldAgeTransOutDTO retdto = new OldAgeTransOutDTO();
/* 133 */     retdto = bsout.getTransinformation(aac078, aae140);
/*     */     
/* 135 */     return retdto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 142 */     OldageTransOutBS bs = new OldageTransOutBS(aaz002);
/* 143 */     bs.audit();
/* 144 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\accoutmgmt\oldagetransout\OldageTransOutVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
