/*     */ package WEB.com.insigma.siis.local.business.fundcollect.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.Aa51DTO;
/*     */ import java.sql.CallableStatement;
/*     */ import java.sql.ResultSet;
/*     */ import java.sql.SQLException;
/*     */ import java.util.LinkedList;
/*     */ import java.util.List;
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
/*     */ public class DeferredParaBS
/*     */   extends BSSupport
/*     */ {
/*     */   public List<Aa51DTO> get_DeferredPara(String aaa121, Long eaz036, Long eaz037, Long aaz157, double aic020, double eaa048, String aae140, String ezd001, Long aaa054, boolean flag) throws AppException {
/*  42 */     if (!flag) {
/*  43 */       if (aaz157 == null)
/*  44 */         throw new AppException("娌℃湁浜哄憳淇濋櫓鏄庣粏"); 
/*  45 */       if (aaz157.longValue() == 0L)
/*  46 */         throw new AppException("娌℃湁浜哄憳淇濋櫓鏄庣粏"); 
/*     */     } 
/*  48 */     HBSession session = HBUtil.getHBSession();
/*  49 */     ResultSet rset = null;
/*  50 */     CallableStatement proc = null;
/*  51 */     String msg = "";
/*     */     try {
/*  53 */       proc = session
/*  54 */         .connection()
/*  55 */         .prepareCall(
/*  56 */           "{ call SBP_FUNDCOLLECT.p_Get_Fillpayparam(?,?,?,?,?,?,?,?,?,?,?,?)}");
/*  57 */       proc.setLong(1, aaz157.longValue());
/*  58 */       proc.setString(2, aaa121);
/*  59 */       proc.setLong(3, eaz036.longValue());
/*  60 */       proc.setLong(4, eaz037.longValue());
/*  61 */       proc.setDouble(5, aic020);
/*  62 */       proc.setDouble(6, eaa048);
/*  63 */       proc.setString(7, aae140);
/*  64 */       proc.setString(8, ezd001);
/*  65 */       proc.setLong(9, aaa054.longValue());
/*  66 */       proc.registerOutParameter(10, -10);
/*  67 */       proc.registerOutParameter(11, 4);
/*  68 */       proc.registerOutParameter(12, 12);
/*  69 */       proc.execute();
/*  70 */       Integer ret = Integer.valueOf(proc.getInt(11));
/*  71 */       msg = proc.getString(12);
/*  72 */       if (ret.intValue() == -1) {
/*  73 */         throw new AppException(msg);
/*     */       }
/*  75 */       rset = (ResultSet)proc.getObject(10);
/*  76 */       List<Aa51DTO> lst = new LinkedList<Aa51DTO>();
/*  77 */       while (rset.next()) {
/*  78 */         Aa51DTO aa51dto = new Aa51DTO();
/*  79 */         aa51dto.setAaz314(Long.valueOf(rset.getLong("aaz314")));
/*  80 */         aa51dto.setAaa121(rset.getString("aaa121"));
/*  81 */         aa51dto.setAae140(rset.getString("aae140"));
/*  82 */         aa51dto.setEzd001(rset.getString("ezd001"));
/*  83 */         aa51dto.setEaz036(Long.valueOf(rset.getLong("aae041")));
/*  84 */         aa51dto.setEaz037(Long.valueOf(rset.getLong("aae042")));
/*  85 */         aa51dto.setEaa006(rset.getDouble("eaa006"));
/*  86 */         aa51dto.setAaa041(rset.getDouble("aaa041"));
/*  87 */         aa51dto.setEaa007(rset.getDouble("eaa007"));
/*  88 */         aa51dto.setAaa042(rset.getDouble("aaa042"));
/*  89 */         aa51dto.setEaa010(rset.getDouble("eaa010"));
/*  90 */         aa51dto.setAaa046(rset.getDouble("aaa046"));
/*  91 */         aa51dto.setEaa013(rset.getDouble("eaa013"));
/*  92 */         aa51dto.setAaa048(rset.getDouble("aaa048"));
/*  93 */         aa51dto.setEaa014(rset.getDouble("eaa014"));
/*  94 */         aa51dto.setAaa050(rset.getDouble("aaa050"));
/*  95 */         aa51dto.setEaa040(rset.getDouble("eaa040"));
/*  96 */         aa51dto.setAaa045(rset.getDouble("aaa045"));
/*  97 */         aa51dto.setEaa042(rset.getDouble("eaa042"));
/*  98 */         aa51dto.setAaa043(rset.getDouble("aaa043"));
/*  99 */         aa51dto.setEaa043(rset.getDouble("eaa043"));
/* 100 */         aa51dto.setAaa047(rset.getDouble("aaa047"));
/* 101 */         aa51dto.setEaa044(rset.getDouble("eaa044"));
/* 102 */         aa51dto.setAaa049(rset.getDouble("aaa049"));
/* 103 */         aa51dto.setEaa045(rset.getDouble("eaa045"));
/* 104 */         aa51dto.setAaa051(rset.getDouble("aaa051"));
/* 105 */         aa51dto.setEaa046(rset.getDouble("eaa046"));
/*     */         
/* 107 */         lst.add(aa51dto);
/*     */       } 
/* 109 */       return lst;
/* 110 */     } catch (Exception e) {
/* 111 */       throw new AppException(msg, e);
/*     */     } finally {
/*     */       try {
/* 114 */         if (rset != null)
/* 115 */           rset.close(); 
/* 116 */         if (proc != null)
/* 117 */           proc.close(); 
/* 118 */       } catch (SQLException ex) {
/* 119 */         throw new AppException("", ex);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\fundcollect\bs\DeferredParaBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
