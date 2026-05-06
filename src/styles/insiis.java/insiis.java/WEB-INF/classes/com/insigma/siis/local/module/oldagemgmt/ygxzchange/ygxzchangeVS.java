/*    */ package WEB.com.insigma.siis.local.module.oldagemgmt.ygxzchange;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*    */ import com.insigma.siis.local.business.common.bs.Aa1aBS;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*    */ import com.insigma.siis.local.module.oldagemgmt.ygxzchange.ygxzchangeDTO;
/*    */ import java.util.List;
/*    */ import org.hibernate.Query;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ygxzchangeVS
/*    */   extends VSSupport
/*    */ {
/*    */   public String getPersonhk(Long aac001) throws AppException {
/* 28 */     HBSession sess = HBUtil.getHBSession();
/* 29 */     String s = "";
/*    */     try {
/* 31 */       Query query = sess.createQuery("from Ac20 where aac001=:aac001 and aae140='12'");
/* 32 */       query.setLong("aac001", aac001.longValue());
/* 33 */       List<Ac20> ac20List = query.list();
/* 34 */       s = ((Ac20)ac20List.get(0)).getAac013();
/*    */     }
/* 36 */     catch (Exception exception) {}
/*    */ 
/*    */     
/* 39 */     return s;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(ygxzchangeDTO dto) throws NumberFormatException, AppException {
/* 45 */     Long aaz002 = BusinessLogBS.initializeBusLog("A10063", "1");
/* 46 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "Aala");
/* 47 */     Aa1aBS.save6Obj(dto, aaz002, aaz308, "");
/* 48 */     AuditManager.addAudit(aaz002);
/*    */   }
/*    */   
/*    */   public void audit(Long aaz002) throws AppException {
/* 52 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this, aaz002));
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
/*    */ 
/*    */     
/*    */     try {
/* 71 */       BusinessLogBS.auditBusLog(aaz002, "1", "1");
/* 72 */     } catch (Exception e) {
/* 73 */       throw new AppException("瀹℃牳浜嬩欢鍑洪敊", e);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\ygxzchange\ygxzchangeVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
