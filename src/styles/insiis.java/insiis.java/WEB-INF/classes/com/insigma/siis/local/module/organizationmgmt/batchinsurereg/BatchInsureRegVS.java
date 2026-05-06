/*     */ package WEB.com.insigma.siis.local.module.organizationmgmt.batchinsurereg;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.BatchInsureRegDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.OrgInfoPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.OrganizationBatchInsureRegBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.SaveOrgInsDTO;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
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
/*     */ public class BatchInsureRegVS
/*     */   extends VSSupport
/*     */ {
/*     */   public List<SaveOrgInsDTO> getOrgInfoFormTaxInterface(String aab020) throws AppException {
/*  36 */     return null;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<BatchInsureRegDTO> checkBatchInsureReg(String db01Data) throws AppException {
/*  58 */     OrgInfoPublicBS bs = new OrgInfoPublicBS();
/*  59 */     JSONArray db01List = JSONArray.fromObject(db01Data);
/*  60 */     List<BatchInsureRegDTO> dtoLst = new ArrayList<BatchInsureRegDTO>();
/*  61 */     BatchInsureRegDTO dto = null;
/*  62 */     for (int i = 0; i < db01List.size(); i++) {
/*  63 */       JSONObject jObj = db01List.getJSONObject(i);
/*  64 */       boolean checked = jObj.getBoolean("check");
/*  65 */       if (checked) {
/*  66 */         dto = new BatchInsureRegDTO();
/*  67 */         String error = "";
/*  68 */         Boolean check = Boolean.valueOf(true);
/*  69 */         String eab001 = jObj.getString("eab001");
/*  70 */         String aab030 = jObj.getString("aab030");
/*     */         
/*  72 */         if (eab001.length() > 10) {
/*  73 */           check = Boolean.valueOf(false);
/*  74 */           error = "鍗曚綅缂栫爜闀垮害澶т簬10浣?;
/*     */         } 
/*  76 */         if (!bs.checkTaxid(aab030)) {
/*  77 */           check = Boolean.valueOf(false);
/*  78 */           error = String.valueOf(error) + " 璇ョ◣鍙峰凡缁忓瓨鍦?;
/*     */         } else {
/*     */ 
/*     */           
/*     */           try {
/*     */             
/*  84 */             Long aaz001 = bs.getOrgId(eab001);
/*  85 */             if (aaz001 != null) {
/*  86 */               check = Boolean.valueOf(false);
/*  87 */               error = "璇ュ崟浣嶇紪鐮佸凡缁忓弬淇?;
/*     */             } 
/*  89 */           } catch (Exception exception) {}
/*     */         } 
/*  91 */         if (aab030.length() > 15) {
/*  92 */           check = Boolean.valueOf(false);
/*  93 */           error = String.valueOf(error) + " 璇ョ◣鍙烽暱搴﹀ぇ浜?5浣?;
/*     */         } 
/*  95 */         dto.setEab001(jObj.getString("eab001"));
/*  96 */         dto.setAab030(jObj.getString("aab030"));
/*  97 */         dto.setAae044(jObj.getString("aae044"));
/*  98 */         dto.setAae006(jObj.getString("aae006"));
/*  99 */         dto.setAae053(jObj.getString("aae053"));
/* 100 */         dto.setAae045(jObj.getString("aae045"));
/* 101 */         dto.setAae046(jObj.getString("aae046"));
/*     */         try {
/* 103 */           dto.setAae005_faren(jObj.getString("aae005_faren"));
/* 104 */         } catch (Exception e) {
/* 105 */           throw new AppException(jObj.getString("aae044"));
/*     */         } 
/*     */ 
/*     */         
/* 109 */         dto.setAae004_jiaofei(jObj.getString("aae004_jiaofei"));
/* 110 */         dto.setAae005_jiaofei(jObj.getString("aae005_jiaofei"));
/* 111 */         dto.setAae007(jObj.getString("aae007"));
/* 112 */         dto.setEab009(jObj.getString("eab009"));
/* 113 */         dto.setAae009(jObj.getString("aae044"));
/* 114 */         if (jObj.containsKey("aae010")) {
/* 115 */           dto.setAae010(jObj.getString("aae010"));
/*     */         }
/* 117 */         if (jObj.containsKey("aae008")) {
/* 118 */           dto.setAae008(jObj.getString("aae008"));
/*     */         }
/* 120 */         dto.setAab020(jObj.getString("aab020"));
/* 121 */         dto.setAab022(jObj.getString("aab022"));
/* 122 */         dto.setEab001(eab001);
/* 123 */         dto.setCheck(check);
/* 124 */         dto.setError(error);
/* 125 */         dtoLst.add(dto);
/*     */       } 
/*     */     } 
/* 128 */     return dtoLst;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(BatchInsureRegDTO batchInsureRegDTO) throws AppException {
/* 137 */     OrganizationBatchInsureRegBS regBS = new OrganizationBatchInsureRegBS();
/*     */     
/* 139 */     String aaz001 = null;
/*     */     
/* 141 */     HBSession sess = HBUtil.getHBSession();
/* 142 */     JSONArray db01List = JSONArray.fromObject(batchInsureRegDTO.getDb01Data());
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\organizationmgmt\batchinsurereg\BatchInsureRegVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
