/*    */ package WEB.com.insigma.siis.local.module.accoutmgmt.oldaccountadjust;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.siis.local.business.accountmanage.bs.OldAccountAdjustDTO;
/*    */ import com.insigma.siis.local.business.accountmanage.bs.OldAccountAdjustEventBS;
/*    */ import com.insigma.siis.local.business.accountmanage.entity.Ic53;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.entity.Aa50;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ public class OldAccountAdjustVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<Ic53> findpersonoldinfo(Long aac001) throws AppException {
/* 31 */     return (new OldAccountAdjustEventBS()).findpersonoldinfo(aac001);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(OldAccountAdjustDTO OldAccAdjDTO) throws AppException {
/*    */     Long aaz002;
/*    */     try {
/* 41 */       aaz002 = BusinessLogBS.initializeBusLog("A20063", "1");
/* 42 */     } catch (Exception e) {
/* 43 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*    */     } 
/* 45 */     OldAccAdjDTO.setAaz002(aaz002);
/* 46 */     OldAccountAdjustEventBS bs = new OldAccountAdjustEventBS();
/* 47 */     bs.setOldAccAdjDTO(OldAccAdjDTO);
/* 48 */     bs.save();
/* 49 */     AuditManager.addAudit(aaz002);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void audit(Long aaz002) throws AppException {
/* 57 */     HBSession session = HBUtil.getHBSession();
/* 58 */     Query query_aa50 = session.createQuery(" from Aa50 a where a.aaz002 =:aaz002 order by a.aaz308 asc");
/* 59 */     query_aa50.setLong("aaz002", aaz002.longValue());
/* 60 */     List<Aa50> list_aa50 = query_aa50.list();
/* 61 */     OldAccountAdjustEventBS bs = new OldAccountAdjustEventBS();
/* 62 */     bs.saveold(aaz002);
/* 63 */     for (int i = 0; i < list_aa50.size(); i++) {
/*    */       
/* 65 */       Aa50 aa50 = list_aa50.get(i);
/* 66 */       if ("ACA1".equalsIgnoreCase(aa50.getAaz309())) {
/*    */         
/* 68 */         bs.load(aa50.getAaz308());
/* 69 */         bs.audit();
/*    */       } 
/*    */     } 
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
/*    */ 
/*    */     
/* 91 */     BusinessLogBS.auditBusLog(aaz002, "1", "1");
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\accoutmgmt\oldaccountadjust\OldAccountAdjustVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
