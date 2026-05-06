/*     */ package WEB.com.insigma.siis.local.module.fundcollection.specialrepayable;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.sys.print.PrintManager;
/*     */ import com.insigma.odin.framework.util.Arith;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*     */ import com.insigma.siis.local.business.common.entity.CommonAudit;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.SpecialrepayableBS;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.SpecialrepayableDTO;
/*     */ 
/*     */ public class SpecialrepayableVS
/*     */   extends VSSupport
/*     */ {
/*     */   private Long aaz002;
/*     */   private Long aaz223;
/*     */   private SpecialrepayableDTO specialrepayableDTO;
/*     */   
/*     */   public void setSpecialrepayableDTO(SpecialrepayableDTO specialrepayableDTO) {
/*  22 */     this.specialrepayableDTO = specialrepayableDTO;
/*     */   }
/*     */   
/*     */   public Long save(StringBuffer sb) throws AppException {
/*  26 */     BusinessLogDTO logDto = new BusinessLogDTO();
/*  27 */     logDto.setAaa121("A20046");
/*     */     try {
/*  29 */       this.aaz002 = BusinessLogBS.initializeBusLog("A20046", "1");
/*  30 */     } catch (Exception e) {
/*  31 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*     */     } 
/*  33 */     Double length = Double.valueOf(Arith.div(Double.parseDouble(sb.length()), 2400.0D));
/*  34 */     length = Double.valueOf(Math.ceil(length.doubleValue()));
/*  35 */     int length1 = sb.toString().length();
/*  36 */     SpecialrepayableBS bs = new SpecialrepayableBS();
/*  37 */     this.specialrepayableDTO.setAaz002(this.aaz002);
/*  38 */     bs.setDto(this.specialrepayableDTO);
/*  39 */     for (int i = 0; i < length.doubleValue(); i++) {
/*  40 */       CommonAudit audit = new CommonAudit();
/*  41 */       if (length1 - i * 2400 > 2400) {
/*  42 */         audit.setJsonchan(sb.toString().substring(i * 2400, (i + 1) * 2400));
/*     */       } else {
/*  44 */         audit.setJsonchan(sb.toString().substring(i * 2400, length1));
/*     */       } 
/*  46 */       audit.setAac001(this.specialrepayableDTO.getAac001());
/*  47 */       bs.setCommon(audit);
/*  48 */       bs.save();
/*     */     } 
/*  50 */     AuditManager.addAudit(this.aaz002);
/*  51 */     String oldstr = this.specialrepayableDTO.getOldstr();
/*  52 */     if (oldstr != null && !"".equalsIgnoreCase(oldstr) && oldstr.length() > 10)
/*  53 */       printSpecialBills(oldstr); 
/*  54 */     String medstr = this.specialrepayableDTO.getMedstr();
/*  55 */     if (medstr != null && !"".equalsIgnoreCase(medstr) && medstr.length() > 10)
/*  56 */       printSpecialBills(medstr); 
/*  57 */     return this.aaz002;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/*  68 */     SpecialrepayableBS bs = new SpecialrepayableBS();
/*  69 */     bs.audit(aaz002);
/*     */   }
/*     */   public void printSpecialBills(String str) throws AppException {
/*  72 */     String s1 = str.substring(0, 6);
/*  73 */     String e1 = str.substring(6, 12);
/*  74 */     String s2 = null;
/*  75 */     String e2 = null;
/*  76 */     String s3 = null;
/*  77 */     String e3 = null;
/*  78 */     String s4 = null;
/*  79 */     String e4 = null;
/*  80 */     String s5 = null;
/*  81 */     String e5 = null;
/*  82 */     if (str.length() > 24) {
/*  83 */       s2 = str.substring(12, 18);
/*  84 */       e2 = str.substring(18, 24);
/*     */     } 
/*  86 */     if (str.length() > 36) {
/*  87 */       s2 = str.substring(24, 30);
/*  88 */       e2 = str.substring(30, 36);
/*     */     } 
/*  90 */     if (str.length() > 48) {
/*  91 */       s2 = str.substring(36, 42);
/*  92 */       e2 = str.substring(42, 48);
/*     */     } 
/*  94 */     if (str.length() >= 60) {
/*  95 */       s2 = str.substring(48, 54);
/*  96 */       e2 = str.substring(54);
/*     */     } 
/*  98 */     if (str.equalsIgnoreCase(this.specialrepayableDTO.getOldstr()))
/*  99 */       PrintManager.addBillPrint("JX01010065", "", "aaz002 " + this.aaz002 + " aaz159 " + this.specialrepayableDTO.getAaz159_old() + " aac001 " + this.specialrepayableDTO.getAac001() + 
/* 100 */           " s1 " + s1 + " e1 " + e1 + " s2 " + s2 + " e2 " + e2 + " s3 " + s3 + " e3 " + e3 + " s4 " + s4 + " e4 " + e4 + " s5 " + s5 + " e5 " + e5, true, 1); 
/* 101 */     if (str.equalsIgnoreCase(this.specialrepayableDTO.getMedstr()))
/* 102 */       PrintManager.addBillPrint("JX01010064", "", "aaz002 " + this.aaz002 + " aaz159 " + this.specialrepayableDTO.getAaz159_med() + " aac001 " + this.specialrepayableDTO.getAac001() + 
/* 103 */           " s1 " + s1 + " e1 " + e1 + " s2 " + s2 + " e2 " + e2 + " s3 " + s3 + " e3 " + e3 + " s4 " + s4 + " e4 " + e4 + " s5 " + s5 + " e5 " + e5, true, 1); 
/*     */   }
/*     */   
/*     */   public SpecialrepayableDTO getEaz137(Long aac001) throws AppException {
/* 107 */     SpecialrepayableBS bs = new SpecialrepayableBS();
/* 108 */     return bs.getEaz137(aac001);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\fundcollection\specialrepayable\SpecialrepayableVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
