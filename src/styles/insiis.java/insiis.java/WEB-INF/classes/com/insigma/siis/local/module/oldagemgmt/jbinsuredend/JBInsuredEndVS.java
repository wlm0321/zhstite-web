/*    */ package WEB.com.insigma.siis.local.module.oldagemgmt.jbinsuredend;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.EndInsureEventBS;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*    */ import com.insigma.siis.local.business.common.entity.Aa50;
/*    */ import com.insigma.siis.local.business.oldage.bs.JBInsuredEndBS;
/*    */ import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac02DTO;
/*    */ import com.insigma.siis.local.module.oldagemgmt.jbinsuredend.JBInsuredEndDTO;
/*    */ import java.util.List;
/*    */ import org.hibernate.Query;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class JBInsuredEndVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<Ac02DTO> findPersonInsureInfoEnd(Long aac001) throws AppException {
/* 27 */     JBInsuredEndBS bs = new JBInsuredEndBS();
/* 28 */     return bs.findInsureInfo(aac001);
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
/*    */   public Long Save(JBInsuredEndDTO savedto) throws AppException {
/* 41 */     BusinessLogDTO logDto = new BusinessLogDTO();
/* 42 */     logDto.setAaa121("A20085");
/* 43 */     Long aaz002 = null;
/*    */     try {
/* 45 */       aaz002 = BusinessLogBS.initializeBusLog("A20085", "1");
/* 46 */     } catch (Exception e) {
/* 47 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*    */     } 
/* 49 */     savedto.setAaz002(aaz002);
/* 50 */     JBInsuredEndBS bs = new JBInsuredEndBS();
/* 51 */     bs.save(savedto);
/* 52 */     AuditManager.addAudit(aaz002);
/* 53 */     return aaz002;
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
/* 68 */     HBSession session = HBUtil.getHBSession();
/* 69 */     EndInsureEventBS eventbs = new EndInsureEventBS();
/* 70 */     Query query = session.createQuery(" from Aa50 a where a.aaz002 =:aaz002 order by a.aaz308 asc");
/* 71 */     query.setLong("aaz002", aaz002.longValue());
/* 72 */     List<Aa50> listAa50 = query.list();
/* 73 */     if (listAa50.size() <= 0) {
/* 74 */       throw new AppException("鎵句笉鍒颁笟鍔′簨浠朵俊鎭?");
/*    */     }
/* 76 */     for (int i = 0; i < listAa50.size(); i++) {
/* 77 */       Aa50 aa50 = listAa50.get(i);
/* 78 */       if ("AC05".equalsIgnoreCase(aa50.getAaz309())) {
/* 79 */         eventbs.load(aa50.getAaz308());
/*    */       }
/*    */     } 
/* 82 */     eventbs.audit(aaz002);
/* 83 */     BusinessLogBS.auditBusLog(aaz002, "1", "1");
/*    */   }
/*    */ 
/*    */   
/*    */   public String findPersonJBBZ(Long aac001) throws AppException {
/* 88 */     JBInsuredEndBS bs = new JBInsuredEndBS();
/* 89 */     return bs.findPersonJBBZ(aac001);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\jbinsuredend\JBInsuredEndVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
