/*    */ package WEB.com.insigma.siis.local.module.retireesocializemanage.personexception;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.retireesocializemanage.bs.PersonExceptionBS;
/*    */ import com.insigma.siis.local.module.retireesocializemanage.personexception.PersonExceptionDto;
/*    */ import com.insigma.siis.local.module.retireesocializemanage.personexception.personInfo;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ import net.sf.json.JSONArray;
/*    */ import net.sf.json.JSONObject;
/*    */ 
/*    */ public class PersonExceptionVS
/*    */   extends VSSupport
/*    */ {
/*    */   public Long save(PersonExceptionDto dto) throws AppException {
/* 19 */     Long aaz002 = null;
/*    */     try {
/* 21 */       aaz002 = BusinessLogBS.initializeBusLog("I30004", "1");
/* 22 */     } catch (Exception exception) {}
/*    */ 
/*    */     
/* 25 */     dto.setAaz002(aaz002);
/*    */     
/* 27 */     List<personInfo> lists = new ArrayList<personInfo>();
/* 28 */     JSONArray jList = JSONArray.fromObject(dto.getGrid1Data());
/* 29 */     for (int i = 0; i < jList.size(); i++) {
/* 30 */       JSONObject jObj = jList.getJSONObject(i);
/* 31 */       personInfo list = new personInfo();
/* 32 */       list.setAac001(Long.valueOf(jObj.getLong("aac001")));
/* 33 */       if ("姝讳骸".equals(jObj.getString("ifa020"))) {
/* 34 */         list.setIfa020("00");
/*    */       }
/* 36 */       if ("澶辫釜".equals(jObj.getString("ifa020"))) {
/* 37 */         list.setIfa020("01");
/*    */       }
/* 39 */       if ("鍏昏€佸緟閬囬噸澶嶄韩鍙?.equals(jObj.getString("ifa020"))) {
/* 40 */         list.setIfa020("02");
/*    */       }
/* 42 */       lists.add(list);
/*    */     } 
/* 44 */     dto.setLists(lists);
/*    */     
/* 46 */     PersonExceptionBS bs = new PersonExceptionBS();
/* 47 */     bs.save(dto);
/* 48 */     AuditManager.addAudit(aaz002);
/* 49 */     return aaz002;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void audit(Long aaz002) throws AppException {
/* 57 */     BusinessLogBS.auditBusLog(aaz002, "1", "1");
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\retireesocializemanage\personexception\PersonExceptionVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
