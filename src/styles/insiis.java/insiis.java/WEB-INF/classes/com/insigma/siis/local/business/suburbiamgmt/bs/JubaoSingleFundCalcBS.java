/*     */ package WEB.com.insigma.siis.local.business.suburbiamgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.print.PrintManager;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.finance.entity.Adf2;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.JuBaoDeferredcontrApplyBS;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.sql.CallableStatement;
/*     */ import java.sql.SQLException;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class JubaoSingleFundCalcBS
/*     */   extends BSSupport
/*     */ {
/*     */   public Long save(Long aac001, Long aaz002) throws AppException {
/*  26 */     HBSession session = HBUtil.getHBSession();
/*     */     
/*  28 */     CallableStatement proc = null;
/*  29 */     Ac01 ac01 = (Ac01)session.load(Ac01.class, aac001);
/*  30 */     if (ac01.getEac068() != null && (ac01.getEac068().equals("9") || 
/*  31 */       ac01.getEac068().equals("12") || ac01.getEac068().equals("13") || ac01.getEac068().equals("18") || 
/*  32 */       ac01.getEac068().equals("14") || ac01.getEac068().equals("10"))) {
/*     */       try {
/*  34 */         proc = session
/*  35 */           .connection()
/*  36 */           .prepareCall(
/*  37 */             "{ call Sbp_Denizenoldmgmt.p_JubaoSpecialfundcollection(?,?,?,?,?,?,?) }");
/*     */         
/*  39 */         proc.setLong(1, aac001.longValue());
/*  40 */         proc.setLong(2, 0L);
/*  41 */         proc.setString(3, "");
/*  42 */         proc.setString(4, "T20091");
/*  43 */         proc.setString(5, SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  44 */         proc.registerOutParameter(6, 4);
/*  45 */         proc.registerOutParameter(7, 12);
/*  46 */         proc.execute();
/*  47 */         Integer ret = Integer.valueOf(proc.getInt(6));
/*  48 */         String msg = proc.getString(7);
/*  49 */         if (ret.intValue() == -1) {
/*  50 */           throw new AppException(msg);
/*     */         }
/*  52 */         session.flush();
/*  53 */       } catch (SQLException e) {
/*  54 */         throw new AppException("涓汉缂磋垂鏍稿畾澶辫触", e);
/*     */       } finally {
/*     */         try {
/*  57 */           if (proc != null)
/*  58 */             proc.close(); 
/*  59 */         } catch (SQLException ex) {
/*  60 */           throw new AppException("", ex);
/*     */         } 
/*     */       } 
/*     */     } else {
/*     */ 
/*     */       
/*     */       try {
/*  67 */         proc = session
/*  68 */           .connection()
/*  69 */           .prepareCall(
/*  70 */             "{ call Sbp_Denizenoldmgmt.p_Jubaofundcollection(?,?,?,?,?,?,?) }");
/*     */         
/*  72 */         proc.setLong(1, aac001.longValue());
/*  73 */         proc.setLong(2, 0L);
/*  74 */         proc.setString(3, "");
/*  75 */         proc.setString(4, "T20091");
/*  76 */         proc.setString(5, SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  77 */         proc.registerOutParameter(6, 4);
/*  78 */         proc.registerOutParameter(7, 12);
/*  79 */         proc.execute();
/*  80 */         Integer ret = Integer.valueOf(proc.getInt(6));
/*  81 */         String msg = proc.getString(7);
/*  82 */         if (ret.intValue() == -1) {
/*  83 */           throw new AppException(msg);
/*     */         }
/*  85 */         session.flush();
/*  86 */       } catch (SQLException e) {
/*  87 */         throw new AppException("涓汉缂磋垂鏍稿畾澶辫触", e);
/*     */       } finally {
/*     */         try {
/*  90 */           if (proc != null)
/*  91 */             proc.close(); 
/*  92 */         } catch (SQLException ex) {
/*  93 */           throw new AppException("", ex);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/*  98 */     List<Ac20> li_ac20 = session.createQuery("from Ac20 where aae140='12' and aac001=" + aac001).list();
/*  99 */     Query query = session.createQuery("select a from Adf2 a,Adf3 b,Ad10 c where a.aac001=:aac001 and a.ezd001=b.ezd001 and substr(c.aae002,0,4)=to_char(sysdate,'yyyy') and b.ead001=c.ead001 and c.aaa121='T20091' and exists (select d from Ab10 d,Ac43 e where d.eaz035=e.eaz035 and d.eaz058=e.eaz058 and d.ead001=c.ead001 and e.eac002='0' and e.aae017='0')")
/*     */ 
/*     */ 
/*     */       
/* 103 */       .setLong("aac001", aac001.longValue());
/* 104 */     List<Adf2> list = query.list();
/* 105 */     if (((Ac20)li_ac20.get(0)).getAaz289().longValue() != 1204L || ac01.getEac068() == null || (!ac01.getEac068().equals("12") && !ac01.getEac068().equals("13") && !ac01.getEac068().equals("18") && !ac01.getEac068().equals("14") && 
/* 106 */       !ac01.getEac068().equals("10"))) {
/*     */ 
/*     */ 
/*     */       
/* 110 */       if (list.size() != 1) {
/* 111 */         throw new AppException("浜哄憳缂磋垂鏄庣粏鏈夎锛?);
/*     */       }
/* 113 */       (new JuBaoDeferredcontrApplyBS()).send(((Adf2)list.get(0)).getEzd001());
/* 114 */       PrintManager.addBillPrint("JX01019033", "", "aac001 " + aac001 + " aaz001 " + Character.MIN_VALUE, true, 1);
/* 115 */       PrintManager.addBillPrint("JX01019035", "", "aac001 " + aac001 + " aaz001 " + Character.MIN_VALUE, true, 1);
/*     */     } 
/* 117 */     return aaz002;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\suburbiamgmt\bs\JubaoSingleFundCalcBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
