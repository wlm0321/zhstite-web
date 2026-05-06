/*     */ package WEB.com.insigma.siis.local.module.netdeclare.netdeclareverify;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*     */ import com.insigma.siis.local.business.common.entity.Aa50;
/*     */ import com.insigma.siis.local.business.netdeclare.bs.NetComUpdateDTO;
/*     */ import com.insigma.siis.local.business.netdeclare.bs.NetVerifyBS;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ import org.hibernate.SQLQuery;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class NetVerifyVS
/*     */   extends VSSupport
/*     */ {
/*     */   private Long aaz002;
/*     */   
/*     */   public List getComAlterInfo(String aab001, String cae005) throws AppException {
/*  31 */     return (new NetVerifyBS()).getComAlterInfo(aab001, cae005);
/*     */   }
/*     */   
/*     */   public List getComAlterInfo2(String aab001, String cae005, String aab301) throws AppException {
/*  35 */     HBSession sess = HBUtil.getHBSession();
/*  36 */     StringBuffer buff = new StringBuffer("select t.cae001,t.cae003,to_char(t.cae005,'yyyy-mm-dd'),a.aae005,a.aae006,c.aab001,b.aab004,a.aae007,a.aab016,a.aab017,a.aab001 aaz001,a.aea001 aea001,b.aab301銆€FROM netrep_jxv6.net_ae10@SB_NET_LINK t,netrep_jxv6.net_ab04@SB_NET_LINK a,ae10 b,ab01 c  WHERE t.cae001=a.cae001 AND a.aab001=b.aaz001 AND t.cae002='41' and t.cae006='2' and t.cae004='1' and b.aaz001=c.aaz001 ");
/*     */ 
/*     */     
/*  39 */     if (aab001 != null && !"".equalsIgnoreCase(aab001)) {
/*  40 */       buff.append(" and a.aab001='" + aab001 + "'");
/*     */     }
/*  42 */     if (!"".equalsIgnoreCase(cae005)) {
/*  43 */       buff.append(" and to_char(t.cae005,'yyyy-mm-dd')='" + cae005 + "'");
/*     */     }
/*  45 */     if (aab301 != null && !"".equals(aab301)) {
/*  46 */       buff.append(" and b.aab301='" + aab301 + "'");
/*     */     }
/*  48 */     buff.append(" order by t.cae005");
/*  49 */     SQLQuery sQLQuery = sess.createSQLQuery(buff.toString());
/*  50 */     List list = sQLQuery.list();
/*  51 */     if (list.size() <= 0) {
/*  52 */       throw new AppException("娌℃湁绗﹀悎鏉′欢鐨勪俊鎭紒");
/*     */     }
/*  54 */     return list;
/*     */   }
/*     */   
/*     */   public List getComInfo() throws AppException {
/*  58 */     return (new NetVerifyBS()).getComInfo();
/*     */   }
/*     */   
/*     */   public List getComInfo2(String aab301) throws AppException {
/*  62 */     HBSession sess = HBUtil.getHBSession();
/*  63 */     StringBuffer buff = new StringBuffer("select t.cae001,t.cae003,to_char(t.cae005,'yyyy-mm-dd'),a.aae005,a.aae006,c.aab001,b.aab004,a.aae007,a.aab016,a.aab017,a.aab001 aaz001,a.aea001 aea001,b.aab301銆€FROM netrep_jxv6.net_ae10@SB_NET_LINK t,netrep_jxv6.net_ab04@SB_NET_LINK a ,ae10 b,ab01 c WHERE t.cae001=a.cae001 AND a.aab001=b.aaz001 AND t.cae002='41' and t.cae006='2' and t.cae004='1' and c.aaz001=a.aab001");
/*     */ 
/*     */     
/*  66 */     if (aab301 != null && "".equals(aab301)) {
/*  67 */       buff.append(" b.aab301='" + aab301 + "'");
/*     */     }
/*  69 */     buff.append(" order by t.cae005");
/*  70 */     SQLQuery sQLQuery = sess.createSQLQuery(buff.toString());
/*  71 */     List list = sQLQuery.list();
/*  72 */     if (list.size() <= 0) {
/*  73 */       throw new AppException("娌℃湁绗﹀悎鏉′欢鐨勪俊鎭紒");
/*     */     }
/*  75 */     return list;
/*     */   }
/*     */   public void save(NetComUpdateDTO dto) throws AppException {
/*  78 */     BusinessLogDTO logDto = new BusinessLogDTO();
/*  79 */     logDto.setAaa121("A40001");
/*     */     try {
/*  81 */       this.aaz002 = BusinessLogBS.initializeBusLog("A40001", "1");
/*  82 */     } catch (Exception e) {
/*  83 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*     */     } 
/*  85 */     NetVerifyBS bs = new NetVerifyBS();
/*  86 */     dto.setAaz002(this.aaz002);
/*  87 */     bs.save(dto);
/*  88 */     AuditManager.addAudit(this.aaz002);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/*  99 */     HBSession session = HBUtil.getHBSession();
/* 100 */     NetVerifyBS bs = new NetVerifyBS();
/* 101 */     Query query_aa50 = session.createQuery(" from Aa50 a where a.aaz002 =:aaz002 order by a.aaz308 asc");
/* 102 */     query_aa50.setLong("aaz002", aaz002.longValue());
/* 103 */     List<Aa50> listAa50 = query_aa50.list();
/* 104 */     for (int i = 0; i < listAa50.size(); i++) {
/* 105 */       Aa50 aa50 = listAa50.get(i);
/* 106 */       if ("AE18".equalsIgnoreCase(aa50.getAaz309())) {
/* 107 */         bs.audit(aa50.getAaz308());
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void saveFail(NetComUpdateDTO dto) throws AppException {
/* 117 */     NetVerifyBS bs = new NetVerifyBS();
/* 118 */     bs.saveFail(dto);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\netdeclare\netdeclareverify\NetVerifyVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
