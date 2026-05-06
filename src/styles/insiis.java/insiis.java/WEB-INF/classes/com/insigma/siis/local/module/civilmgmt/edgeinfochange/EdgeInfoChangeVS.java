/*     */ package WEB.com.insigma.siis.local.module.civilmgmt.edgeinfochange;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.siis.local.business.civilmgmt.bs.CivilUtil;
/*     */ import com.insigma.siis.local.business.civilmgmt.edgeinfochange.EdgeInfoChangeBS;
/*     */ import com.insigma.siis.local.business.civilmgmt.inforeg.HKC2DTO;
/*     */ import com.insigma.siis.local.business.civilmgmt.inforeg.personInfoDTO;
/*     */ import com.insigma.siis.local.business.civilmgmt.oldinforeg.OldInfoRegBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.module.civilmgmt.inforeg.InfoRegFormDTO;
/*     */ import com.insigma.siis.local.module.civilmgmt.inforegmodify.AlterInfoDTO;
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
/*     */ public class EdgeInfoChangeVS
/*     */   extends VSSupport
/*     */ {
/*     */   public boolean clickFlag = false;
/*     */   
/*     */   public AlterInfoDTO checkPerson(Long aac001) throws AppException {
/*  34 */     return (new EdgeInfoChangeBS()).checkPerson(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public personInfoDTO changeHkc009(String hkc009) throws AppException {
/*  44 */     return (new OldInfoRegBS()).changeHkc009(hkc009);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(InfoRegFormDTO dto) throws AppException {
/*  54 */     if (!this.clickFlag) {
/*  55 */       this.clickFlag = true;
/*     */     } else {
/*  57 */       throw new AppException("璇峰嬁閲嶅鐐瑰嚮淇濆瓨鎸夐挳");
/*     */     } 
/*     */     
/*  60 */     List<HKC2DTO> items = new ArrayList<HKC2DTO>();
/*  61 */     JSONArray jList = JSONArray.fromObject(dto.getHkc2Data());
/*  62 */     Long aaz002 = BusinessLogBS.initializeBusLog("H00027", "2");
/*  63 */     for (int i = 0; i < jList.size(); i++) {
/*  64 */       JSONObject jObj = jList.getJSONObject(i);
/*  65 */       HKC2DTO dto1 = new HKC2DTO();
/*  66 */       dto1.setAac001(Long.valueOf(Long.parseLong(jObj.getString("aac001"))));
/*  67 */       dto1.setHkc023(jObj.getString("hkc023"));
/*  68 */       dto1.setAae044(jObj.getString("aae044"));
/*  69 */       dto1.setEac149(jObj.getString("eac149"));
/*  70 */       dto1.setHkc024(Short.valueOf(Short.parseShort(jObj.getString("age").equals("") ? "0" : jObj.getString("age"))));
/*  71 */       dto1.setHkc025(jObj.getString("hkc025"));
/*  72 */       dto1.setHkc026(jObj.getString("hkc026"));
/*  73 */       dto1.setHkc027(jObj.getString("hkc027"));
/*  74 */       dto1.setHkc028(jObj.getString("hkc028"));
/*  75 */       dto1.setHkc029(jObj.getString("hkc029"));
/*  76 */       dto1.setHkc030(jObj.getString("hkc030"));
/*  77 */       dto1.setHkc031(Double.valueOf(Double.parseDouble(jObj.getString("hkc031").equals("") ? "0" : jObj.getString("hkc031"))));
/*  78 */       dto1.setHkc032(jObj.getString("hkc032"));
/*  79 */       dto1.setHkc033(jObj.getString("hkc033"));
/*  80 */       dto1.setHkc034(jObj.getString("hkc034"));
/*  81 */       dto1.setHkc072(jObj.getString("aae144"));
/*  82 */       dto1.setHkc073(jObj.getString("hkc073"));
/*  83 */       dto1.setHkc167(jObj.getString("hkc167"));
/*  84 */       dto1.setHkc168(jObj.getString("hkc168"));
/*  85 */       dto1.setAac011(jObj.getString("aac011"));
/*  86 */       if (jObj.getString("hkc306") != null && jObj.getString("hkc306").length() > 10) {
/*  87 */         dto1.setHkc306(jObj.getString("hkc306").substring(0, 10));
/*     */       } else {
/*  89 */         dto1.setHkc306(jObj.getString("hkc306"));
/*     */       } 
/*  91 */       dto1.setHkc305(jObj.getString("hkc305"));
/*  92 */       items.add(dto1);
/*     */     } 
/*  94 */     EdgeInfoChangeBS bs = new EdgeInfoChangeBS();
/*     */     
/*  96 */     dto.setAaz002(aaz002);
/*  97 */     dto.setHkc037((new CivilUtil()).takeUserArea());
/*  98 */     bs.setItems(items);
/*  99 */     bs.save(dto);
/* 100 */     AuditManager.addAudit(aaz002);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\civilmgmt\edgeinfochange\EdgeInfoChangeVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
