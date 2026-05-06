/*     */ package WEB.com.insigma.siis.local.module.insuredmgmt.retirement;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.common.BatchOplog;
/*     */ import com.insigma.siis.local.module.insuredmgmt.retirement.RetirementDTO;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.sql.CallableStatement;
/*     */ import java.sql.Connection;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Vector;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class RetirementBS
/*     */   extends BSSupport
/*     */ {
/*     */   public List<RetirementDTO> query() throws AppException {
/*  29 */     HBSession session = HBUtil.getHBSession();
/*  30 */     StringBuffer sql = new StringBuffer();
/*  31 */     SysCal syscal = new SysCal();
/*  32 */     Long aae002 = syscal.getOpym();
/*     */     
/*  34 */     sql.append("select aaz289,ezd001,aac001,aac003,eac001,aab001,aab004,aac004,aae135,aac006,age ,0 flag from ( select  b.aaz289,b.ezd001,c.aac001,c.aac003,c.eac001,d.aab001,e.aab004,c.aac004,c.aae135,c.aac006, (Sbp_Public.f_Monbetween(" + 
/*     */         
/*  36 */         aae002 + ",substr(c.aac006,0,6)))/12 age from ac02 a,ac20 b,ac01 c,ab01 d,ae10 e" + 
/*  37 */         " where a.eac070='4' and a.aae140='20' and a.aac008='1' and b.aaz289 in(2001,2004,2006,2009,2013,2016,2017,2019)" + 
/*  38 */         " and a.aaz159=b.aaz159 and b.aac031='1' and a.aac001=c.aac001 and b.aaz001=d.aaz001 and d.aaz001=e.aaz001  ) " + 
/*  39 */         " where (aac004='1' and age>=60) or (aac004='2' and age>=50) and ezd001 in ('29','20') " + 
/*  40 */         " union all " + 
/*  41 */         " select aaz289,ezd001,aac001,aac003,eac001,aab001,aab004,aac004,aae135,aac006,age ,1 flag from (" + 
/*  42 */         " select  b.aaz289,b.ezd001,c.aac001,c.aac003,c.eac001,d.aab001,e.aab004,c.aac004,c.aae135,c.aac006," + 
/*  43 */         " (Sbp_Public.f_Monbetween(" + aae002 + ",substr(c.aac006,0,6)))/12 age from ac02 a,ac25 b,ac01 c,ab01 d,ae10 e " + 
/*  44 */         " where a.eac070='4' and a.aae140='20' and b.aaz289 in(2001,2004,2006,2009,2013,2016,2017,2019) and a.aac008='1' " + 
/*  45 */         " and a.aaz159=b.aaz159 and b.aac031='1' and a.aac001=c.aac001 and b.aaz001=d.aaz001 and d.aaz001=e.aaz001  )" + 
/*  46 */         " where (aac004='1' and age>=60) or (aac004='2' and age>=50)  and ezd001 in ('29','20')");
/*     */     
/*  48 */     CommonQueryBS query = new CommonQueryBS();
/*  49 */     query.setConnection(session.connection());
/*  50 */     query.setQuerySQL(sql.toString());
/*  51 */     Vector<?> vector = query.query();
/*  52 */     Iterator<?> iterator = vector.iterator();
/*  53 */     List<RetirementDTO> dtoLst = new ArrayList<RetirementDTO>();
/*  54 */     if (iterator.hasNext()) {
/*  55 */       while (iterator.hasNext()) {
/*  56 */         HashMap tmp = (HashMap)iterator.next();
/*  57 */         RetirementDTO dto = new RetirementDTO();
/*  58 */         CopyIgnoreProperty.copyHashMap(tmp, dto);
/*  59 */         dtoLst.add(dto);
/*     */       } 
/*     */     } else {
/*  62 */       return null;
/*     */     } 
/*  64 */     return dtoLst;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(RetirementDTO dto, BatchOplog blog) throws AppException {
/*  71 */     SysCal syscal = new SysCal();
/*  72 */     Long aae002 = syscal.getOpym();
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  77 */     Long aac001 = dto.getAac001();
/*  78 */     Long ezd001 = Long.valueOf(dto.getEzd001());
/*  79 */     Long flag = Long.valueOf(dto.getFlag());
/*     */ 
/*     */     
/*     */     try {
/*  83 */       Connection conn = HBUtil.getHBSession().connection();
/*  84 */       CallableStatement proc = conn.prepareCall("{ call persontest.p_TueiZhiAlter(?,?,?,?,?,?,?) }");
/*  85 */       proc.setLong(1, aac001.longValue());
/*  86 */       proc.setLong(2, ezd001.longValue());
/*  87 */       proc.setLong(3, aae002.longValue());
/*  88 */       proc.setString(4, SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  89 */       proc.setLong(5, flag.longValue());
/*  90 */       proc.registerOutParameter(6, 4);
/*  91 */       proc.registerOutParameter(7, 12);
/*  92 */       proc.execute();
/*  93 */       Integer retcode = Integer.valueOf(proc.getInt(6));
/*  94 */       if (retcode.intValue() < 0) {
/*  95 */         throw new AppException(proc.getString(7));
/*     */       }
/*  97 */       conn.commit();
/*  98 */       blog.writeSbdsUserLog(Long.valueOf(0L), dto.getAac001());
/*  99 */     } catch (Exception e) {
/* 100 */       if (e instanceof AppException) {
/* 101 */         throw (AppException)e;
/*     */       }
/* 103 */       throw new AppException("鍒掕处澶辫触澶辫触", e);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\insuredmgmt\retirement\RetirementBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
