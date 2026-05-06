/*     */ package WEB.com.insigma.siis.local.module.injurymgmt.allselect2;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.sys.print.PrintManager;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.injury.bs.AllInjurySelect2BS;
/*     */ import com.insigma.siis.local.business.injury.bs.AllInjurySelectBS;
/*     */ import com.insigma.siis.local.business.injury.bs.AllInjurySelectDTO;
/*     */ import com.insigma.siis.local.module.injurymgmt.allselect2.Allselect2Dto;
/*     */ import com.insigma.siis.local.module.injurymgmt.allselect2.InjuryInfo;
/*     */ import com.insigma.siis.local.util.KeyAndValueDTO;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
/*     */ 
/*     */ public class AllInjurySelect2VS
/*     */   extends VSSupport {
/*     */   public List<AllInjurySelectDTO> doCount(Long aac001) throws AppException {
/*  22 */     return (new AllInjurySelectBS()).doCount(aac001);
/*     */   }
/*     */   public List<AllInjurySelectDTO> selectChange(Long aac001, Long aaz127) throws AppException {
/*  25 */     return (new AllInjurySelectBS()).selectChange(aac001, aaz127);
/*     */   }
/*     */   public List<AllInjurySelectDTO> selectAAE002(Long aac001, Long aaz127, Long aae002) throws AppException {
/*  28 */     return (new AllInjurySelectBS()).selectLc(aac001, aaz127, aae002);
/*     */   }
/*     */   public KeyAndValueDTO<String, Long> save(Allselect2Dto dto) throws AppException {
/*  31 */     Long aaz002 = null;
/*     */     try {
/*  33 */       aaz002 = BusinessLogBS.initializeBusLog("L10031", "1");
/*  34 */     } catch (Exception exception) {}
/*     */ 
/*     */     
/*  37 */     dto.setAaz002(aaz002);
/*  38 */     List<InjuryInfo> lists = new ArrayList<InjuryInfo>();
/*  39 */     JSONArray jList = JSONArray.fromObject(dto.getGrid1Data());
/*  40 */     for (int i = 0; i < jList.size(); i++) {
/*  41 */       JSONObject jObj = jList.getJSONObject(i);
/*     */       
/*  43 */       boolean check = jObj.getBoolean("check");
/*  44 */       if (check) {
/*  45 */         InjuryInfo info = new InjuryInfo();
/*  46 */         if (jObj.containsKey("aaa121")) {
/*  47 */           info.setAaa121(jObj.getString("aaa121"));
/*     */         } else {
/*  49 */           info.setAaa121("");
/*     */         } 
/*  51 */         if (jObj.containsKey("aae002")) {
/*  52 */           info.setAae002(Long.valueOf(jObj.getString("aae002")));
/*     */         } else {
/*  54 */           info.setAae002(Long.valueOf("0"));
/*     */         } 
/*  56 */         if (jObj.containsKey("aaz002")) {
/*  57 */           info.setAaz002(Long.valueOf(jObj.getString("aaz002")));
/*     */         } else {
/*  59 */           info.setAaz002(Long.valueOf("0"));
/*     */         } 
/*  61 */         if (jObj.containsKey("ycxscbzj")) {
/*  62 */           info.setYcxscbzj(Double.valueOf(jObj.getString("ycxscbzj")));
/*     */         } else {
/*  64 */           info.setYcxscbzj(Double.valueOf("0"));
/*     */         } 
/*  66 */         if (jObj.containsKey("szf")) {
/*  67 */           info.setSzf(Double.valueOf(jObj.getString("szf")));
/*     */         } else {
/*  69 */           info.setSzf(Double.valueOf("0"));
/*     */         } 
/*  71 */         if (jObj.containsKey("dsfzf")) {
/*  72 */           info.setDsfzf(Double.valueOf(jObj.getString("dsfzf")));
/*     */         } else {
/*  74 */           info.setDsfzf(Double.valueOf("0"));
/*     */         } 
/*  76 */         if (jObj.containsKey("elc072")) {
/*  77 */           info.setElc072(Double.valueOf(jObj.getString("elc072")));
/*     */         } else {
/*  79 */           info.setElc072(Double.valueOf("0"));
/*     */         } 
/*  81 */         if (jObj.containsKey("ycxgwbzj")) {
/*  82 */           info.setYcxgwbzj(Double.valueOf(jObj.getString("ycxgwbzj")));
/*     */         } else {
/*  84 */           info.setYcxgwbzj(Double.valueOf("0"));
/*     */         } 
/*  86 */         if (jObj.containsKey("elc014")) {
/*  87 */           info.setElc014(Double.valueOf(jObj.getString("elc014")));
/*     */         } else {
/*  89 */           info.setElc014(Double.valueOf("0"));
/*     */         } 
/*  91 */         if (jObj.containsKey("eac050")) {
/*  92 */           info.setEac050(Double.valueOf(jObj.getString("eac050")));
/*     */         } else {
/*  94 */           info.setEac050(Double.valueOf("0"));
/*     */         } 
/*  96 */         if (jObj.containsKey("elc007")) {
/*  97 */           info.setElc007(Double.valueOf(jObj.getString("elc007")));
/*     */         } else {
/*  99 */           info.setElc007(Double.valueOf("0"));
/*     */         } 
/* 101 */         if (jObj.containsKey("elc004")) {
/* 102 */           info.setElc004(Double.valueOf(jObj.getString("elc004")));
/*     */         } else {
/* 104 */           info.setElc004(Double.valueOf("0"));
/*     */         } 
/* 106 */         if (jObj.containsKey("elc005")) {
/* 107 */           info.setElc005(Double.valueOf(jObj.getString("elc005")));
/*     */         } else {
/* 109 */           info.setElc005(Double.valueOf("0"));
/*     */         } 
/* 111 */         if (jObj.containsKey("alc178")) {
/* 112 */           info.setAlc178(Double.valueOf(jObj.getString("alc178")));
/*     */         } else {
/* 114 */           info.setAlc178(Double.valueOf("0"));
/*     */         } 
/* 116 */         if (jObj.containsKey("ycxylbz")) {
/* 117 */           info.setYcxylbz(Double.valueOf(jObj.getString("ycxylbz")));
/*     */         } else {
/* 119 */           info.setYcxylbz(Double.valueOf(0.0D));
/*     */         } 
/* 121 */         if (jObj.containsKey("elc075")) {
/* 122 */           info.setElc075(Double.valueOf(jObj.getString("elc075")));
/*     */         } else {
/* 124 */           info.setElc075(Double.valueOf(0.0D));
/*     */         } 
/* 126 */         if (jObj.containsKey("aae013")) {
/* 127 */           info.setAae013(jObj.getString("aae013"));
/*     */         } else {
/* 129 */           info.setAae013("");
/*     */         } 
/* 131 */         lists.add(info);
/*     */       } 
/*     */     } 
/* 134 */     dto.setLists(lists);
/* 135 */     AllInjurySelect2BS bs = new AllInjurySelect2BS();
/* 136 */     bs.save(dto);
/* 137 */     String billtype = bs.checkBill(aaz002);
/* 138 */     AuditManager.addAudit(aaz002);
/* 139 */     billtype = dto.getBilltype();
/* 140 */     if (billtype.endsWith("2")) {
/* 141 */       PrintManager.addBillPrint("JX01021029", "", " aaz002 " + aaz002, true, 1);
/*     */     } else {
/* 143 */       PrintManager.addBillPrint("JX02010078", "", " aaz002 " + aaz002, true, 1);
/* 144 */       PrintManager.addBillPrint("JX20800884", "", " aaz002 " + aaz002, true, 1);
/*     */     } 
/* 146 */     KeyAndValueDTO<String, Long> keyandvalueDTO = new KeyAndValueDTO();
/* 147 */     keyandvalueDTO.setKey(billtype);
/* 148 */     keyandvalueDTO.setValue(aaz002);
/* 149 */     return keyandvalueDTO;
/*     */   }
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {}
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\injurymgmt\allselect2\AllInjurySelect2VS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
