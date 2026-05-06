/*    */ package WEB.com.insigma.siis.local.module.cooperativemedicalcare.specialPersonConfirmReturn;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.cooperativemedicalcare.bs.specialPersonConfirmReturnBS;
/*    */ import com.insigma.siis.local.module.cooperativemedicalcare.specialPersonConfirmReturn.returnDTO;
/*    */ import com.insigma.siis.local.module.cooperativemedicalcare.specialPersonConfirmReturn.specialPersonConfirmReturnDTO;
/*    */ import java.util.ArrayList;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class specialPersonConfirmReturnVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<returnDTO> getReturnInfo(Long aac001, Long aaz001, String eac130, String eac131, String eac177, String eac181) throws AppException {
/* 31 */     specialPersonConfirmReturnBS bs = new specialPersonConfirmReturnBS();
/* 32 */     return bs.getReturnInfo(aac001, aaz001, eac130, eac131, eac177, eac181);
/*    */   }
/*    */   
/*    */   public Long save(specialPersonConfirmReturnDTO dto) throws AppException {
/* 36 */     Long aaz002 = null;
/*    */     try {
/* 38 */       aaz002 = BusinessLogBS.initializeBusLog("N20024", "1");
/* 39 */     } catch (Exception exception) {}
/*    */ 
/*    */     
/* 42 */     dto.setAaz002(aaz002);
/*    */     
/* 44 */     List<returnDTO> lists = new ArrayList<returnDTO>();
/* 45 */     JSONArray jList = JSONArray.fromObject(dto.getListData());
/* 46 */     for (int i = 0; i < jList.size(); i++) {
/* 47 */       JSONObject jObj = jList.getJSONObject(i);
/* 48 */       boolean checked = jObj.getBoolean("check");
/* 49 */       if (checked) {
/* 50 */         returnDTO returndto = new returnDTO();
/* 51 */         Long aac001 = Long.valueOf(jObj.getLong("aac001"));
/* 52 */         String eac130 = jObj.getString("eac130");
/* 53 */         String eac131 = jObj.getString("eac131");
/* 54 */         String eac001 = jObj.getString("eac001");
/* 55 */         String aac003 = jObj.getString("aac003");
/* 56 */         String aae135 = jObj.getString("aae135");
/* 57 */         String eac133 = jObj.getString("eac133");
/* 58 */         String eac1332 = jObj.getString("eac1332");
/* 59 */         String eac134 = jObj.getString("eac134");
/* 60 */         String eac1342 = jObj.getString("eac1342");
/* 61 */         String eac135 = jObj.getString("eac135");
/* 62 */         String eac1352 = jObj.getString("eac1352");
/* 63 */         String eac166 = jObj.getString("eac166");
/* 64 */         String eac1662 = jObj.getString("eac1662");
/*    */         
/* 66 */         returndto.setAac001(aac001);
/* 67 */         returndto.setEac130(eac130);
/* 68 */         returndto.setEac131(eac131);
/* 69 */         returndto.setEac001(eac001);
/* 70 */         returndto.setAac003(aac003);
/* 71 */         returndto.setAae135(aae135);
/* 72 */         returndto.setEac133(eac133);
/* 73 */         returndto.setEac1332(eac1332);
/* 74 */         returndto.setEac134(eac134);
/* 75 */         returndto.setEac1342(eac1342);
/* 76 */         returndto.setEac135(eac135);
/* 77 */         returndto.setEac1352(eac1352);
/* 78 */         returndto.setEac166(eac166);
/* 79 */         returndto.setEac1662(eac1662);
/*    */         
/* 81 */         lists.add(returndto);
/*    */       } 
/*    */     } 
/* 84 */     dto.setLists(lists);
/*    */     
/* 86 */     specialPersonConfirmReturnBS bs = new specialPersonConfirmReturnBS();
/* 87 */     bs.save(dto);
/*    */ 
/*    */     
/* 90 */     AuditManager.addAudit(aaz002);
/* 91 */     return aaz002;
/*    */   }
/*    */   
/*    */   public void audit(Long aaz002) throws AppException {}
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\cooperativemedicalcare\specialPersonConfirmReturn\specialPersonConfirmReturnVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
