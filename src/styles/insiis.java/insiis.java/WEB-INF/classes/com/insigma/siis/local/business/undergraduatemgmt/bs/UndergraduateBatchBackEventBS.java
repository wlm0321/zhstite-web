/*     */ package WEB.com.insigma.siis.local.business.undergraduatemgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.ruralmedmgmt.entity.Ac47;
/*     */ import com.insigma.siis.local.business.ruralmedmgmt.entity.Ac48;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.sql.CallableStatement;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class UndergraduateBatchBackEventBS
/*     */   implements IEvent
/*     */ {
/*     */   private Long aaz002;
/*     */   private Long aae001;
/*     */   private String eac116;
/*     */   
/*     */   public Object save() throws AppException {
/*  29 */     Long aaz308 = null;
/*  30 */     String eaz040 = "鍙傚姞澶у鐢熷尰鐤椾繚闄?;
/*  31 */     HBSession sess = HBUtil.getHBSession();
/*  32 */     Query query = sess.createQuery("select a.aac001 from Ac02 a, Aa03 b where a.aae140 in ('25','26','27') and a.aac008='1' and a.aae041=b.aae041 and b.aae001=:aae001 group by a.aac001 having Count(0)>1");
/*     */ 
/*     */     
/*  35 */     query.setLong("aae001", this.aae001.longValue());
/*  36 */     List<Long> list = query.list();
/*  37 */     if (list.isEmpty()) {
/*  38 */       throw new AppException("娌℃湁澶у鐢熶笌鍩庝埂灞呮皯鍖荤枟閲嶅鍙備繚浜哄憳锛?);
/*     */     }
/*  40 */     for (Long i : list) {
/*  41 */       query = sess.createQuery("from Ac47 a where a.aac001=:aac001 and a.aae001=:aae001");
/*  42 */       query.setLong("aac001", i.longValue());
/*  43 */       query.setLong("aae001", this.aae001.longValue());
/*  44 */       List<Ac47> list_Ac47 = query.list();
/*  45 */       if (list_Ac47.size() <= 0) {
/*  46 */         throw new AppException("璇ヤ汉鍛樻湰骞村害鏈繘琛屾柊鍐滃尰鍙備繚锛?);
/*     */       }
/*  48 */       Ac47 ac47 = list_Ac47.get(0);
/*  49 */       if (ac47.getEaz080().equals("0")) {
/*  50 */         throw new AppException("璇ヤ汉鍛樻湰骞村害鏈敓鎴愭柊鍐滃尰缂磋垂鏁版嵁锛?);
/*     */       }
/*  52 */       if (ac47.getEaz080().equals("2")) {
/*  53 */         throw new AppException("璇ヤ汉鍛樻湰骞村害鏂板啘鍖荤即璐瑰凡閫€杩橈紒");
/*     */       }
/*     */       
/*  56 */       query = sess.createQuery("select sum(a.aae022) from Ac46 a where a.aae001=:aae001 and a.aac001=:aac001");
/*  57 */       query.setLong("aac001", i.longValue());
/*  58 */       query.setLong("aae001", this.aae001.longValue());
/*  59 */       List<Double> aae022list = query.list();
/*  60 */       if (aae022list.size() <= 0) {
/*  61 */         throw new AppException("璇ヤ汉鍛樻湰骞村害鏈繘琛屾柊鍐滃尰缂磋垂锛?);
/*     */       }
/*  63 */       Double aae022 = aae022list.get(0);
/*  64 */       Double ekc001 = Double.valueOf(0.0D);
/*  65 */       Double lx = Double.valueOf(0.0D);
/*     */       try {
/*  67 */         CallableStatement proc = sess.connection().prepareCall(
/*  68 */             "{call Sim_Medicare.p_Computemedaccount(?,?,?,?,?,?)}");
/*  69 */         proc.setLong(1, i.longValue());
/*  70 */         proc.setString(2, ac47.getAae140());
/*  71 */         proc.registerOutParameter(3, 8);
/*  72 */         proc.registerOutParameter(4, 8);
/*  73 */         proc.registerOutParameter(5, 4);
/*  74 */         proc.registerOutParameter(6, 12);
/*  75 */         proc.execute();
/*  76 */         ekc001 = Double.valueOf(proc.getDouble(3));
/*  77 */         lx = Double.valueOf(proc.getDouble(4));
/*  78 */         int return_ret = proc.getInt(5);
/*  79 */         String return_msg = proc.getString(6);
/*  80 */         proc.close();
/*  81 */         if (return_ret == -1) {
/*  82 */           throw new AppException(return_msg);
/*     */         }
/*  84 */       } catch (Exception e) {
/*  85 */         throw new AppException("璋冪敤瀛樺偍杩囩▼寮傚父", e);
/*     */       } 
/*  87 */       aaz308 = BusinessLogBS.initializeBusEvent(this.aaz002, "AC48");
/*  88 */       Ac48 ac48 = new Ac48();
/*  89 */       ac48.setAaz308(aaz308);
/*  90 */       ac48.setEaz078(ac47.getEaz078());
/*  91 */       ac48.setAae022(aae022);
/*  92 */       ac48.setEkc001(ekc001);
/*  93 */       ac48.setAae239(lx);
/*  94 */       ac48.setAae241(Double.valueOf(ekc001.doubleValue() + lx.doubleValue()));
/*  95 */       ac48.setEaz040(eaz040);
/*  96 */       sess.save(ac48);
/*     */     } 
/*  98 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public void load(Long aaz308) throws AppException {}
/*     */   
/*     */   public void audit() throws AppException {
/* 105 */     HBSession sess = HBUtil.getHBSession();
/* 106 */     String aae011 = SysUtil.getCacheCurrentUser().getUser().getUsername();
/*     */     try {
/* 108 */       CallableStatement proc = sess.connection().prepareCall(
/* 109 */           "{call Sbp_Denizenmedicaremgmt.p_UndergraduteBatchBackAudit(?,?,?,?)}");
/* 110 */       proc.setLong(1, this.aaz002.longValue());
/* 111 */       proc.setString(2, aae011);
/* 112 */       proc.registerOutParameter(3, 4);
/* 113 */       proc.registerOutParameter(4, 12);
/* 114 */       proc.execute();
/*     */       
/* 116 */       int return_ret = proc.getInt(3);
/* 117 */       String return_msg = proc.getString(4);
/* 118 */       proc.close();
/* 119 */       if (return_ret == -1) {
/* 120 */         throw new AppException(return_msg);
/*     */       }
/* 122 */     } catch (Exception e) {
/* 123 */       throw new AppException("璋冪敤瀛樺偍杩囩▼寮傚父", e);
/*     */     } 
/*     */   }
/*     */   
/*     */   public Long getAaz002() {
/* 128 */     return this.aaz002;
/*     */   }
/*     */   public void setAaz002(Long aaz002) {
/* 131 */     this.aaz002 = aaz002;
/*     */   }
/*     */   public Long getAae001() {
/* 134 */     return this.aae001;
/*     */   }
/*     */   public void setAae001(Long aae001) {
/* 137 */     this.aae001 = aae001;
/*     */   }
/*     */   public String getEac116() {
/* 140 */     return this.eac116;
/*     */   }
/*     */   public void setEac116(String eac116) {
/* 143 */     this.eac116 = eac116;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\busines\\undergraduatemgmt\bs\UndergraduateBatchBackEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
