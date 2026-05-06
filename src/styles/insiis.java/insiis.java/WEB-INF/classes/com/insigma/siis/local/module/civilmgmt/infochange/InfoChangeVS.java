/*     */ package WEB.com.insigma.siis.local.module.civilmgmt.infochange;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.siis.local.business.civilmgmt.bs.CivilUtil;
/*     */ import com.insigma.siis.local.business.civilmgmt.infochange.InfoChangeBS;
/*     */ import com.insigma.siis.local.business.civilmgmt.inforeg.HKC2DTO;
/*     */ import com.insigma.siis.local.business.civilmgmt.inforeg.personInfoDTO;
/*     */ import com.insigma.siis.local.business.civilmgmt.oldinforeg.OldInfoRegBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.module.civilmgmt.inforeg.AlterInfoDTO;
/*     */ import com.insigma.siis.local.module.civilmgmt.inforeg.InfoRegFormDTO;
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
/*     */ public class InfoChangeVS
/*     */   extends VSSupport
/*     */ {
/*     */   public boolean clickFlag = false;
/*     */   
/*     */   public AlterInfoDTO checkPerson(String aac001) throws AppException {
/*  36 */     return (new InfoChangeBS()).checkPerson(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public personInfoDTO changeHkc009(String hkc009) throws AppException {
/*  46 */     return (new OldInfoRegBS()).changeHkc009(hkc009);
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
/*     */   public void save(InfoRegFormDTO infodto) throws AppException {
/*  58 */     if (!this.clickFlag) {
/*  59 */       this.clickFlag = true;
/*     */     } else {
/*  61 */       throw new AppException("璇峰嬁閲嶅鐐瑰嚮淇濆瓨鎸夐挳");
/*     */     } 
/*     */     
/*  64 */     List<HKC2DTO> items = new ArrayList<HKC2DTO>();
/*  65 */     JSONArray jList = JSONArray.fromObject(infodto.getHkc2Data());
/*  66 */     Long aaz002 = BusinessLogBS.initializeBusLog("H00022", "2");
/*  67 */     for (int i = 0; i < jList.size(); i++) {
/*  68 */       JSONObject jObj = jList.getJSONObject(i);
/*  69 */       HKC2DTO dto = new HKC2DTO();
/*  70 */       dto.setAac001(Long.valueOf(Long.parseLong(jObj.getString("aac001"))));
/*  71 */       dto.setHkc023(jObj.getString("hkc023"));
/*  72 */       dto.setAae044(jObj.getString("aae044"));
/*  73 */       dto.setEac149(jObj.getString("eac149"));
/*  74 */       dto.setHkc024(Short.valueOf(Short.parseShort(jObj.getString("age").equals("") ? "0" : jObj.getString("age"))));
/*  75 */       dto.setHkc025(jObj.getString("hkc025"));
/*  76 */       dto.setHkc026(jObj.getString("hkc026"));
/*  77 */       dto.setHkc027(jObj.getString("hkc027"));
/*  78 */       dto.setHkc028(jObj.getString("hkc028"));
/*  79 */       dto.setHkc029(jObj.getString("hkc029"));
/*  80 */       dto.setHkc030(jObj.getString("hkc030"));
/*  81 */       dto.setHkc031(Double.valueOf(Double.parseDouble(jObj.getString("hkc031").equals("") ? "0" : jObj.getString("hkc031"))));
/*  82 */       dto.setHkc032(jObj.getString("hkc032"));
/*  83 */       dto.setHkc033(jObj.getString("hkc033"));
/*  84 */       dto.setHkc034(jObj.getString("hkc034"));
/*  85 */       dto.setHkc072(jObj.getString("aae144"));
/*  86 */       dto.setHkc073(jObj.getString("hkc073"));
/*  87 */       dto.setHkc167(jObj.getString("hkc167"));
/*  88 */       dto.setHkc168(jObj.getString("hkc168"));
/*  89 */       dto.setAac011(jObj.getString("aac011"));
/*  90 */       if (jObj.getString("hkc306") != null && jObj.getString("hkc306").length() > 10) {
/*  91 */         dto.setHkc306(jObj.getString("hkc306").substring(0, 10));
/*     */       } else {
/*  93 */         dto.setHkc306(jObj.getString("hkc306"));
/*     */       } 
/*  95 */       dto.setHkc305(jObj.getString("hkc305"));
/*  96 */       items.add(dto);
/*     */     } 
/*  98 */     infodto.setAaz002(aaz002);
/*     */     
/* 100 */     infodto.setHkc037((new CivilUtil()).takeUserArea());
/* 101 */     InfoChangeBS bs = new InfoChangeBS();
/* 102 */     bs.setItems(items);
/* 103 */     bs.save(infodto);
/* 104 */     AuditManager.addAudit(aaz002);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\civilmgmt\infochange\InfoChangeVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
