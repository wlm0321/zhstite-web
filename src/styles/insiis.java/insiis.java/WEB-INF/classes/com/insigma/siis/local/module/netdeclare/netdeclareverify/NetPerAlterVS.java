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
/*     */ import com.insigma.siis.local.business.netdeclare.bs.NetPersonAlterDTO;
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
/*     */ public class NetPerAlterVS
/*     */   extends VSSupport
/*     */ {
/*     */   private Long aaz002;
/*     */   
/*     */   public List getPersonAlterInfo(String cae005) throws AppException {
/*  28 */     return (new NetVerifyBS()).getPersonAlterInfo(cae005);
/*     */   }
/*     */   public List getPersonAlterInfo2(String cae005, String aab301) throws AppException {
/*  31 */     HBSession sess = HBUtil.getHBSession();
/*  32 */     StringBuffer buff = new StringBuffer("select t.cae001,t.cae003,to_char(t.cae005,'yyyy-mm-dd'),c.aac003,a.aae005,a.aae006,a.aac001,a.aae007,a.aae008,a.aae009 from netrep_jxv6.net_ae10@SB_NET_LINK t,netrep_jxv6.net_ac20@SB_NET_LINK a,ac01 c,ae10 dWHERE t.cae001=a.cae001 and a.aac001=c.aac001 AND t.cae002='42' and t.cae006='2' and t.cae004='1'");
/*     */ 
/*     */     
/*  35 */     if (cae005 != null && !"".equalsIgnoreCase(cae005)) {
/*  36 */       buff.append(" and to_char(t.cae005,'yyyy-mm-dd')='" + cae005 + "'");
/*     */     }
/*  38 */     buff.append(" order by t.cae005");
/*  39 */     SQLQuery sQLQuery = sess.createSQLQuery(buff.toString());
/*  40 */     List list = sQLQuery.list();
/*  41 */     if (list.size() <= 0) {
/*  42 */       throw new AppException("娌℃湁绗﹀悎鏉′欢鐨勪俊鎭紒");
/*     */     }
/*  44 */     return list;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void onSave(NetPersonAlterDTO alterDTO) throws AppException {
/*  50 */     BusinessLogDTO logDto = new BusinessLogDTO();
/*     */     
/*  52 */     logDto.setAaa121("A40002");
/*     */     try {
/*  54 */       this.aaz002 = BusinessLogBS.initializeBusLog("A40002", "1");
/*  55 */     } catch (Exception e) {
/*  56 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*     */     } 
/*  58 */     NetVerifyBS bs = new NetVerifyBS();
/*  59 */     alterDTO.setAaz002(this.aaz002);
/*  60 */     bs.onSave(alterDTO);
/*  61 */     AuditManager.addAudit(this.aaz002);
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
/*     */   public void audit(Long aaz002) throws AppException {
/*  75 */     HBSession session = HBUtil.getHBSession();
/*  76 */     NetVerifyBS bs = new NetVerifyBS();
/*  77 */     Query query_aa50 = session.createQuery(" from Aa50 a where a.aaz002 =:aaz002 order by a.aaz308 asc");
/*  78 */     query_aa50.setLong("aaz002", aaz002.longValue());
/*  79 */     List<Aa50> listAa50 = query_aa50.list();
/*  80 */     for (int i = 0; i < listAa50.size(); i++) {
/*  81 */       Aa50 aa50 = listAa50.get(i);
/*  82 */       if ("AC30".equalsIgnoreCase(aa50.getAaz309())) {
/*     */         
/*     */         try {
/*  85 */           bs.load(aa50.getAaz308());
/*  86 */         } catch (Exception e) {
/*  87 */           throw new AppException("鑾峰彇浜嬩欢鏄庣粏鍑洪敊", e);
/*     */         } 
/*     */         try {
/*  90 */           bs.audit();
/*  91 */         } catch (Exception e) {
/*  92 */           throw new AppException("淇濆瓨浜嬩欢鍑洪敊", e);
/*     */         } 
/*     */       } 
/*     */     } 
/*  96 */     BusinessLogBS.auditBusLog(aaz002, "1", "1");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void saveFail(NetPersonAlterDTO dto) throws AppException {
/* 106 */     NetVerifyBS bs = new NetVerifyBS();
/* 107 */     bs.saveFail(dto);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\netdeclare\netdeclareverify\NetPerAlterVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
