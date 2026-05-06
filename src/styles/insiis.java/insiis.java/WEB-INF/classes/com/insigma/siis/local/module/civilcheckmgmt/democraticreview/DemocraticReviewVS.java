/*     */ package WEB.com.insigma.siis.local.module.civilcheckmgmt.democraticreview;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.siis.local.business.civilcheckmgmt.democraticreview.DemocraticReviewBS;
/*     */ import com.insigma.siis.local.business.civilmgmt.bs.CivilUtil;
/*     */ import com.insigma.siis.local.business.civilmgmt.inforeg.HKC2DTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.module.civilcheckmgmt.checkapply.HK11DTO;
/*     */ import com.insigma.siis.local.module.civilcheckmgmt.checkapply.HK12DTO;
/*     */ import com.insigma.siis.local.module.civilcheckmgmt.democraticreview.DemocraticReviewFormDTO;
/*     */ import com.insigma.siis.local.module.civilmgmt.inforegmodify.AlterInfoDTO;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class DemocraticReviewVS
/*     */   extends VSSupport
/*     */ {
/*     */   public AlterInfoDTO checkPerson(Long aac001) throws AppException {
/*  26 */     return (new DemocraticReviewBS()).checkPerson(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(DemocraticReviewFormDTO drdto) throws AppException {
/*  34 */     Long aaz002 = BusinessLogBS.initializeBusLog("H10002", "2");
/*     */     
/*  36 */     List<HKC2DTO> items = new ArrayList<HKC2DTO>();
/*  37 */     JSONArray jList = JSONArray.fromObject(drdto.getHkc2Data());
/*  38 */     for (int i = 0; i < jList.size(); i++) {
/*  39 */       JSONObject jObj = jList.getJSONObject(i);
/*  40 */       HKC2DTO dto = new HKC2DTO();
/*  41 */       dto.setAac001(Long.valueOf(Long.parseLong(jObj.getString("aac001"))));
/*  42 */       dto.setHkc023(jObj.getString("hkc023"));
/*  43 */       dto.setAae044(jObj.getString("aae044"));
/*  44 */       dto.setEac149(jObj.getString("eac149"));
/*  45 */       dto.setHkc024(Short.valueOf(Short.parseShort(jObj.getString("age").equals("") ? "0" : jObj.getString("age"))));
/*  46 */       dto.setHkc025(jObj.getString("hkc025"));
/*  47 */       dto.setHkc026(jObj.getString("hkc026"));
/*  48 */       dto.setHkc027(jObj.getString("hkc027"));
/*  49 */       dto.setHkc028(jObj.getString("hkc028"));
/*  50 */       dto.setHkc029(jObj.getString("hkc029"));
/*  51 */       dto.setHkc030(jObj.getString("hkc030"));
/*  52 */       dto.setHkc031(Double.valueOf(Double.parseDouble(jObj.getString("hkc031").equals("") ? "0" : jObj.getString("hkc031"))));
/*  53 */       dto.setHkc032(jObj.getString("hkc032"));
/*  54 */       dto.setHkc033(jObj.getString("hkc033"));
/*  55 */       dto.setHkc034(jObj.getString("hkc034"));
/*  56 */       dto.setHkc072(jObj.getString("aae144"));
/*  57 */       dto.setHkc073(jObj.getString("hkc073"));
/*  58 */       dto.setHkc167(jObj.getString("hkc167"));
/*  59 */       dto.setHkc168(jObj.getString("hkc168"));
/*  60 */       dto.setAac011(jObj.getString("aac011"));
/*  61 */       items.add(dto);
/*     */     } 
/*  63 */     List<HK11DTO> items2 = new ArrayList<HK11DTO>();
/*  64 */     if (drdto.getHk11Data() != null && !drdto.getHk11Data().equals("")) {
/*  65 */       JSONArray jList2 = JSONArray.fromObject(drdto.getHk11Data());
/*  66 */       for (int j = 0; j < jList2.size(); j++) {
/*  67 */         JSONObject jObj = jList2.getJSONObject(j);
/*  68 */         HK11DTO dto = new HK11DTO();
/*  69 */         Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "HK11");
/*  70 */         dto.setAaz308(aaz308);
/*  71 */         dto.setHkc001(drdto.getHkc001());
/*  72 */         dto.setHkc307(jObj.getString("hkc307"));
/*  73 */         dto.setHkc308(jObj.getString("hkc308"));
/*  74 */         dto.setHkc058(jObj.getString("hkc058"));
/*  75 */         dto.setAae019(Double.valueOf(Double.parseDouble(jObj.getString("aae019").equals("") ? "0" : jObj.getString("aae019"))));
/*  76 */         items2.add(dto);
/*     */       } 
/*     */     } 
/*  79 */     List<HK12DTO> items3 = new ArrayList<HK12DTO>();
/*  80 */     if (drdto.getHk12Data() != null && !drdto.getHk12Data().equals("")) {
/*  81 */       JSONArray jList3 = JSONArray.fromObject(drdto.getHk12Data());
/*  82 */       for (int j = 0; j < jList3.size(); j++) {
/*  83 */         JSONObject jObj = jList3.getJSONObject(j);
/*  84 */         HK12DTO dto = new HK12DTO();
/*  85 */         Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "HK12");
/*  86 */         dto.setAaz308(aaz308);
/*  87 */         dto.setHkc001(drdto.getHkc001());
/*  88 */         dto.setHkc060(jObj.getString("hkc060"));
/*  89 */         dto.setHkc061(jObj.getString("hkc061"));
/*  90 */         dto.setHkc062(jObj.getString("hkc062"));
/*  91 */         dto.setAae019(Double.valueOf(Double.parseDouble(jObj.getString("aae019").equals("") ? "0" : jObj.getString("aae019"))));
/*  92 */         items3.add(dto);
/*     */       } 
/*     */     } 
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
/* 109 */     DemocraticReviewBS bs = new DemocraticReviewBS();
/* 110 */     drdto.setHkc037((new CivilUtil()).takeUserArea());
/* 111 */     drdto.setAaz002(aaz002);
/* 112 */     drdto.setHkc051("H10002");
/*     */     
/* 114 */     bs.save(drdto);
/*     */     
/* 116 */     AuditManager.addAudit(aaz002);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\civilcheckmgmt\democraticreview\DemocraticReviewVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
