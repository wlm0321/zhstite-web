/*    */ package WEB.com.insigma.siis.local.module.accoutmgmt.oldaccountcheck;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.siis.local.business.accountmanage.bs.OldAccountCheckBS;
/*    */ import com.insigma.siis.local.business.accountmanage.bs.OldAccountCheckDTO;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*    */ import com.insigma.siis.local.module.accoutmgmt.oldaccountcheck.OldAccountCheckSaveDTO;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ import net.sf.json.JSONArray;
/*    */ import net.sf.json.JSONObject;
/*    */ 
/*    */ public class OldAccountCheckVS
/*    */   extends VSSupport {
/*    */   public Long getInsureInfo(Long aac001) throws AppException {
/* 19 */     OldAccountCheckBS bs = new OldAccountCheckBS();
/* 20 */     return bs.getInsureInfo(aac001);
/*    */   }
/*    */   
/*    */   public List<OldAccountCheckDTO> getAccountInfo(Long aac001) throws AppException {
/* 24 */     OldAccountCheckBS bs = new OldAccountCheckBS();
/* 25 */     return bs.getAccountInfo(aac001);
/*    */   }
/*    */   public void save(OldAccountCheckSaveDTO dto) throws AppException {
/* 28 */     Long aaz002 = BusinessLogBS.initializeBusLog("A50001", "1");
/* 29 */     JSONArray jList = JSONArray.fromObject(dto.getGridItemData());
/* 30 */     List<OldAccountCheckDTO> list = new ArrayList<OldAccountCheckDTO>();
/* 31 */     for (int i = 0; i < jList.size(); i++) {
/* 32 */       JSONObject obj = jList.getJSONObject(i);
/* 33 */       OldAccountCheckDTO checkdto = new OldAccountCheckDTO();
/* 34 */       checkdto.setAac001(Long.valueOf(obj.getLong("aac001")));
/* 35 */       checkdto.setAaz159(Long.valueOf(obj.getLong("aaz159")));
/* 36 */       checkdto.setAae001(Long.valueOf(obj.getLong("aae001")));
/* 37 */       checkdto.setAic080(Double.valueOf(obj.getDouble("aic080")));
/* 38 */       checkdto.setAic079(Long.valueOf(obj.getLong("aic079")));
/* 39 */       checkdto.setXtbj(Double.valueOf(obj.getDouble("xtbj")));
/* 40 */       checkdto.setXzqsf(Double.valueOf(obj.getDouble("xzqsf")));
/* 41 */       checkdto.setXzqcy(Double.valueOf(obj.getDouble("xzqcy")));
/* 42 */       checkdto.setSjsf(Double.valueOf(obj.getDouble("sjsf")));
/* 43 */       checkdto.setSjcy(Double.valueOf(obj.getDouble("sjcy")));
/*    */       
/* 45 */       checkdto.setZcxz(obj.getString("zcxz"));
/* 46 */       if (obj.getString("xghjfjs") == null || obj.getString("xghjfjs") == "") {
/* 47 */         checkdto.setXghjfjs(null);
/*    */       } else {
/* 49 */         checkdto.setXghjfjs(Double.valueOf(obj.getDouble("xghjfjs")));
/*    */       } 
/* 51 */       if (obj.getString("xghzfbj") == null || obj.getString("xghzfbj") == "") {
/* 52 */         checkdto.setXghzfbj(null);
/*    */       } else {
/* 54 */         checkdto.setXghzfbj(Double.valueOf(obj.getDouble("xghzfbj")));
/*    */       } 
/* 56 */       list.add(checkdto);
/*    */     } 
/* 58 */     OldAccountCheckBS bs = new OldAccountCheckBS();
/* 59 */     bs.setList(list);
/* 60 */     bs.save(aaz002);
/* 61 */     AuditManager.addAudit(aaz002);
/*    */   }
/*    */   public void audit(Long aaz002) throws AppException {
/* 64 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/*    */     try {
/* 71 */       BusinessLogBS.auditBusLog(aaz002, "1", "1");
/* 72 */     } catch (Exception e) {
/* 73 */       throw new AppException("瀹℃牳浜嬩欢鍑洪敊", e);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\accoutmgmt\oldaccountcheck\OldAccountCheckVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
