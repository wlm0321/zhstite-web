/*     */ package WEB.com.insigma.siis.local.module.oldagemgmt.ylnxheding;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.common.bs.Aa1aBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.common.bs.YearPolicyParaBS;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.module.oldagemgmt.ylnxheding.YLnxDTO;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.Vector;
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
/*     */ public class YLnxchongxinhedingVS
/*     */   extends VSSupport
/*     */ {
/*     */   public YLnxDTO loadNXInfo(Long aac001) throws AppException {
/*  44 */     YLnxDTO dto = new YLnxDTO();
/*  45 */     HBSession sess = HBUtil.getHBSession();
/*  46 */     Ac01 ac01 = sess.createQuery("from Ac01 where aac001='" + aac001 + "'").list().get(0);
/*  47 */     Ac02 ac02 = sess.createQuery("from Ac02 where aac001='" + aac001 + "' and aae140='10' and aac008='1'").list().get(0);
/*     */     
/*  49 */     Long aic001 = ac02.getAic001();
/*  50 */     if (aic001 == null) {
/*  51 */       aic001 = Long.valueOf(0L);
/*     */     }
/*     */ 
/*     */     
/*  55 */     String sjjf = null;
/*     */     
/*  57 */     String sql = "select decode(nvl(count(*),0),0,'0','1') bzd from ac43 where aac001=" + aac001 + " and aae140='13' and aae017='0'";
/*  58 */     CommonQueryBS query1 = new CommonQueryBS();
/*  59 */     query1.setConnection(sess.connection());
/*  60 */     query1.setQuerySQL(sql);
/*  61 */     Vector<?> vector = query1.query();
/*  62 */     Iterator<?> iterator = vector.iterator();
/*  63 */     if (iterator.hasNext()) {
/*  64 */       HashMap tmp = (HashMap)iterator.next();
/*  65 */       if (Long.valueOf(tmp.get("bzd").toString()).longValue() == 0L) {
/*  66 */         sjjf = sess.createSQLQuery("select sbp_benefitpay.F_CalcRealMonths('" + aac001 + "','" + ac02.getAaz159() + "') from dual").list().get(0).toString();
/*  67 */         if (sjjf == null) {
/*  68 */           sjjf = "0";
/*     */         }
/*     */       } else {
/*  71 */         sjjf = sess.createSQLQuery("select sbp_benefitpay.F_CalcLandRealMonths('" + aac001 + "','" + ac02.getAaz159() + "','" + aic001 + "') from dual").list().get(0).toString();
/*  72 */         if (sjjf == null) {
/*  73 */           sjjf = "0";
/*     */         }
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  81 */     Ac02 ac02yl = sess.createQuery("from Ac02 where aac001='" + aac001 + "' and aae140='20' and aac008='1'").list().get(0);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  88 */     String sjjfyl = sess.createSQLQuery("select sbm_medcare.f_calcmedmonths('" + aac001 + "','" + ac02yl.getAaz159() + "','" + aic001 + "') from dual").list().get(0).toString();
/*  89 */     if (sjjfyl == null) {
/*  90 */       sjjfyl = "0";
/*     */     }
/*     */ 
/*     */     
/*  94 */     Long eac003 = Long.valueOf(Long.parseLong(sjjf) + aic001.longValue());
/*     */     
/*  96 */     Long eac004 = Long.valueOf(Long.parseLong(sjjfyl));
/*  97 */     dto.setEac003(eac003.toString());
/*  98 */     dto.setEac004(eac004.toString());
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 103 */     Double localavg = null;
/* 104 */     Long ym = (new SysCal()).getOpym();
/* 105 */     YearPolicyParaBS yearPolicyParaBS = new YearPolicyParaBS();
/* 106 */     if (ac01.getAac004().equals("1"))
/*     */     {
/*     */       
/* 109 */       localavg = Double.valueOf(yearPolicyParaBS.getYearPolicyPara("2001", ym));
/*     */     }
/* 111 */     if (ac01.getAac004().equals("2"))
/*     */     {
/* 113 */       localavg = Double.valueOf(yearPolicyParaBS.getYearPolicyPara("2002", ym));
/*     */     }
/* 115 */     Long l = Long.valueOf(Math.round(localavg.doubleValue()));
/* 116 */     Long s = Long.valueOf(l.longValue() - eac004.longValue());
/* 117 */     if (s.longValue() > 0L) {
/* 118 */       dto.setEac005(s.toString());
/*     */     } else {
/* 120 */       dto.setEac005("0");
/*     */     } 
/* 122 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(YLnxDTO ylnxdto) throws AppException {
/* 133 */     Long aaz002 = BusinessLogBS.initializeBusLog("A21201", "2");
/* 134 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "AC10");
/* 135 */     Aa1aBS.save6Obj(ylnxdto, aaz002, aaz308, "");
/* 136 */     AuditManager.addAudit(aaz002);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 144 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this, aaz002));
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/* 176 */       BusinessLogBS.auditBusLog(aaz002, "1", "2");
/* 177 */     } catch (Exception e) {
/* 178 */       throw new AppException("瀹℃牳浜嬩欢鍑洪敊", e);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\ylnxheding\YLnxchongxinhedingVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
