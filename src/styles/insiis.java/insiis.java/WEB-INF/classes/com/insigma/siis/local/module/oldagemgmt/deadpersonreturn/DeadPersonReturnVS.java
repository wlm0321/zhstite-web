/*    */ package WEB.com.insigma.siis.local.module.oldagemgmt.deadpersonreturn;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*    */ import com.insigma.siis.local.business.oldage.bs.DeadPersonReturnBS;
/*    */ import com.insigma.siis.local.business.oldage.bs.DeadPersonReturnDTO;
/*    */ import com.insigma.siis.local.business.oldage.bs.DeadPersonReturnSaveDTO;
/*    */ import com.insigma.siis.local.business.oldage.bs.HistoryPayInfoDTO;
/*    */ import com.insigma.siis.local.business.suburbiamgmt.bs.AllAroundQueryBS;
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
/*    */ public class DeadPersonReturnVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<HistoryPayInfoDTO> retrieveHisPayInfo(Long aac001, Long eaz047) throws AppException {
/* 32 */     return (new AllAroundQueryBS()).retrieveHisPayInfo(aac001, eaz047);
/*    */   }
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
/*    */   public DeadPersonReturnDTO basicVerify(Long aac001) throws AppException {
/* 45 */     DeadPersonReturnBS bs = new DeadPersonReturnBS();
/* 46 */     return bs.basicVerify(aac001);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(DeadPersonReturnDTO formdto) throws AppException {
/* 53 */     Long aaz002 = BusinessLogBS.initializeBusLog("I10036", "2");
/* 54 */     JSONArray jList = JSONArray.fromObject(formdto.getListData());
/* 55 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "AC82");
/* 56 */     List<DeadPersonReturnSaveDTO> list_dto = new ArrayList<DeadPersonReturnSaveDTO>();
/* 57 */     for (int i = 0; i < jList.size(); i++) {
/* 58 */       JSONObject jObj = jList.getJSONObject(i);
/* 59 */       DeadPersonReturnSaveDTO dto1 = new DeadPersonReturnSaveDTO();
/*    */       
/* 61 */       dto1.setEaz047(Long.valueOf(jObj.getString("eaz047")));
/* 62 */       dto1.setAaz308(aaz308);
/* 63 */       dto1.setAaz002(aaz002);
/* 64 */       list_dto.add(dto1);
/*    */     } 
/*    */     
/* 67 */     DeadPersonReturnBS bs = new DeadPersonReturnBS();
/* 68 */     bs.setItems(list_dto);
/* 69 */     bs.save();
/* 70 */     AuditManager.addAudit(aaz002);
/*    */   }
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
/*    */   public void audit(Long aaz002) throws AppException {
/* 85 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/* 98 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\deadpersonreturn\DeadPersonReturnVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
