/*     */ package WEB.com.insigma.siis.local.module.civilmgmt.edgeinforeg;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ public class EdgeInfoRegVS
/*     */   extends VSSupport
/*     */ {
/*     */   public boolean clickFlag = false;
/*     */   
/*     */   public personInfoDTO checkPerson(String aac001) throws AppException {
/*  28 */     return (new InfoRegBS()).checkPerson(aac001);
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
/*  39 */     return (new InfoRegBS()).checkModifyPerson(aac001);
/*     */   }
/*     */   
/*     */   public AlterInfoDTO takeInfo(String aac001) throws AppException {
/*  43 */     return (new InfoRegBS()).takeInfo(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public personInfoDTO changeHkc009(String hkc009) throws AppException {
/*  53 */     return (new OldInfoRegBS()).changeHkc009(hkc009);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(InfoRegFormDTO infodto) throws AppException {
/*  64 */     if (!this.clickFlag) {
/*  65 */       this.clickFlag = true;
/*     */     } else {
/*  67 */       throw new AppException("璇峰嬁閲嶅鐐瑰嚮淇濆瓨鎸夐挳");
/*     */     } 
/*     */     
/*  70 */     List<HKC2DTO> items = new ArrayList<HKC2DTO>();
/*  71 */     JSONArray jList = JSONArray.fromObject(infodto.getHkc2Data());
/*  72 */     Long aaz002 = BusinessLogBS.initializeBusLog("H00006", "2");
/*  73 */     for (int i = 0; i < jList.size(); i++) {
/*  74 */       JSONObject jObj = jList.getJSONObject(i);
/*  75 */       HKC2DTO dto = new HKC2DTO();
/*  76 */       dto.setAac001(Long.valueOf(Long.parseLong(jObj.getString("aac001"))));
/*  77 */       dto.setHkc023(jObj.getString("hkc023"));
/*  78 */       dto.setAae044(jObj.getString("aae044"));
/*  79 */       dto.setEac149(jObj.getString("eac149"));
/*  80 */       dto.setHkc024(Short.valueOf(Short.parseShort(jObj.getString("age").equals("") ? "0" : jObj.getString("age"))));
/*  81 */       dto.setHkc025(jObj.getString("hkc025"));
/*  82 */       dto.setHkc026(jObj.getString("hkc026"));
/*  83 */       dto.setHkc027(jObj.getString("hkc027"));
/*  84 */       dto.setHkc028(jObj.getString("hkc028"));
/*  85 */       dto.setHkc029(jObj.getString("hkc029"));
/*  86 */       dto.setHkc030(jObj.getString("hkc030"));
/*  87 */       dto.setHkc031(Double.valueOf(Double.parseDouble(jObj.getString("hkc031").equals("") ? "0" : jObj.getString("hkc031"))));
/*  88 */       dto.setHkc032(jObj.getString("hkc032"));
/*  89 */       dto.setHkc033(jObj.getString("hkc033"));
/*  90 */       dto.setHkc034(jObj.getString("hkc034"));
/*  91 */       dto.setHkc072(jObj.getString("aae144"));
/*  92 */       dto.setHkc073(jObj.getString("hkc073"));
/*  93 */       dto.setHkc167(jObj.getString("hkc167"));
/*  94 */       dto.setHkc168(jObj.getString("hkc168"));
/*  95 */       dto.setAac011(jObj.getString("aac011"));
/*  96 */       items.add(dto);
/*     */     } 
/*  98 */     infodto.setAaz002(aaz002);
/*  99 */     infodto.setHkc051("H00006");
/* 100 */     infodto.setHkc037((new CivilUtil()).takeUserArea());
/* 101 */     InfoRegBS bs = new InfoRegBS();
/* 102 */     bs.setItems(items);
/* 103 */     bs.save(infodto);
/* 104 */     AuditManager.addAudit(aaz002);
/*     */   }
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 109 */     aaz002 = Long.valueOf(aaz002.longValue() + 1L);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\civilmgmt\edgeinforeg\EdgeInfoRegVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
