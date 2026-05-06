/*     */ package WEB.com.insigma.siis.local.common;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBTransaction;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.entity.SbdsUserlog;
/*     */ import com.insigma.odin.framework.sys.oplog.OpLogManager;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.module.netdeclare.netnewaddregverify.NetNewAddRegVerifyVS;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import org.hibernate.SQLQuery;
/*     */ 
/*     */ 
/*     */ public class BatchOplog
/*     */ {
/*     */   private String userlog;
/*  19 */   private Long aaz001 = Long.valueOf(0L);
/*  20 */   private String aab001 = "";
/*  21 */   private String aab004 = "";
/*     */   
/*     */   private HBTransaction trans;
/*     */   private HBSession session;
/*     */   
/*     */   public BatchOplog() {
/*  27 */     if (this.userlog == null)
/*  28 */       this.userlog = OpLogManager.getUserlog(); 
/*  29 */     this.session = HBUtil.getHBSession();
/*     */   }
/*     */ 
/*     */   
/*     */   public void begin() throws AppException {
/*  34 */     isExists();
/*  35 */     if (this.trans == null) {
/*  36 */       this.trans = this.session.beginTransaction();
/*     */     }
/*     */   }
/*     */   
/*     */   public void end() throws AppException {
/*     */     try {
/*  42 */       this.trans.commit();
/*  43 */     } catch (Exception e) {
/*  44 */       if (this.trans != null)
/*  45 */         this.trans.rollback(); 
/*  46 */       throw new AppException("", e);
/*     */     } finally {
/*  48 */       this.trans = null;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private void isExists() {
/*  54 */     if (OpLogManager.getUserlog() == null)
/*  55 */       OpLogManager.setUserlog(this.userlog); 
/*     */   }
/*     */   
/*     */   public String getAab301(Long aac001) {
/*  59 */     HBSession sess = HBUtil.getHBSession();
/*  60 */     List<String> list = sess.createSQLQuery("select d.aaa103 from ac20 b,ae10 c,aa10 d where  b.aac031='1' and b.aaz001=c.aaz001 and d.aaa100='AAB301' and d.aaa102=c.aab301 and b.aac001=" + 
/*     */         
/*  62 */         aac001 + " order by b.aae140").list();
/*  63 */     if (list != null && list.size() > 0) {
/*  64 */       return list.get(0);
/*     */     }
/*  66 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public void writeSbdsUserLog(Long aaz001, Long aac001) throws AppException {
/*  71 */     HBSession session = HBUtil.getHBSession();
/*  72 */     SQLQuery query = session.createSQLQuery("select a.aab001,b.aab004 from Ab01 a,Ae10 b where a.aaz001 = b.aaz001 and a.aaz001 =:aaz001");
/*  73 */     StringBuffer digest = new StringBuffer();
/*  74 */     SbdsUserlog userlog = (SbdsUserlog)session.get(SbdsUserlog.class, new Long(OpLogManager.getOpseno()));
/*  75 */     if (aac001 != null && aac001.longValue() != 0L) {
/*  76 */       Ac01 ac01 = (Ac01)session.get(Ac01.class, aac001);
/*  77 */       String aab301 = getAab301(aac001);
/*  78 */       digest.append("绀句繚缂栫爜:" + ac01.getEac001());
/*  79 */       digest.append(",濮撳悕:" + ac01.getAac003());
/*  80 */       digest.append(",璇佷欢鍙?" + ac01.getAae135());
/*  81 */       if (aab301 != null) {
/*  82 */         digest.append(",鍖?" + aab301);
/*     */       }
/*  84 */       userlog.setAac001(aac001.toString());
/*     */     } 
/*  86 */     if (aaz001 != null && aaz001.longValue() != 0L && this.aaz001 != aaz001) {
/*  87 */       query.setLong("aaz001", aaz001.longValue());
/*  88 */       Iterator<Object[]> ite = query.list().iterator();
/*  89 */       if (ite.hasNext()) {
/*  90 */         Object[] obj = ite.next();
/*  91 */         this.aab001 = obj[0].toString();
/*  92 */         this.aab004 = obj[1].toString();
/*  93 */         this.aaz001 = aaz001;
/*     */       } 
/*     */     } 
/*  96 */     if (aaz001 != null && aaz001.longValue() != 0L) {
/*  97 */       String aab301 = (new NetNewAddRegVerifyVS()).getAab301Info(aaz001);
/*  98 */       digest.append("鍗曚綅缂栫爜:" + this.aab001);
/*  99 */       digest.append(",鍗曚綅鍚嶇О:" + this.aab004);
/* 100 */       if (aab301 != null) {
/* 101 */         digest.append(",鍖?" + aab301);
/*     */       }
/* 103 */       userlog.setAab001(this.aaz001.toString());
/*     */     } 
/* 105 */     userlog.setDigest(digest.toString());
/* 106 */     session.update(userlog);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\common\BatchOplog.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
