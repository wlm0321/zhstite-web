/*     */ package WEB.com.insigma.siis.local.module.civilmgmt.messageChange;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.siis.local.business.civilmgmt.bs.CivilUtil;
/*     */ import com.insigma.siis.local.business.civilmgmt.inforeg.HKC2DTO;
/*     */ import com.insigma.siis.local.business.civilmgmt.inforeg.personInfoDTO;
/*     */ import com.insigma.siis.local.business.civilmgmt.messageChange.messageChangeBS;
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
/*     */ public class MessageChangeVS
/*     */   extends VSSupport
/*     */ {
/*     */   public boolean clickFlag = false;
/*     */   
/*     */   public AlterInfoDTO checkPerson(String aac001) throws AppException {
/*  35 */     return (new messageChangeBS()).checkPerson(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public personInfoDTO changeHkc009(String hkc009) throws AppException {
/*  45 */     return (new OldInfoRegBS()).changeHkc009(hkc009);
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
/*  57 */     if (!this.clickFlag) {
/*  58 */       this.clickFlag = true;
/*     */     } else {
/*  60 */       throw new AppException("璇峰嬁閲嶅鐐瑰嚮淇濆瓨鎸夐挳");
/*     */     } 
/*  62 */     List<HKC2DTO> items = new ArrayList<HKC2DTO>();
/*  63 */     JSONArray jList = JSONArray.fromObject(infodto.getHkc2Data());
/*  64 */     Long aaz002 = BusinessLogBS.initializeBusLog("H00020", "2");
/*  65 */     for (int i = 0; i < jList.size(); i++) {
/*  66 */       JSONObject jObj = jList.getJSONObject(i);
/*  67 */       HKC2DTO dto = new HKC2DTO();
/*  68 */       dto.setAac001(Long.valueOf(Long.parseLong(jObj.getString("aac001"))));
/*  69 */       dto.setHkc023(jObj.getString("hkc023"));
/*  70 */       dto.setAae044(jObj.getString("aae044"));
/*  71 */       dto.setEac149(jObj.getString("eac149"));
/*  72 */       dto.setHkc024(Short.valueOf(Short.parseShort(jObj.getString("age").equals("") ? "0" : jObj.getString("age"))));
/*  73 */       dto.setHkc025(jObj.getString("hkc025"));
/*  74 */       dto.setHkc026(jObj.getString("hkc026"));
/*  75 */       dto.setHkc027(jObj.getString("hkc027"));
/*  76 */       dto.setHkc028(jObj.getString("hkc028"));
/*  77 */       dto.setHkc029(jObj.getString("hkc029"));
/*  78 */       dto.setHkc030(jObj.getString("hkc030"));
/*  79 */       dto.setHkc031(Double.valueOf(Double.parseDouble(jObj.getString("hkc031").equals("") ? "0" : jObj.getString("hkc031"))));
/*  80 */       dto.setHkc032(jObj.getString("hkc032"));
/*  81 */       dto.setHkc033(jObj.getString("hkc033"));
/*  82 */       dto.setHkc034(jObj.getString("hkc034"));
/*  83 */       dto.setHkc072(jObj.getString("aae144"));
/*  84 */       dto.setHkc073(jObj.getString("hkc073"));
/*  85 */       dto.setHkc167(jObj.getString("hkc167"));
/*  86 */       dto.setHkc168(jObj.getString("hkc168"));
/*  87 */       dto.setAac011(jObj.getString("aac011"));
/*  88 */       if (jObj.getString("hkc306") != null && jObj.getString("hkc306").length() > 10) {
/*  89 */         dto.setHkc306(jObj.getString("hkc306").substring(0, 10));
/*     */       } else {
/*  91 */         dto.setHkc306(jObj.getString("hkc306"));
/*     */       } 
/*  93 */       dto.setHkc305(jObj.getString("hkc305"));
/*  94 */       items.add(dto);
/*     */     } 
/*  96 */     infodto.setAaz002(aaz002);
/*     */     
/*  98 */     infodto.setHkc037((new CivilUtil()).takeUserArea());
/*  99 */     messageChangeBS bs = new messageChangeBS();
/* 100 */     bs.setItems(items);
/* 101 */     bs.save(infodto);
/* 102 */     AuditManager.addAudit(aaz002);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\civilmgmt\messageChange\MessageChangeVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
