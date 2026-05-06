/*     */ package WEB.com.insigma.siis.local.module.oldagemgmt.ybageelement;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac10;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.oldage.bs.OldAgeElementBS;
/*     */ import com.insigma.siis.local.business.oldage.bs.OldAgeElementDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.OldAgeElementLoadDTO;
/*     */ import com.insigma.siis.local.module.oldagemgmt.ybageelement.YBAgeElementForm;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Vector;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class YBAgeElementVS
/*     */   extends VSSupport
/*     */ {
/*     */   public List<OldAgeElementDTO> retriveElementsInfo(Long aac001) throws AppException {
/*  45 */     return (new OldAgeElementBS()).retriveElementsInfo(aac001);
/*     */   }
/*     */   
/*     */   public OldAgeElementLoadDTO loadAzz001Info(Long aac001) throws AppException {
/*  49 */     return (new OldAgeElementBS()).loadAzz001Info(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Long geizhnx(Long aac001) throws AppException {
/*  61 */     HBSession sess = HBUtil.getHBSession();
/*  62 */     CommonQueryBS query = new CommonQueryBS();
/*  63 */     query.setConnection(sess.connection());
/*  64 */     String sql = "SELECT sum(qcnx) zhnx FROM (  SELECT floor(aae003 / 100) AAE001, SUM(DECODE(AAE140, 20, EAC003, 0)) ybnx,SUM(DECODE(AAE140, 10, EAC003, 0)) ylnx,SUM(DECODE(AAE140, 11, EAC003, 0)) synx,SUM(DECODE(AAE140, 13, EAC003, 0)) bzdnx,count(distinct aae003) qcnx  FROM AC43 WHERE EAC002 = '0' AND EAC003 <> 0 AND AAE017 = '0' AND AAE140 IN ('10', '11', '13','20') AND aae078 <> '0' AND AAE003 < 201501 and aac001='" + 
/*     */       
/*  66 */       aac001 + "' group by floor(aae003 / 100) " + 
/*  67 */       " union all " + 
/*  68 */       " SELECT floor(aae003 / 100) AAE001,SUM(DECODE(AAE140, 20, EAC003, 0)) ybnx,0 ylnx,0 synx,0 bzdnx,count(distinct aae003) qcnx " + 
/*  69 */       "FROM AC43 WHERE EAC002 = '0' AND EAC003 <> '0' AND AAE017 = '0' AND AAE140 ='20' AND aae078 <> '0' AND AAE003 >= 201501 and aac001=" + aac001 + " group by floor(aae003 / 100)   ) " + 
/*  70 */       "order by aae001";
/*  71 */     query.setQuerySQL(sql);
/*  72 */     Vector<?> vector = query.query();
/*  73 */     Iterator<?> iterator = vector.iterator();
/*  74 */     Long zhnx = Long.valueOf(0L);
/*  75 */     if (iterator.hasNext()) {
/*  76 */       HashMap tmp = (HashMap)iterator.next();
/*  77 */       zhnx = Long.valueOf(tmp.get("zhnx").toString());
/*     */     } 
/*  79 */     return zhnx;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(YBAgeElementForm YBForm) throws AppException {
/*  93 */     Long aaz002 = BusinessLogBS.initializeBusLog("Y10011", "2");
/*     */     
/*  95 */     HBSession sess = HBUtil.getHBSession();
/*  96 */     Query query_ac10 = sess.createQuery("from Ac10 a where a.aac001=:aac001 and a.aac155='ZHNX'");
/*  97 */     query_ac10.setLong("aac001", YBForm.getAac001().longValue());
/*  98 */     if (query_ac10.list().size() > 0) {
/*  99 */       Ac10 ac10 = query_ac10.list().get(0);
/* 100 */       ac10.setAac156(YBForm.getZhnx());
/* 101 */       sess.update(ac10);
/*     */     } else {
/* 103 */       Ac10 ac10 = new Ac10();
/* 104 */       ac10.setAac155("ZHNX");
/* 105 */       ac10.setAac156(YBForm.getZhnx());
/* 106 */       ac10.setAac001(YBForm.getAac001());
/* 107 */       ac10.setAaz305(Long.valueOf(HBUtil.getSequence("SQ_AAZ305")));
/* 108 */       sess.save(ac10);
/*     */     } 
/*     */     
/* 111 */     AuditManager.addAudit(aaz002);
/*     */   }
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 115 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\ybageelement\YBAgeElementVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
