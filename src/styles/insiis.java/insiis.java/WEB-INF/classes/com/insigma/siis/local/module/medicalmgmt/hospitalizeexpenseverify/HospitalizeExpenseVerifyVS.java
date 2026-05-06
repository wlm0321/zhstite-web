/*     */ package WEB.com.insigma.siis.local.module.medicalmgmt.hospitalizeexpenseverify;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalexpenseverifymgmt.bs.HospitalizeExpenseVerifyBS;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalexpenseverifymgmt.bs.HospitalizeVerifyBS;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalexpenseverifymgmt.bs.MedDetListDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalexpenseverifymgmt.bs.VerifyEspeciallyDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.ExpenseMasterDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.RetCodeDTO;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class HospitalizeExpenseVerifyVS
/*     */   extends VSSupport
/*     */ {
/*     */   Long aaz002;
/*     */   Long aaz308;
/*     */   
/*     */   public RetCodeDTO OraTransmit(VerifyEspeciallyDTO dto) throws AppException {
/*  27 */     return (new HospitalizeExpenseVerifyBS()).OraTransmit(dto);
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
/*     */   public List<?> applyQuery(ExpenseMasterDTO emdto) throws AppException {
/*  39 */     return (new HospitalizeExpenseVerifyBS()).applyQuery(emdto);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public MedDetListDTO queryItem(Long aaz217) {
/*  47 */     return (new HospitalizeExpenseVerifyBS()).queryItem(aaz217);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public MedDetListDTO queryItemLimit(ExpenseMasterDTO emdto) {
/*  55 */     Long aaz217 = emdto.getAaz217();
/*  56 */     String flag = emdto.getFlag();
/*  57 */     return (new HospitalizeExpenseVerifyBS()).queryItemLim(aaz217, flag);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(MedDetListDTO mdldto) throws AppException {
/*  65 */     HospitalizeVerifyBS hvbs = new HospitalizeVerifyBS();
/*  66 */     JSONArray jList = JSONArray.fromObject(mdldto.getGrid2Data());
/*  67 */     JSONArray jList1 = JSONArray.fromObject(mdldto.getGrid3Data()); int i;
/*  68 */     for (i = 0; i < jList.size(); i++) {
/*  69 */       JSONObject jObj = jList.getJSONObject(i);
/*  70 */       if (jObj != null) {
/*  71 */         double akc265 = jObj.getDouble("akc265");
/*  72 */         if (akc265 > 0.0D) {
/*  73 */           BusinessLogDTO logDto = new BusinessLogDTO();
/*  74 */           logDto.setAaa121("K10020");
/*     */           try {
/*  76 */             this.aaz002 = BusinessLogBS.initializeBusLog("K10020", "2");
/*  77 */             this.aaz308 = BusinessLogBS.initializeBusEvent(this.aaz002, "KC36");
/*  78 */           } catch (Exception e) {
/*  79 */             throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*     */           } 
/*  81 */           MedDetListDTO mdl = new MedDetListDTO();
/*  82 */           mdl.setAac001(Long.valueOf(jObj.getLong("aac001")));
/*  83 */           mdl.setAka075(jObj.getString("aka075"));
/*  84 */           mdl.setAaz107(Long.valueOf(jObj.getLong("aaz107")));
/*  85 */           mdl.setAaz217(Long.valueOf(jObj.getLong("aaz217")));
/*  86 */           mdl.setAaz212(Long.valueOf(jObj.getLong("aaz212")));
/*  87 */           mdl.setAaz213(Long.valueOf(jObj.getLong("aaz213")));
/*  88 */           mdl.setEke057(Long.valueOf(jObj.getLong("eke057")));
/*  89 */           mdl.setAkc269(jObj.getString("akc269"));
/*  90 */           mdl.setAke010(Long.valueOf(jObj.getLong("ake010")));
/*  91 */           mdl.setAkc265(Double.valueOf(jObj.getDouble("akc265")));
/*  92 */           mdl.setAaz002(this.aaz002);
/*  93 */           mdl.setAaz308(this.aaz308);
/*  94 */           hvbs.save(mdl);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 100 */     for (i = 0; i < jList1.size(); i++) {
/* 101 */       JSONObject jObj = jList1.getJSONObject(i);
/* 102 */       if (jObj != null) {
/* 103 */         double akc265 = jObj.getDouble("akc265");
/* 104 */         if (akc265 > 0.0D) {
/* 105 */           BusinessLogDTO logDto = new BusinessLogDTO();
/* 106 */           logDto.setAaa121("K10020");
/*     */           try {
/* 108 */             this.aaz002 = BusinessLogBS.initializeBusLog("K10020", "2");
/* 109 */             this.aaz308 = BusinessLogBS.initializeBusEvent(this.aaz002, "KC36");
/* 110 */           } catch (Exception e) {
/* 111 */             throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*     */           } 
/* 113 */           MedDetListDTO mdl = new MedDetListDTO();
/* 114 */           mdl.setAac001(Long.valueOf(jObj.getLong("aac001")));
/* 115 */           mdl.setAka075(jObj.getString("aka075"));
/* 116 */           mdl.setAaz107(Long.valueOf(jObj.getLong("aaz107")));
/* 117 */           mdl.setAaz217(Long.valueOf(jObj.getLong("aaz217")));
/* 118 */           mdl.setAaz212(Long.valueOf(jObj.getLong("aaz212")));
/* 119 */           mdl.setAaz213(Long.valueOf(jObj.getLong("aaz213")));
/* 120 */           mdl.setEke057(Long.valueOf(jObj.getLong("eke057")));
/* 121 */           mdl.setAkc269(jObj.getString("akc269"));
/* 122 */           mdl.setAke010(Long.valueOf(jObj.getLong("ake010")));
/* 123 */           mdl.setAkc265(Double.valueOf(jObj.getDouble("akc265")));
/* 124 */           mdl.setAaz002(this.aaz002);
/* 125 */           mdl.setAaz308(this.aaz308);
/* 126 */           hvbs.save(mdl);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\hospitalizeexpenseverify\HospitalizeExpenseVerifyVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
