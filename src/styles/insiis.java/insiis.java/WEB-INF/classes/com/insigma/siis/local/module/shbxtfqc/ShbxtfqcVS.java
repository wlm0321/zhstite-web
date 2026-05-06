/*     */ package WEB.com.insigma.siis.local.module.shbxtfqc;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.shbxtfqc.bs.ShbxtfqcBS;
/*     */ import com.insigma.siis.local.module.shbxtfqc.ShbxtfqcDTO;
/*     */ import com.insigma.siis.local.module.shbxtfqc.ShbxtfqcFormFTO;
/*     */ import com.insigma.siis.local.util.SysCal;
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
/*     */ public class ShbxtfqcVS
/*     */   extends VSSupport
/*     */ {
/*     */   public ShbxtfqcDTO computeMedAccount(ShbxtfqcDTO dto) throws Exception, AppException {
/*  43 */     if (dto.getAae140_10() == null || dto.getAae140_10().equals("")) {
/*  44 */       dto.setAae140_10(Double.valueOf(0.0D));
/*     */     }
/*  46 */     if (dto.getAae140_20() == null || dto.getAae140_20().equals("")) {
/*  47 */       dto.setAae140_20(Double.valueOf(0.0D));
/*     */     }
/*  49 */     if (dto.getAae140_30() == null || dto.getAae140_30().equals("")) {
/*  50 */       dto.setAae140_30(Double.valueOf(0.0D));
/*     */     }
/*  52 */     if (dto.getAae140_40() == null || dto.getAae140_40().equals("")) {
/*  53 */       dto.setAae140_40(Double.valueOf(0.0D));
/*     */     }
/*  55 */     if (dto.getAae140_50() == null || dto.getAae140_50().equals("")) {
/*  56 */       dto.setAae140_50(Double.valueOf(0.0D));
/*     */     }
/*  58 */     if (dto.getAae140_11() == null || dto.getAae140_11().equals("")) {
/*  59 */       dto.setAae140_11(Double.valueOf(0.0D));
/*     */     }
/*  61 */     dto.setTotle(Double.valueOf(dto.getAae140_10().doubleValue() + dto.getAae140_20().doubleValue() + dto.getAae140_30().doubleValue() + dto.getAae140_40().doubleValue() + dto.getAae140_50().doubleValue() + dto.getAae140_11().doubleValue()));
/*  62 */     return dto;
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
/*     */   public Long save(ShbxtfqcFormFTO dto) throws AppException {
/*  74 */     Long aaz002 = BusinessLogBS.initializeBusLog("D20021", "2");
/*  75 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "SHQS");
/*  76 */     Long aae002 = (new SysCal()).getPyym();
/*     */     
/*  78 */     if ((dto.getAac001() == null || dto.getAac001().equals("")) && (dto.getAaz001() == null || dto.getAaz001().equals(""))) {
/*  79 */       throw new AppException("璇疯緭鍏ヤ汉鍛樻垨鍗曚綅!");
/*     */     }
/*     */     
/*  82 */     if (!dto.getAac001().equals("") && !dto.getAaz001().equals("") && 
/*  83 */       !dto.getAac001().equals("0") && !dto.getAaz001().equals("0")) {
/*  84 */       throw new AppException("浜哄憳鍜屽崟浣嶄笉鑳藉悓鏃跺瓨鍦紝閫€鍗曚綅濉崟浣嶏紝閫€涓汉濉汉鍛?");
/*     */     }
/*     */     
/*  87 */     HBSession sess = HBUtil.getHBSession();
/*  88 */     ShbxtfqcBS bs = new ShbxtfqcBS();
/*  89 */     ShbxtfqcDTO shdto = new ShbxtfqcDTO();
/*  90 */     BeanUtil.propertyCopy(dto, shdto);
/*  91 */     shdto.setAaz002(aaz002);
/*  92 */     if (dto.getAac001() == null || dto.getAac001().equals("")) {
/*  93 */       shdto.setAac001(Long.valueOf(0L));
/*     */     } else {
/*  95 */       shdto.setAac001(Long.valueOf(Long.parseLong(dto.getAac001())));
/*     */     } 
/*  97 */     if (dto.getAaz001() == null || dto.getAaz001().equals("")) {
/*  98 */       shdto.setAaz001(Long.valueOf(0L));
/*     */     } else {
/* 100 */       shdto.setAaz001(Long.valueOf(Long.parseLong(dto.getAaz001())));
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 105 */     if (Double.parseDouble(dto.getAae140_11().toString()) > 0.0D) {
/* 106 */       shdto.setAaa121("I20023");
/* 107 */       shdto.setAae140("11");
/* 108 */       shdto.setAaa157("111040");
/* 109 */       bs.setDto(shdto);
/* 110 */       bs.save();
/*     */     } 
/*     */ 
/*     */     
/* 114 */     if (Double.parseDouble(dto.getAae140_10().toString()) > 0.0D) {
/* 115 */       shdto.setAaa121("I20022");
/* 116 */       shdto.setAae140("10");
/* 117 */       shdto.setAaa157("101040");
/* 118 */       bs.setDto(shdto);
/* 119 */       bs.save();
/*     */     } 
/*     */ 
/*     */     
/* 123 */     if (Double.parseDouble(dto.getAae140_20().toString()) > 0.0D) {
/* 124 */       shdto.setAaa121("K20022");
/* 125 */       shdto.setAae140("20");
/* 126 */       shdto.setAaa157("201040");
/* 127 */       bs.setDto(shdto);
/* 128 */       bs.save();
/*     */     } 
/*     */ 
/*     */     
/* 132 */     if (Double.parseDouble(dto.getAae140_30().toString()) > 0.0D) {
/* 133 */       shdto.setAaa121("L20022");
/* 134 */       shdto.setAae140("30");
/* 135 */       shdto.setAaa157("301040");
/* 136 */       bs.setDto(shdto);
/* 137 */       bs.save();
/*     */     } 
/*     */ 
/*     */     
/* 141 */     if (Double.parseDouble(dto.getAae140_40().toString()) > 0.0D) {
/* 142 */       shdto.setAaa121("M20022");
/* 143 */       shdto.setAaz002(aaz002);
/* 144 */       shdto.setAae140("40");
/* 145 */       shdto.setAaa157("401040");
/* 146 */       bs.setDto(shdto);
/* 147 */       bs.save();
/*     */     } 
/*     */ 
/*     */     
/* 151 */     if (Double.parseDouble(dto.getAae140_50().toString()) > 0.0D) {
/* 152 */       shdto.setAaa121("J20022");
/* 153 */       shdto.setAae140("50");
/* 154 */       shdto.setAaa157("501040");
/* 155 */       bs.setDto(shdto);
/* 156 */       bs.save();
/*     */     } 
/*     */ 
/*     */     
/* 160 */     AuditManager.addAudit(aaz002);
/* 161 */     return aaz002;
/*     */   }
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 165 */     ShbxtfqcBS bs = new ShbxtfqcBS();
/* 166 */     bs.setAaz002(aaz002);
/* 167 */     bs.audit();
/* 168 */     BusinessLogBS.auditBusLog(aaz002, "1", "1");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\shbxtfqc\ShbxtfqcVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
