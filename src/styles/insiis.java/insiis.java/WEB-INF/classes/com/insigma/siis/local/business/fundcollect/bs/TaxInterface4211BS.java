/*     */ package WEB.com.insigma.siis.local.business.fundcollect.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.TAXParam;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.TAXService;
/*     */ import java.sql.CallableStatement;
/*     */ import java.sql.SQLException;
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
/*     */ public class TaxInterface4211BS
/*     */   extends BSSupport
/*     */ {
/*     */   public Long send4211(String dsqybm, Long aae030, Long aae031) throws AppException {
/*  32 */     Long linkid = (new TAXParam()).getLinkid();
/*  33 */     TAXService service = new TAXService();
/*  34 */     if (dsqybm != null && !dsqybm.equals("")) {
/*  35 */       service.sTAX4211(linkid, dsqybm, aae030, aae031);
/*     */     } else {
/*  37 */       StringBuffer sb = new StringBuffer();
/*  38 */       sb.append("Select a.Bm, a.Mc, a.Dsqybm From ");
/*  39 */       sb.append("(Select a.Aab001 Bm, b.Aab004 Mc, a.Aab030 Dsqybm,2 flag ");
/*  40 */       sb.append("From Ab01 a, Ae10 b Where a.Aaz001 = b.Aaz001 and exists (select 1 from ab02 c where c.aaz001=a.aaz001 And c.Aab033 = '2' and c.aab051='1') And Trim(a.Aab030) Is Not Null ");
/*  41 */       sb.append("Union All ");
/*  42 */       sb.append("Select a.Eac001 Bm, a.Aac003 Mc, b.Aac156 Dsqybm,1 flag ");
/*  43 */       sb.append(" From Ac01 a, Ac10 b  Where a.Aac001 = b.Aac001 And b.Aac155 = 'EAC151' And Trim(b.Aac156) Is Not Null ) a ");
/*  44 */       sb.append(" Where Not Exists (Select 1 From Taxdb04 b Where b.Dsqybm = a.Dsqybm And b.Jzrq Between " + aae030 + " and " + aae031 + ")");
/*  45 */       sb.append(" And Exists (Select 1 From taxdb03 c Where c.sbbm=a.dsqybm And c.flag='1' And c.sbcsyzsyf<=" + (aae030.longValue() / 100L) + ")");
/*  46 */       sb.append(" and a.flag=2");
/*     */       
/*  48 */       HBSession session = HBUtil.getHBSession();
/*  49 */       CommonQueryBS query = new CommonQueryBS();
/*  50 */       query.setConnection(session.connection());
/*  51 */       query.setQuerySQL(sb.toString());
/*  52 */       Vector<?> vector = query.query();
/*  53 */       Iterator<?> iterator = vector.iterator();
/*  54 */       if (iterator.hasNext()) {
/*  55 */         while (iterator.hasNext()) {
/*  56 */           HashMap tmp = (HashMap)iterator.next();
/*  57 */           if (tmp.get("dsqybm") != null) {
/*     */ 
/*     */             
/*  60 */             linkid = (new TAXParam()).getLinkid();
/*  61 */             service.sTAX4211(linkid, tmp.get("dsqybm").toString(), aae030, aae031);
/*     */           } 
/*     */         } 
/*     */       }
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  71 */     return linkid;
/*     */   }
/*     */   
/*     */   public void save(Long aac001, Long aaz001, String aab030) throws AppException {
/*  75 */     HBSession session = HBUtil.getHBSession();
/*  76 */     CallableStatement proc = null;
/*  77 */     if (aac001 != null && aac001.longValue() != 0L) {
/*     */       try {
/*  79 */         proc = session
/*  80 */           .connection()
/*  81 */           .prepareCall(
/*  82 */             "{ call SBP_ACCOUNT.P_TAXFINACEENTRY_PERSON(?) }");
/*  83 */         proc.setString(1, aab030);
/*  84 */         proc.execute();
/*  85 */         session.flush();
/*  86 */       } catch (SQLException e) {
/*  87 */         throw new AppException("鍗曚綅鍒拌处澶辫触", e);
/*     */       } finally {
/*     */         try {
/*  90 */           if (proc != null)
/*  91 */             proc.close(); 
/*  92 */         } catch (SQLException ex) {
/*  93 */           throw new AppException("", ex);
/*     */         } 
/*     */       } 
/*     */     } else {
/*     */       
/*     */       try {
/*  99 */         proc = session
/* 100 */           .connection()
/* 101 */           .prepareCall(
/* 102 */             "{ call SBP_ACCOUNT.P_TAXFINACEENTRY_SINGLE(?) }");
/*     */         
/* 104 */         proc.setString(1, aab030);
/* 105 */         proc.execute();
/* 106 */         session.flush();
/* 107 */       } catch (SQLException e) {
/* 108 */         throw new AppException("涓汉鍒拌处澶辫触", e);
/*     */       } finally {
/*     */         try {
/* 111 */           if (proc != null)
/* 112 */             proc.close(); 
/* 113 */         } catch (SQLException ex) {
/* 114 */           throw new AppException("", ex);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\fundcollect\bs\TaxInterface4211BS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
