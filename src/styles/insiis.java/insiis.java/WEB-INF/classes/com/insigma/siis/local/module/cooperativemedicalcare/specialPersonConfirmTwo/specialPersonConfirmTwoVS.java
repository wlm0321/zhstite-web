/*    */ package WEB.com.insigma.siis.local.module.cooperativemedicalcare.specialPersonConfirmTwo;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.cooperativemedicalcare.bs.specialPersonConfirmTwoBS;
/*    */ import com.insigma.siis.local.module.cooperativemedicalcare.specialPersonConfirmTwo.returnDTO;
/*    */ import com.insigma.siis.local.module.cooperativemedicalcare.specialPersonConfirmTwo.specialPersonConfirmTwoDTO;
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
/*    */ 
/*    */ 
/*    */ public class specialPersonConfirmTwoVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<returnDTO> getReturnInfo(String eac130, String eac131, String eac177, String eac181) throws AppException {
/* 33 */     specialPersonConfirmTwoBS bs = new specialPersonConfirmTwoBS();
/* 34 */     return bs.getReturnInfo(eac130, eac131, eac177, eac181);
/*    */   }
/*    */   
/*    */   public Long save(specialPersonConfirmTwoDTO dto) throws AppException {
/* 38 */     Long aaz002 = null;
/*    */     try {
/* 40 */       aaz002 = BusinessLogBS.initializeBusLog("N20025", "1");
/* 41 */     } catch (Exception exception) {}
/*    */ 
/*    */     
/* 44 */     dto.setAaz002(aaz002);
/*    */     
/* 46 */     List<returnDTO> lists = new ArrayList<returnDTO>();
/* 47 */     JSONArray jList = JSONArray.fromObject(dto.getListData());
/* 48 */     for (int i = 0; i < jList.size(); i++) {
/* 49 */       JSONObject jObj = jList.getJSONObject(i);
/* 50 */       boolean checked = jObj.getBoolean("check");
/* 51 */       if (checked) {
/* 52 */         returnDTO returndto = new returnDTO();
/* 53 */         Long aac001 = Long.valueOf(jObj.getLong("aac001"));
/* 54 */         String eac130 = jObj.getString("eac130");
/* 55 */         String eac131 = jObj.getString("eac131");
/* 56 */         String eac001 = jObj.getString("eac001");
/* 57 */         String aac003 = jObj.getString("aac003");
/* 58 */         String aae135 = jObj.getString("aae135");
/* 59 */         String eac133 = jObj.getString("eac133");
/* 60 */         String eac1332 = jObj.getString("eac1332");
/* 61 */         String eac134 = jObj.getString("eac134");
/* 62 */         String eac1342 = jObj.getString("eac1342");
/* 63 */         String eac135 = jObj.getString("eac135");
/* 64 */         String eac1352 = jObj.getString("eac1352");
/* 65 */         String eac166 = jObj.getString("eac166");
/* 66 */         String eac1662 = jObj.getString("eac1662");
/*    */         
/* 68 */         returndto.setAac001(aac001);
/* 69 */         returndto.setEac130(eac130);
/* 70 */         returndto.setEac131(eac131);
/* 71 */         returndto.setEac001(eac001);
/* 72 */         returndto.setAac003(aac003);
/* 73 */         returndto.setAae135(aae135);
/* 74 */         returndto.setEac133(eac133);
/* 75 */         returndto.setEac1332(eac1332);
/* 76 */         returndto.setEac134(eac134);
/* 77 */         returndto.setEac1342(eac1342);
/* 78 */         returndto.setEac135(eac135);
/* 79 */         returndto.setEac1352(eac1352);
/* 80 */         returndto.setEac166(eac166);
/* 81 */         returndto.setEac1662(eac1662);
/*    */         
/* 83 */         lists.add(returndto);
/*    */       } 
/*    */     } 
/* 86 */     dto.setLists(lists);
/*    */     
/* 88 */     specialPersonConfirmTwoBS bs = new specialPersonConfirmTwoBS();
/* 89 */     if (dto.getFlag() != null && dto.getFlag().equals("1")) {
/*    */       
/* 91 */       bs.save1(dto);
/* 92 */     } else if (dto.getFlag() != null && dto.getFlag().equals("2")) {
/*    */       
/* 94 */       bs.save2(dto);
/*    */     } 
/*    */     
/* 97 */     AuditManager.addAudit(aaz002);
/* 98 */     return aaz002;
/*    */   }
/*    */   
/*    */   public void audit(Long aaz002) throws AppException {}
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\cooperativemedicalcare\specialPersonConfirmTwo\specialPersonConfirmTwoVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
