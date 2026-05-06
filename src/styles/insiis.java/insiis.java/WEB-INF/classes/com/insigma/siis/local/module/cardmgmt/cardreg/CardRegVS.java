/*     */ package WEB.com.insigma.siis.local.module.cardmgmt.cardreg;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.FindOrgInfoRtnDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.OrganizationPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.cardmgmt.bs.CardInfoBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.cardmgmt.bs.CardRegDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.cardmgmt.bs.CardRegEventBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class CardRegVS
/*     */   extends VSSupport
/*     */ {
/*     */   public List<CardRegDTO> getCardInfoByaac001(Long aac001) throws AppException {
/*  24 */     CardInfoBS bs = new CardInfoBS();
/*  25 */     return bs.getCardAndPersonInfo(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public FindOrgInfoRtnDTO getOrgInfoByaac001(Long aac001) throws AppException {
/*  32 */     OrganizationPublicBS bs = new OrganizationPublicBS();
/*  33 */     return bs.getOrgInfoByAac001ForCardReg(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<CardRegDTO> getCardInfoByAaz001(Long aaz001) throws AppException {
/*  41 */     CardInfoBS bs = new CardInfoBS();
/*  42 */     return bs.getCardInfoByAaz001(aaz001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<CardRegDTO> getCardInfoByEac109(Long eac109) throws AppException {
/*  52 */     CardInfoBS bs = new CardInfoBS();
/*  53 */     return bs.getCardInfoByEac109(eac109);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(CardRegDTO dto) throws AppException {
/*  60 */     Long aaz002 = null;
/*  61 */     int eaz042 = 0;
/*     */     try {
/*  63 */       aaz002 = BusinessLogBS.initializeBusLog("A20049", "1");
/*     */     }
/*  65 */     catch (Exception e) {
/*  66 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*     */     } 
/*  68 */     CardRegDTO ac91Dto = new CardRegDTO();
/*  69 */     if (dto.getAaz001() == null) {
/*  70 */       ac91Dto.setAaz001(dto.getEac109());
/*     */     } else {
/*  72 */       ac91Dto.setAaz001(dto.getAaz001());
/*     */     } 
/*  74 */     ac91Dto.setEaz044(dto.getEaz044());
/*  75 */     ac91Dto.setEaz045(dto.getEaz045());
/*  76 */     ac91Dto.setAaz002(aaz002);
/*  77 */     List<CardRegDTO> list = new ArrayList<CardRegDTO>();
/*  78 */     CardRegEventBS eventBs = new CardRegEventBS();
/*  79 */     JSONArray jList = JSONArray.fromObject(dto.getAb02Data());
/*  80 */     for (int i = 0; i < jList.size(); i++) {
/*  81 */       JSONObject jObj = jList.getJSONObject(i);
/*  82 */       boolean checked = jObj.getBoolean("check");
/*  83 */       if (checked) {
/*  84 */         CardRegDTO cardDto = new CardRegDTO();
/*  85 */         cardDto.setAac001(Long.valueOf(jObj.getLong("aac001")));
/*  86 */         cardDto.setEac051(jObj.getString("eac051"));
/*  87 */         eaz042++;
/*  88 */         list.add(cardDto);
/*     */       } 
/*     */     } 
/*  91 */     ac91Dto.setEaz042(Long.valueOf(eaz042));
/*  92 */     eventBs.setAc92DtoList(list);
/*  93 */     eventBs.setCardRegDTO(ac91Dto);
/*  94 */     eventBs.save();
/*     */     
/*  96 */     AuditManager.addAudit(aaz002);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 105 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/*     */ 
/*     */     
/*     */     try {
/* 130 */       BusinessLogBS.auditBusLog(aaz002, "1", "1");
/* 131 */     } catch (Exception e) {
/* 132 */       throw new AppException("瀹℃牳浜嬩欢鍑洪敊", e);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\cardmgmt\cardreg\CardRegVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
