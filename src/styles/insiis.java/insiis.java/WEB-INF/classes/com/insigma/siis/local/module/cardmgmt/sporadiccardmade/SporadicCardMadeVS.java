/*    */ package WEB.com.insigma.siis.local.module.cardmgmt.sporadiccardmade;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.archivesmgmt.cardmgmt.bs.BatchCardInfoSaveBS;
/*    */ import com.insigma.siis.local.business.archivesmgmt.cardmgmt.bs.CardDTO;
/*    */ import com.insigma.siis.local.business.archivesmgmt.cardmgmt.bs.CardInfoBS;
/*    */ import com.insigma.siis.local.business.archivesmgmt.cardmgmt.bs.CardRegDTO;
/*    */ import com.insigma.siis.local.util.SysCal;
/*    */ import com.lbs.leaf.cp.util.SysUtil;
/*    */ import java.util.List;
/*    */ import net.sf.json.JSONArray;
/*    */ import net.sf.json.JSONObject;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class SporadicCardMadeVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<CardRegDTO> getPersonCardInfo(Long aac001) throws AppException {
/* 26 */     CardInfoBS bs = new CardInfoBS();
/* 27 */     List<CardRegDTO> cardDtoLst = bs.getPersonCardForMadeInfo(aac001);
/* 28 */     return cardDtoLst;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public List<CardRegDTO> getOrgPersonCardInfo(Long aaz001) throws AppException {
/* 37 */     CardInfoBS cardinfobs = new CardInfoBS();
/* 38 */     List<CardRegDTO> orgPersonCardList = cardinfobs.getOrgPersonCardForMadeInfo(aaz001);
/* 39 */     return orgPersonCardList;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(CardDTO dto) throws AppException {
/* 47 */     String eac109 = HBUtil.getSequence("SQ_EAC109");
/* 48 */     BatchCardInfoSaveBS bs = new BatchCardInfoSaveBS();
/* 49 */     JSONArray jList = JSONArray.fromObject(dto.getAb02Data());
/* 50 */     for (int i = 0; i < jList.size(); i++) {
/* 51 */       JSONObject jObj = jList.getJSONObject(i);
/* 52 */       boolean checked = jObj.getBoolean("check");
/* 53 */       if (checked) {
/* 54 */         CardDTO carddto = new CardDTO();
/* 55 */         carddto.setAac001(Long.valueOf(jObj.getLong("aac001")));
/* 56 */         carddto.setEac001(jObj.getString("eac001"));
/* 57 */         carddto.setEab001(jObj.getString("eab001"));
/* 58 */         carddto.setAac003(jObj.getString("aac003"));
/* 59 */         carddto.setAac004(jObj.getString("aac004"));
/* 60 */         carddto.setAae044(jObj.getString("aae044"));
/* 61 */         carddto.setAae135(jObj.getString("aae135"));
/* 62 */         carddto.setEac051(jObj.getString("eac051"));
/* 63 */         carddto.setEac109(Long.valueOf(eac109));
/* 64 */         carddto.setAae036((new SysCal()).getSysdate());
/* 65 */         carddto.setAae011(
/* 66 */             SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 67 */         carddto.setEac052("0");
/* 68 */         carddto.setEaz118("0");
/* 69 */         bs.setMadeCardInfoDto(carddto);
/* 70 */         bs.save();
/*    */       } 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\cardmgmt\sporadiccardmade\SporadicCardMadeVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
