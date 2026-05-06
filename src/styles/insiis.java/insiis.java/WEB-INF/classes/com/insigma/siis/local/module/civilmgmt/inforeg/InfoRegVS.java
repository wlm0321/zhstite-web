/*     */ package WEB.com.insigma.siis.local.module.civilmgmt.inforeg;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.siis.local.business.civilmgmt.bs.CivilUtil;
/*     */ import com.insigma.siis.local.business.civilmgmt.inforeg.HKC2DTO;
/*     */ import com.insigma.siis.local.business.civilmgmt.inforeg.InfoRegBS;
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
/*     */ public class InfoRegVS
/*     */   extends VSSupport {
/*     */   public boolean clickFlag = false;
/*     */   
/*     */   public personInfoDTO checkPerson(String aac001) throws AppException {
/*  24 */     return (new InfoRegBS()).checkPerson(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public personInfoDTO checkModifyPerson(String aac001) throws AppException {
/*  35 */     return (new InfoRegBS()).checkModifyPerson(aac001);
/*     */   }
/*     */   
/*     */   public AlterInfoDTO takeInfo(String aac001) throws AppException {
/*  39 */     return (new InfoRegBS()).takeInfo(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public personInfoDTO changeHkc009(String hkc009) throws AppException {
/*  49 */     return (new OldInfoRegBS()).changeHkc009(hkc009);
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
/*  61 */     if (!this.clickFlag) {
/*  62 */       this.clickFlag = true;
/*     */     } else {
/*  64 */       throw new AppException("璇峰嬁閲嶅鐐瑰嚮淇濆瓨鎸夐挳");
/*     */     } 
/*     */     
/*  67 */     List<HKC2DTO> items = new ArrayList<HKC2DTO>();
/*  68 */     JSONArray jList = JSONArray.fromObject(infodto.getHkc2Data());
/*  69 */     Long aaz002 = BusinessLogBS.initializeBusLog("H00001", "2");
/*  70 */     for (int i = 0; i < jList.size(); i++) {
/*  71 */       JSONObject jObj = jList.getJSONObject(i);
/*  72 */       HKC2DTO dto = new HKC2DTO();
/*  73 */       dto.setAac001(Long.valueOf(Long.parseLong(jObj.getString("aac001"))));
/*  74 */       dto.setHkc023(jObj.getString("hkc023"));
/*  75 */       dto.setAae044(jObj.getString("aae044"));
/*  76 */       dto.setEac149(jObj.getString("eac149"));
/*  77 */       dto.setHkc024(Short.valueOf(Short.parseShort(jObj.getString("age").equals("") ? "0" : jObj.getString("age"))));
/*  78 */       dto.setHkc025(jObj.getString("hkc025"));
/*  79 */       dto.setHkc026(jObj.getString("hkc026"));
/*  80 */       dto.setHkc027(jObj.getString("hkc027"));
/*  81 */       dto.setHkc028(jObj.getString("hkc028"));
/*  82 */       dto.setHkc029(jObj.getString("hkc029"));
/*  83 */       dto.setHkc030(jObj.getString("hkc030"));
/*  84 */       dto.setHkc031(Double.valueOf(Double.parseDouble(jObj.getString("hkc031").equals("") ? "0" : jObj.getString("hkc031"))));
/*  85 */       dto.setHkc032(jObj.getString("hkc032"));
/*  86 */       dto.setHkc033(jObj.getString("hkc033"));
/*  87 */       dto.setHkc034(jObj.getString("hkc034"));
/*  88 */       dto.setHkc072(jObj.getString("aae144"));
/*  89 */       dto.setHkc073(jObj.getString("hkc073"));
/*  90 */       dto.setHkc167(jObj.getString("hkc167"));
/*  91 */       dto.setHkc168(jObj.getString("hkc168"));
/*  92 */       dto.setAac011(jObj.getString("aac011"));
/*  93 */       items.add(dto);
/*     */     } 
/*  95 */     infodto.setAaz002(aaz002);
/*  96 */     infodto.setHkc051("H00001");
/*  97 */     infodto.setHkc037((new CivilUtil()).takeUserArea());
/*  98 */     InfoRegBS bs = new InfoRegBS();
/*  99 */     bs.setItems(items);
/* 100 */     bs.save(infodto);
/* 101 */     AuditManager.addAudit(aaz002);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\civilmgmt\inforeg\InfoRegVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
