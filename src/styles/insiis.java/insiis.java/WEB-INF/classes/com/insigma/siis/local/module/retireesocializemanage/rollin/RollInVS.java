/*    */ package WEB.com.insigma.siis.local.module.retireesocializemanage.rollin;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.retireesocializemanage.bs.RollInBS;
/*    */ import com.insigma.siis.local.module.retireesocializemanage.rollin.InfoDto;
/*    */ import com.insigma.siis.local.module.retireesocializemanage.rollin.RollInDto;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ import net.sf.json.JSONArray;
/*    */ import net.sf.json.JSONObject;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class RollInVS
/*    */   extends VSSupport
/*    */ {
/*    */   public Long save(RollInDto dto) throws AppException {
/* 22 */     Long aaz002 = null;
/*    */     try {
/* 24 */       aaz002 = BusinessLogBS.initializeBusLog("I30006", "2");
/* 25 */     } catch (Exception exception) {}
/*    */ 
/*    */     
/* 28 */     dto.setAaz002(aaz002);
/*    */     
/* 30 */     List<InfoDto> lists = new ArrayList<InfoDto>();
/* 31 */     JSONArray jList = JSONArray.fromObject(dto.getGrid1Data());
/* 32 */     for (int i = 0; i < jList.size(); i++) {
/* 33 */       JSONObject jObj = jList.getJSONObject(i);
/* 34 */       InfoDto list = new InfoDto();
/*    */       
/* 36 */       String check = jObj.getString("check");
/* 37 */       if (!"".equals(check) && "true".equals(check)) {
/* 38 */         String check2 = jObj.getString("check2");
/* 39 */         if (!"".equals(check2) && "true".equals(check2));
/*    */ 
/*    */ 
/*    */         
/* 43 */         list.setAac001(Long.valueOf(jObj.getLong("aac001")));
/* 44 */         list.setAac003(jObj.getString("aac003"));
/* 45 */         list.setAae135(jObj.getString("aae135"));
/* 46 */         list.setEab009(jObj.getString("eab009"));
/* 47 */         list.setEab0092(jObj.getString("eab0092"));
/* 48 */         list.setEab0302(jObj.getString("eab0302"));
/* 49 */         list.setAae006(jObj.getString("aae006"));
/* 50 */         list.setAae005(jObj.getString("aae005"));
/* 51 */         lists.add(list);
/*    */       } 
/*    */     } 
/* 54 */     dto.setLists(lists);
/*    */ 
/*    */ 
/*    */     
/* 58 */     List<InfoDto> lists2 = new ArrayList<InfoDto>();
/* 59 */     JSONArray jList2 = JSONArray.fromObject(dto.getGrid1Data());
/* 60 */     for (int j = 0; j < jList2.size(); j++) {
/* 61 */       JSONObject jObj = jList2.getJSONObject(j);
/* 62 */       InfoDto list = new InfoDto();
/* 63 */       String check = jObj.getString("check2");
/* 64 */       if (!"".equals(check) && "true".equals(check)) {
/* 65 */         list.setAac001(Long.valueOf(jObj.getLong("aac001")));
/* 66 */         list.setAac003(jObj.getString("aac003"));
/* 67 */         list.setAae135(jObj.getString("aae135"));
/* 68 */         list.setEab009(jObj.getString("eab009"));
/* 69 */         list.setEab0092(jObj.getString("eab0092"));
/* 70 */         list.setEab0302(jObj.getString("eab0302"));
/* 71 */         list.setAae006(jObj.getString("aae006"));
/* 72 */         list.setAae005(jObj.getString("aae005"));
/* 73 */         lists2.add(list);
/*    */       } 
/*    */     } 
/* 76 */     dto.setLists2(lists2);
/*    */ 
/*    */     
/* 79 */     RollInBS bs = new RollInBS();
/* 80 */     bs.save(dto);
/* 81 */     AuditManager.addAudit(aaz002);
/* 82 */     return aaz002;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void audit(Long aaz002) throws AppException {
/* 90 */     BusinessLogBS.auditBusLog(aaz002, "1", "1");
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\retireesocializemanage\rollin\RollInVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
