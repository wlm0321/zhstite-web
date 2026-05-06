/*     */ package WEB.com.insigma.siis.local.business.fundcollect.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.FinanacePayAssistantDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.FinancePayDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.FinancePayItemDTO;
/*     */ import com.insigma.siis.local.business.finance.bs.FinanceInterface;
/*     */ import com.insigma.siis.local.module.fundcollection.specailchargespay.SpecialChargesPayDTO;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.ArrayList;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
/*     */ 
/*     */ 
/*     */ public class SpecialChargesPayBS
/*     */   extends BSSupport
/*     */ {
/*     */   public Long save(SpecialChargesPayDTO dto) throws AppException {
/*  21 */     FinancePayDTO fp = new FinancePayDTO();
/*     */     
/*  23 */     if (dto.getEad130().equals("0")) {
/*     */       
/*  25 */       fp.setAaa121("A20022");
/*  26 */       fp.setEad031(Double.valueOf(-dto.getAae024().doubleValue()));
/*  27 */       fp.setAab033("3");
/*  28 */       fp.setAae140(dto.getAae140());
/*  29 */       fp.setAae020("-" + dto.getAae024().toString());
/*  30 */       fp.setAae024("0");
/*  31 */       fp.setAae026("0");
/*  32 */       fp.setAae028("0");
/*  33 */       fp.setAab084("0");
/*  34 */       fp.setEab024("0");
/*     */     }
/*     */     else {
/*     */       
/*  38 */       fp.setAaa121("A20129");
/*  39 */       fp.setEad031(dto.getAae024());
/*     */     } 
/*  41 */     fp.setAaz002(dto.getAaz002());
/*  42 */     fp.setAae002((new SysCal()).getOpym());
/*     */ 
/*     */ 
/*     */     
/*  46 */     fp.setAaz001(Long.valueOf(0L));
/*  47 */     fp.setAac001(dto.getAac001());
/*  48 */     fp.setAae008(dto.getAae008());
/*  49 */     fp.setAae009(dto.getAae009());
/*  50 */     fp.setAae010(dto.getAae010());
/*     */     
/*  52 */     fp.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*     */     
/*  54 */     ArrayList<FinancePayItemDTO> fundList = new ArrayList<FinancePayItemDTO>();
/*  55 */     FinancePayItemDTO item = new FinancePayItemDTO();
/*  56 */     if (dto.getEad130().equals("0")) {
/*     */       
/*  58 */       if (dto.getAae140().equals("10")) {
/*     */         
/*  60 */         item.setAaa157("100104");
/*     */       }
/*  62 */       else if (dto.getAae140().equals("11")) {
/*     */         
/*  64 */         item.setAaa157("110036");
/*     */       }
/*  66 */       else if (dto.getAae140().equals("13")) {
/*     */         
/*  68 */         item.setAaa157("130016");
/*     */       } 
/*  70 */       item.setEad018(Double.valueOf(-dto.getAae024().doubleValue()));
/*     */     }
/*     */     else {
/*     */       
/*  74 */       if (dto.getAae140().equals("10")) {
/*     */         
/*  76 */         item.setAaa157("100103");
/*     */       }
/*  78 */       else if (dto.getAae140().equals("11")) {
/*     */         
/*  80 */         item.setAaa157("110035");
/*     */       }
/*  82 */       else if (dto.getAae140().equals("13")) {
/*     */         
/*  84 */         item.setAaa157("130015");
/*     */       } 
/*  86 */       item.setEad018(dto.getAae024());
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/*  91 */     fundList.add(item);
/*     */     
/*  93 */     FinanacePayAssistantDTO fpa = new FinanacePayAssistantDTO();
/*  94 */     fpa.setAab019("00");
/*  95 */     fpa.setAac003(dto.getAac003());
/*  96 */     fpa.setEac001(dto.getEac001());
/*  97 */     fpa.setAae013(dto.getEaz040());
/*  98 */     fpa.setAae008(dto.getAae008());
/*  99 */     fpa.setAae009(dto.getAae009());
/* 100 */     fpa.setAae010(dto.getAae010());
/* 101 */     fpa.setAae136(dto.getAae136());
/* 102 */     StringBuffer sb = new StringBuffer();
/*     */     
/* 104 */     JSONObject jsonin = JSONObject.fromObject(fp);
/* 105 */     sb.append(jsonin.toString());
/* 106 */     sb.append(";");
/*     */     
/* 108 */     JSONArray jsonarr = JSONArray.fromObject(fundList);
/* 109 */     sb.append(jsonarr.toString());
/* 110 */     sb.append(";");
/*     */     
/* 112 */     jsonin = JSONObject.fromObject(fpa);
/* 113 */     sb.append(jsonin.toString());
/*     */ 
/*     */     
/* 116 */     String output = (new FinanceInterface()).financeinterface(sb.toString());
/* 117 */     JSONObject jsonobj = JSONObject.fromObject(output);
/* 118 */     if (jsonobj.getInt("ri_ret") != 0) {
/* 119 */       throw new AppException("璋冪敤璐㈠姟鎺ュ彛澶辫触锛? + jsonobj.getString("rv_msg"));
/*     */     }
/*     */ 
/*     */     
/* 123 */     return Long.valueOf(jsonobj.getLong("ead001"));
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\fundcollect\bs\SpecialChargesPayBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
