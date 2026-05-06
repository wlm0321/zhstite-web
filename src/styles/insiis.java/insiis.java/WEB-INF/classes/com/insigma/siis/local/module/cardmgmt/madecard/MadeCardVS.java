/*     */ package WEB.com.insigma.siis.local.module.cardmgmt.madecard;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.FindOrgInfoRtnDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.OrganizationPublicBS;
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
/*     */ public class MadeCardVS
/*     */   extends VSSupport
/*     */ {
/*     */   public List<CardRegDTO> getNewCardInfoByaac001(Long aac001) throws AppException {
/*  32 */     CardInfoBS bs = new CardInfoBS();
/*     */     
/*  34 */     List<CardRegDTO> cardDtoLst = bs.getNewCardAndPersonInfo(aac001);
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
/*  48 */     return cardDtoLst;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public FindOrgInfoRtnDTO getNewOrgInfoByaac001(Long aac001) throws AppException {
/*  57 */     OrganizationPublicBS bs = new OrganizationPublicBS();
/*  58 */     return bs.getOrgInfoByAac001(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<CardRegDTO> getNewCardInfoByAaz001(Long aaz001) throws AppException {
/*  67 */     CardInfoBS bs = new CardInfoBS();
/*     */     
/*  69 */     List<CardRegDTO> cardDtoLst = bs.getNewCardInfoByAaz001(aaz001);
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
/*  87 */     return cardDtoLst;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(CardRegDTO dto) throws AppException {
/*  93 */     Long aaz002 = null;
/*     */     try {
/*  95 */       aaz002 = BusinessLogBS.initializeBusLog("A20050", "1");
/*     */     }
/*  97 */     catch (Exception e) {
/*  98 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*     */     } 
/* 100 */     List<CardRegDTO> list = new ArrayList<CardRegDTO>();
/* 101 */     MadeCardEventBS eventBs = new MadeCardEventBS();
/* 102 */     JSONArray jList = JSONArray.fromObject(dto.getAb02Data());
/* 103 */     boolean flag = false;
/* 104 */     for (int i = 0; i < jList.size(); i++) {
/* 105 */       JSONObject jSONObject = jList.getJSONObject(i);
/* 106 */       boolean checked = jSONObject.getBoolean("check");
/* 107 */       if (checked) {
/* 108 */         flag = true;
/* 109 */         CardRegDTO cardDto = new CardRegDTO();
/* 110 */         cardDto.setEac051(jSONObject.getString("eac051"));
/* 111 */         list.add(cardDto);
/*     */       } 
/*     */     } 
/* 114 */     eventBs.setAc95DtoList(list);
/* 115 */     JSONObject jObj = jList.getJSONObject(0);
/* 116 */     CardRegDTO ac96Dto = new CardRegDTO();
/* 117 */     ac96Dto.setAaz002(aaz002);
/* 118 */     if (flag) {
/* 119 */       ac96Dto.setEac109(Long.valueOf(jObj.getLong("eac109")));
/* 120 */       eventBs.setCardRegDTO(ac96Dto);
/* 121 */       eventBs.save();
/*     */     } 
/* 123 */     AuditManager.addAudit(aaz002);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 130 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/* 155 */       BusinessLogBS.auditBusLog(aaz002, "1", "1");
/*     */     }
/* 157 */     catch (Exception e) {
/* 158 */       throw new AppException("瀹℃牳浜嬩欢鍑洪敊", e);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\cardmgmt\madecard\MadeCardVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
