/*    */ package WEB.com.insigma.siis.local.module.cooperativemedicalcare.specialPersonConfirm;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.cooperativemedicalcare.bs.SpecialPersonConfirmBS;
/*    */ import com.insigma.siis.local.module.cooperativemedicalcare.specialPersonConfirm.SpecialPersonConfirmDTO;
/*    */ import com.insigma.siis.local.module.cooperativemedicalcare.specialPersonConfirm.specialPersonConfirmSaveDTO;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ import net.sf.json.JSONArray;
/*    */ import net.sf.json.JSONObject;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class SpecialPersonConfirmVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<SpecialPersonConfirmDTO> getPersonInfo(Long jfnd, String lx, String eac130, String eac131) throws AppException {
/* 21 */     SpecialPersonConfirmBS bs = new SpecialPersonConfirmBS();
/* 22 */     return bs.getPersonInfo(jfnd, lx, eac130, eac131);
/*    */   }
/*    */   
/*    */   public Long save(specialPersonConfirmSaveDTO dto) throws AppException {
/* 26 */     Long aaz002 = null;
/*    */     try {
/* 28 */       aaz002 = BusinessLogBS.initializeBusLog("N20023", "1");
/* 29 */     } catch (Exception exception) {}
/*    */ 
/*    */     
/* 32 */     dto.setAaz002(aaz002);
/* 33 */     List<SpecialPersonConfirmDTO> lists = new ArrayList<SpecialPersonConfirmDTO>();
/* 34 */     JSONArray jList = JSONArray.fromObject(dto.getGridData());
/* 35 */     for (int i = 0; i < jList.size(); i++) {
/* 36 */       JSONObject jObj = jList.getJSONObject(i);
/* 37 */       boolean checked = jObj.getBoolean("check");
/* 38 */       if (checked) {
/* 39 */         SpecialPersonConfirmDTO specialPersonConfirmDTO = new SpecialPersonConfirmDTO();
/* 40 */         Long aac001 = Long.valueOf(jObj.getLong("aac001"));
/* 41 */         String eac130 = jObj.getString("eac130");
/* 42 */         String eac131 = jObj.getString("eac131");
/* 43 */         String eac001 = jObj.getString("eac001");
/* 44 */         String aac003 = jObj.getString("aac003");
/* 45 */         String aac004 = jObj.getString("aac004");
/* 46 */         String aae135 = jObj.getString("aae135");
/* 47 */         String eac133 = jObj.getString("eac133");
/* 48 */         String eac1332 = jObj.getString("eac1332");
/* 49 */         String eac134 = jObj.getString("eac134");
/* 50 */         String eac1342 = jObj.getString("eac1342");
/* 51 */         String eac135 = jObj.getString("eac135");
/* 52 */         String eac1352 = jObj.getString("eac1352");
/* 53 */         String eac166 = jObj.getString("eac166");
/* 54 */         String eac1662 = jObj.getString("eac1662");
/* 55 */         if (jObj.containsKey("eac1343")) {
/* 56 */           specialPersonConfirmDTO.setEac1343(jObj.getString("eac1343"));
/*    */         }
/*    */         
/* 59 */         specialPersonConfirmDTO.setAac001(aac001);
/* 60 */         specialPersonConfirmDTO.setEac130(eac130);
/* 61 */         specialPersonConfirmDTO.setEac131(eac131);
/* 62 */         specialPersonConfirmDTO.setEac001(eac001);
/* 63 */         specialPersonConfirmDTO.setAac003(aac003);
/* 64 */         specialPersonConfirmDTO.setAac004(aac004);
/* 65 */         specialPersonConfirmDTO.setAae135(aae135);
/* 66 */         specialPersonConfirmDTO.setEac133(eac133);
/* 67 */         specialPersonConfirmDTO.setEac1332(eac1332);
/* 68 */         specialPersonConfirmDTO.setEac134(eac134);
/* 69 */         specialPersonConfirmDTO.setEac1342(eac1342);
/* 70 */         specialPersonConfirmDTO.setEac135(eac135);
/* 71 */         specialPersonConfirmDTO.setEac1352(eac1352);
/* 72 */         specialPersonConfirmDTO.setEac166(eac166);
/* 73 */         specialPersonConfirmDTO.setEac1662(eac1662);
/*    */ 
/*    */         
/* 76 */         lists.add(specialPersonConfirmDTO);
/*    */       } 
/*    */     } 
/*    */     
/* 80 */     dto.setGridList(lists);
/* 81 */     SpecialPersonConfirmBS bs = new SpecialPersonConfirmBS();
/* 82 */     bs.save(dto);
/*    */     
/* 84 */     AuditManager.addAudit(aaz002);
/* 85 */     return aaz002;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void audit(Long aaz002) throws AppException {
/* 93 */     SpecialPersonConfirmBS bs = new SpecialPersonConfirmBS();
/* 94 */     bs.audit(aaz002);
/*    */     try {
/* 96 */       BusinessLogBS.auditBusLog(aaz002, "1", "1");
/* 97 */     } catch (Exception e) {
/* 98 */       throw new AppException("瀹℃牳浜嬩欢鍑洪敊", e);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\cooperativemedicalcare\specialPersonConfirm\SpecialPersonConfirmVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
