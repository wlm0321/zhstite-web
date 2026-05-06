/*     */ package WEB.com.insigma.siis.local.module.landtransmgmt.batchlandtranstosuburbia;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.injury.bs.CompanyInfoDTO;
/*     */ import com.insigma.siis.local.business.landtransmgmt.bs.BatchLandtransToSuburbiaBS;
/*     */ import com.insigma.siis.local.business.landtransmgmt.bs.BatchLandtransToSuburbiaDTO;
/*     */ import com.insigma.siis.local.business.landtransmgmt.bs.LandtransToSuburbiaBS;
/*     */ import com.insigma.siis.local.business.landtransmgmt.bs.LandtransToSuburbiaDTO;
/*     */ import com.insigma.siis.local.business.ruralmgmt.bs.RuralPublicBS;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
/*     */ 
/*     */ public class BatchLandtransToSuburbiaVS
/*     */   extends VSSupport {
/*     */   public List<BatchLandtransToSuburbiaDTO> loadInsureInfo(Long aaz001) throws AppException {
/*  23 */     BatchLandtransToSuburbiaBS bs = new BatchLandtransToSuburbiaBS();
/*  24 */     return bs.loadInsureInfo(aaz001);
/*     */   }
/*     */   
/*     */   public List<LandtransToSuburbiaDTO> calculateBenefit(String grid, Long eac061) throws AppException {
/*  28 */     JSONArray jList = JSONArray.fromObject(grid);
/*  29 */     LandtransToSuburbiaBS bs = new LandtransToSuburbiaBS();
/*  30 */     List<LandtransToSuburbiaDTO> list = new ArrayList<LandtransToSuburbiaDTO>();
/*  31 */     for (int i = 0; i < jList.size(); i++) {
/*  32 */       JSONObject jObj = jList.getJSONObject(i);
/*  33 */       boolean checked = jObj.getBoolean("check");
/*  34 */       if (checked) {
/*  35 */         Long aac001 = Long.valueOf(jObj.getLong("aac001"));
/*  36 */         Long aaz159 = Long.valueOf(jObj.getLong("aaz159"));
/*  37 */         String eac070 = jObj.getString("eac070");
/*  38 */         LandtransToSuburbiaDTO dto = bs.calculateBenefit(aac001, aaz159, eac070, eac061);
/*  39 */         dto.setEac001(jObj.getString("eac001"));
/*  40 */         dto.setAac003(jObj.getString("aac003"));
/*  41 */         dto.setAae135(jObj.getString("aae135"));
/*  42 */         dto.setEac070(jObj.getString("eac070"));
/*  43 */         dto.setAac001(Long.valueOf(jObj.getLong("aac001")));
/*  44 */         dto.setAaz159(Long.valueOf(jObj.getLong("aaz159")));
/*  45 */         list.add(dto);
/*     */       } 
/*     */     } 
/*  48 */     return list;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(BatchLandtransToSuburbiaDTO dto) throws AppException {
/*  54 */     Long aaz002 = BusinessLogBS.initializeBusLog("T40007", "2");
/*     */ 
/*     */     
/*  57 */     SysCal syscal = new SysCal();
/*  58 */     Long aae002 = syscal.getPjym();
/*  59 */     dto.setAaz001(dto.getAaz001s());
/*  60 */     Long aaz001 = dto.getAaz001s();
/*  61 */     String eac059 = dto.getEac059();
/*  62 */     String eac060 = dto.getEac060();
/*  63 */     Long eac061 = dto.getEac061();
/*  64 */     String aae013 = dto.getAae013();
/*  65 */     LandtransToSuburbiaBS bs = new LandtransToSuburbiaBS();
/*  66 */     LandtransToSuburbiaDTO landtransToSuburbiaDTO = new LandtransToSuburbiaDTO();
/*  67 */     JSONArray jList = JSONArray.fromObject(dto.getGridData());
/*  68 */     for (int i = 0; i < jList.size(); i++) {
/*  69 */       JSONObject jObj = jList.getJSONObject(i);
/*  70 */       boolean checked = jObj.getBoolean("check");
/*  71 */       if (checked) {
/*  72 */         Long aac001 = Long.valueOf(jObj.getLong("aac001"));
/*  73 */         Long aaz159 = Long.valueOf(jObj.getLong("aaz159"));
/*  74 */         String eac070 = jObj.getString("eac070");
/*     */         
/*  76 */         Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ACD9");
/*  77 */         Double aae019 = Double.valueOf(jObj.getDouble("aae019"));
/*  78 */         Double aae239 = Double.valueOf(jObj.getDouble("aae239"));
/*  79 */         Double eac046 = Double.valueOf(jObj.getDouble("eac046"));
/*  80 */         Long ezz001 = Long.valueOf(jObj.getLong("ezz001"));
/*  81 */         Double ezz002 = Double.valueOf(jObj.getDouble("ezz002"));
/*  82 */         landtransToSuburbiaDTO.setAaz308(aaz308);
/*  83 */         landtransToSuburbiaDTO.setAaz002(aaz002);
/*  84 */         landtransToSuburbiaDTO.setAae002(aae002);
/*  85 */         landtransToSuburbiaDTO.setAac001(aac001);
/*  86 */         landtransToSuburbiaDTO.setAaz001(aaz001);
/*  87 */         landtransToSuburbiaDTO.setAaz159(aaz159);
/*  88 */         landtransToSuburbiaDTO.setEac070(eac070);
/*  89 */         landtransToSuburbiaDTO.setAae019(aae019);
/*  90 */         landtransToSuburbiaDTO.setAae239(aae239);
/*  91 */         landtransToSuburbiaDTO.setEac046(eac046);
/*  92 */         landtransToSuburbiaDTO.setEac059(eac059);
/*  93 */         landtransToSuburbiaDTO.setEac060(eac060);
/*  94 */         landtransToSuburbiaDTO.setEac061(eac061);
/*  95 */         landtransToSuburbiaDTO.setAae013(aae013);
/*  96 */         landtransToSuburbiaDTO.setEzz001(ezz001);
/*  97 */         landtransToSuburbiaDTO.setEzz002(ezz002);
/*  98 */         bs.setLandtransToSuburbiaDTO(landtransToSuburbiaDTO);
/*  99 */         bs.save();
/*     */       } 
/*     */     } 
/* 102 */     AuditManager.addAudit(aaz002);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long businessID) throws AppException {
/* 109 */     BusinessLogBS.eventAudit(businessID, (IEventAudit)new Object(this));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 119 */     BusinessLogBS.auditBusLog(businessID, "1", "1");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public CompanyInfoDTO corpInfoSearch(String eab001) throws AppException {
/* 130 */     return RuralPublicBS.corpInfoSearch(eab001);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\landtransmgmt\batchlandtranstosuburbia\BatchLandtransToSuburbiaVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
