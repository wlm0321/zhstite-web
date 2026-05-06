/*     */ package WEB.com.insigma.siis.local.module.medicalmgmt.expertverify;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.medicalmgmt.common.bs.MedicalCommonBS;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalexpenseverifymgmt.bs.ApplyExpertQueryDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalexpenseverifymgmt.bs.ApplyExpertVerifyDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalexpenseverifymgmt.bs.ExpertVerifyBS;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ExpertVerifyVS
/*     */   extends VSSupport
/*     */ {
/*     */   Long aaz002;
/*     */   
/*     */   public List<ApplyExpertVerifyDTO> expertVerify(ApplyExpertQueryDTO aeqDTO) throws AppException {
/*  28 */     return (new ExpertVerifyBS()).expertApply(aeqDTO);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ApplyExpertVerifyDTO queryItemInfo(Long aaz216) throws AppException {
/*  37 */     return (new ExpertVerifyBS()).queryItem(aaz216);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(ApplyExpertVerifyDTO aevDTO) throws AppException {
/*  46 */     ExpertVerifyBS evBS = new ExpertVerifyBS();
/*  47 */     evBS.setAke010(aevDTO.getAke010());
/*     */     try {
/*  49 */       this.aaz002 = BusinessLogBS.initializeBusLog("K10034", "2");
/*  50 */     } catch (Exception e) {
/*  51 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*     */     } 
/*  53 */     evBS.setAaz002(this.aaz002);
/*  54 */     if (!aevDTO.getFlag().equals("3")) {
/*  55 */       evBS.save(aevDTO);
/*     */     } else {
/*  57 */       JSONArray jList = JSONArray.fromObject(aevDTO.getGrid2Data());
/*  58 */       JSONArray jList1 = JSONArray.fromObject(aevDTO.getGrid3Data());
/*  59 */       List<ApplyExpertVerifyDTO> list1 = new ArrayList<ApplyExpertVerifyDTO>();
/*  60 */       List<ApplyExpertVerifyDTO> list2 = new ArrayList<ApplyExpertVerifyDTO>(); int i;
/*  61 */       for (i = 0; i < jList.size(); i++) {
/*  62 */         JSONObject jObj = jList.getJSONObject(i);
/*  63 */         if (jObj != null) {
/*  64 */           double akc265 = jObj.getDouble("akc265");
/*  65 */           if (akc265 > 0.0D) {
/*  66 */             ApplyExpertVerifyDTO aDTO = new ApplyExpertVerifyDTO();
/*  67 */             aDTO.setAac001(Long.valueOf(jObj.getLong("aac001")));
/*  68 */             aDTO.setAka075("3");
/*  69 */             aDTO.setEaz008(aevDTO.getEaz008());
/*  70 */             aDTO.setAaz107(Long.valueOf(jObj.getLong("aaz107")));
/*  71 */             aDTO.setAkb020(jObj.getString("akb020"));
/*  72 */             aDTO.setAaz216(Long.valueOf(jObj.getLong("aaz216")));
/*  73 */             aDTO.setAaz217(Long.valueOf(jObj.getLong("aaz217")));
/*  74 */             aDTO.setAaz213(Long.valueOf(jObj.getLong("aaz213")));
/*  75 */             aDTO.setEke057(Long.valueOf(jObj.getLong("eke057")));
/*  76 */             aDTO.setAaz212(Long.valueOf(jObj.getLong("aaz212")));
/*  77 */             HashMap<Object, Object> tmp = new HashMap<Object, Object>();
/*     */             try {
/*  79 */               tmp = MedicalCommonBS.getQualification(Long.valueOf(jObj.getLong("aac001")), HBUtil.getSysdate());
/*  80 */             } catch (Exception e) {
/*  81 */               e.printStackTrace();
/*     */             } 
/*  83 */             aDTO.setAae140((String)tmp.get(Integer.valueOf(1)));
/*  84 */             aDTO.setAkc269(jObj.getString("akc269"));
/*  85 */             aDTO.setAkc265(Double.valueOf(akc265));
/*  86 */             aDTO.setAaz308(BusinessLogBS.initializeBusEvent(this.aaz002, "KC36"));
/*  87 */             list1.add(aDTO);
/*     */           } 
/*     */         } 
/*     */       } 
/*     */ 
/*     */       
/*  93 */       for (i = 0; i < jList1.size(); i++) {
/*  94 */         JSONObject jObj = jList1.getJSONObject(i);
/*  95 */         if (jObj != null) {
/*  96 */           double akc265 = jObj.getDouble("akc265");
/*  97 */           if (akc265 > 0.0D) {
/*  98 */             ApplyExpertVerifyDTO aeDTO = new ApplyExpertVerifyDTO();
/*  99 */             aeDTO.setAac001(Long.valueOf(jObj.getLong("aac001")));
/* 100 */             aeDTO.setAka075("3");
/* 101 */             aeDTO.setEaz008(aevDTO.getEaz008());
/* 102 */             aeDTO.setAaz107(Long.valueOf(jObj.getLong("aaz107")));
/* 103 */             aeDTO.setAkb020(jObj.getString("akb020"));
/* 104 */             aeDTO.setAaz216(Long.valueOf(jObj.getLong("aaz216")));
/* 105 */             aeDTO.setAaz217(Long.valueOf(jObj.getLong("aaz217")));
/* 106 */             aeDTO.setAaz213(Long.valueOf(jObj.getLong("aaz213")));
/* 107 */             aeDTO.setEke057(Long.valueOf(jObj.getLong("eke057")));
/* 108 */             aeDTO.setAaz212(Long.valueOf(jObj.getLong("aaz212")));
/* 109 */             HashMap<Object, Object> tmp = new HashMap<Object, Object>();
/*     */             try {
/* 111 */               tmp = MedicalCommonBS.getQualification(Long.valueOf(jObj.getLong("aac001")), HBUtil.getSysdate());
/* 112 */             } catch (Exception e) {
/* 113 */               e.printStackTrace();
/*     */             } 
/* 115 */             aeDTO.setAae140((String)tmp.get(Integer.valueOf(1)));
/* 116 */             aeDTO.setAkc269(jObj.getString("akc269"));
/* 117 */             aeDTO.setAkc265(Double.valueOf(akc265));
/* 118 */             aeDTO.setAaz308(BusinessLogBS.initializeBusEvent(this.aaz002, "KC36"));
/* 119 */             list2.add(aeDTO);
/*     */           } 
/*     */         } 
/*     */       } 
/*     */       
/* 124 */       evBS.setList1(list1);
/* 125 */       evBS.setList2(list2);
/* 126 */       evBS.saveExpense(aevDTO);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\expertverify\ExpertVerifyVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
