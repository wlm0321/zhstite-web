/*     */ package WEB.com.insigma.siis.local.module.cardmgmt.batchmadecard;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.siis.local.business.archivesmgmt.cardmgmt.bs.CardInfoBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.cardmgmt.bs.CardRegDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.cardmgmt.bs.MadeCardEventBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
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
/*     */ public class BatchMadeCardVS
/*     */   extends VSSupport
/*     */ {
/*     */   public List<CardRegDTO> getNewCardInfo() throws AppException {
/*  30 */     CardInfoBS bs = new CardInfoBS();
/*  31 */     return bs.getNeedRepairCardInfo();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(CardRegDTO dto) throws AppException {
/*  40 */     Long aaz002 = null;
/*     */     try {
/*  42 */       aaz002 = BusinessLogBS.initializeBusLog("A20050", "1");
/*     */     }
/*  44 */     catch (Exception e) {
/*  45 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*     */     } 
/*  47 */     List<CardRegDTO> list = new ArrayList<CardRegDTO>();
/*  48 */     MadeCardEventBS eventBs = new MadeCardEventBS();
/*  49 */     JSONArray jList = JSONArray.fromObject(dto.getAb02Data());
/*  50 */     boolean flag = false;
/*  51 */     for (int i = 0; i < jList.size(); i++) {
/*  52 */       JSONObject jSONObject = jList.getJSONObject(i);
/*  53 */       boolean checked = jSONObject.getBoolean("check");
/*  54 */       if (checked) {
/*  55 */         flag = true;
/*  56 */         CardRegDTO cardDto = new CardRegDTO();
/*  57 */         cardDto.setEac051(jSONObject.getString("eac051"));
/*  58 */         list.add(cardDto);
/*     */       } 
/*     */     } 
/*  61 */     eventBs.setAc95DtoList(list);
/*  62 */     JSONObject jObj = jList.getJSONObject(0);
/*  63 */     CardRegDTO ac96Dto = new CardRegDTO();
/*  64 */     ac96Dto.setAaz002(aaz002);
/*  65 */     if (flag) {
/*  66 */       ac96Dto.setEac109(Long.valueOf(jObj.getLong("eac109")));
/*  67 */       eventBs.setCardRegDTO(ac96Dto);
/*  68 */       eventBs.save();
/*     */     } 
/*  70 */     AuditManager.addAudit(aaz002);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/*  79 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/*     */ 
/*     */     
/*     */     try {
/* 102 */       BusinessLogBS.auditBusLog(aaz002, "1", "1");
/*     */     }
/* 104 */     catch (Exception e) {
/* 105 */       throw new AppException("瀹℃牳浜嬩欢鍑洪敊", e);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\cardmgmt\batchmadecard\BatchMadeCardVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
