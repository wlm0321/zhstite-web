/*     */ package WEB.com.insigma.siis.local.business.fundcollect.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ac43;
/*     */ import com.insigma.siis.local.module.fundcollection.olddataproblem.DataDTO;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.sql.CallableStatement;
/*     */ import java.sql.Connection;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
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
/*     */ public class OldDataProblemBS
/*     */   extends BSSupport
/*     */ {
/*     */   public List<DataDTO> getAc43Info(Long aac001) throws AppException {
/*  35 */     HBSession session = HBUtil.getHBSession();
/*  36 */     Query ac43Query = session.createQuery("from Ac43 a where a.aae003<=200806 and a.aae078='0'and a.aae140 in ('21','20','22','23') and a.aac001=:aac001 and a.eaz058=0 and eaz035=0");
/*     */     
/*  38 */     ac43Query.setLong("aac001", aac001.longValue());
/*  39 */     List<DataDTO> dtolst = new ArrayList<DataDTO>();
/*  40 */     List<Ac43> ac43List = ac43Query.list();
/*  41 */     if (ac43List.size() > 0) {
/*  42 */       for (int i = 0; i < ac43List.size(); i++) {
/*  43 */         DataDTO dto = new DataDTO();
/*  44 */         dto.setAac001(((Ac43)ac43List.get(i)).getAac001());
/*  45 */         dto.setAae003(((Ac43)ac43List.get(i)).getAae003());
/*  46 */         dto.setAae020(((Ac43)ac43List.get(i)).getAae020());
/*  47 */         dto.setAaz223(((Ac43)ac43List.get(i)).getAaz223());
/*  48 */         dto.setAae022(((Ac43)ac43List.get(i)).getAae022());
/*  49 */         dto.setAae058(((Ac43)ac43List.get(i)).getAae058());
/*  50 */         dto.setAae078(((Ac43)ac43List.get(i)).getAae078());
/*  51 */         dto.setAae140(((Ac43)ac43List.get(i)).getAae140());
/*  52 */         dto.setAic020(((Ac43)ac43List.get(i)).getAic020());
/*  53 */         dtolst.add(dto);
/*     */       } 
/*     */     }
/*  56 */     return dtolst;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<DataDTO> getAc43OldAgeInfo(Long aac001) throws AppException {
/*  66 */     HBSession session = HBUtil.getHBSession();
/*  67 */     Query ac43Query = session.createQuery("from Ac43 a where a.aae003<=200806 and a.aae078='0'and a.aae140 in ('10','11') and a.aac001=:aac001 and a.eaz058=0 and eaz035=0");
/*     */     
/*  69 */     ac43Query.setLong("aac001", aac001.longValue());
/*  70 */     List<DataDTO> dtolst = new ArrayList<DataDTO>();
/*  71 */     List<Ac43> ac43List = ac43Query.list();
/*  72 */     if (ac43List.size() > 0) {
/*  73 */       for (int i = 0; i < ac43List.size(); i++) {
/*  74 */         DataDTO dto = new DataDTO();
/*  75 */         dto.setAac001(((Ac43)ac43List.get(i)).getAac001());
/*  76 */         dto.setAae003(((Ac43)ac43List.get(i)).getAae003());
/*  77 */         dto.setAae020(((Ac43)ac43List.get(i)).getAae020());
/*  78 */         dto.setAaz223(((Ac43)ac43List.get(i)).getAaz223());
/*  79 */         dto.setAae022(((Ac43)ac43List.get(i)).getAae022());
/*  80 */         dto.setAae058(((Ac43)ac43List.get(i)).getAae058());
/*  81 */         dto.setAae078(((Ac43)ac43List.get(i)).getAae078());
/*  82 */         dto.setAae140(((Ac43)ac43List.get(i)).getAae140());
/*  83 */         dto.setAic020(((Ac43)ac43List.get(i)).getAic020());
/*  84 */         dtolst.add(dto);
/*     */       } 
/*     */     }
/*  87 */     return dtolst;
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
/*     */ 
/*     */ 
/*     */   
/*     */   public void createEaz058(Long aac001, Long eaz035) throws AppException {
/* 134 */     HBSession session = HBUtil.getHBSession();
/* 135 */     Connection conn = HBUtil.getHBSession().connection();
/*     */     try {
/* 137 */       session.flush();
/* 138 */       CallableStatement proc = conn.prepareCall("{ call SBP_FUNDCOLLECT. p_Balancebill_Olddata(?,?,?,?,?,?,?) }");
/* 139 */       proc.setLong(1, eaz035.longValue());
/* 140 */       proc.setString(2, "A20031");
/* 141 */       proc.setLong(3, aac001.longValue());
/* 142 */       proc.setLong(4, DateUtil.sysDateToNum().longValue() / 100L);
/* 143 */       proc.setString(5, SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 144 */       proc.registerOutParameter(6, 4);
/* 145 */       proc.registerOutParameter(7, 12);
/* 146 */       proc.execute();
/* 147 */       Integer retcode = Integer.valueOf(proc.getInt(6));
/* 148 */       String errmsg = proc.getString(7);
/* 149 */       if (retcode.intValue() != 0) {
/* 150 */         throw new AppException(errmsg);
/*     */       }
/* 152 */     } catch (Exception e) {
/* 153 */       if (e instanceof AppException) {
/* 154 */         throw (AppException)e;
/*     */       }
/* 156 */       throw new AppException("鐢熸垚缁撶畻鍗旾D澶辫触", e);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void ratify(Long eaz035) throws AppException {
/* 164 */     HBSession session = HBUtil.getHBSession();
/* 165 */     Connection conn = HBUtil.getHBSession().connection();
/*     */     try {
/* 167 */       session.flush();
/* 168 */       CallableStatement proc = conn.prepareCall("{ call SBP_FUNDCOLLECT.p_Patifycollect_Peson(?,?,?,?) }");
/* 169 */       proc.setLong(1, eaz035.longValue());
/* 170 */       proc.setString(2, SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 171 */       proc.registerOutParameter(3, 4);
/* 172 */       proc.registerOutParameter(4, 12);
/* 173 */       proc.execute();
/* 174 */       Integer retcode = Integer.valueOf(proc.getInt(3));
/* 175 */       String errmsg = proc.getString(4);
/* 176 */       if (retcode.intValue() != 0) {
/* 177 */         throw new AppException(errmsg);
/*     */       }
/* 179 */     } catch (Exception e) {
/* 180 */       if (e instanceof AppException) {
/* 181 */         throw (AppException)e;
/*     */       }
/* 183 */       throw new AppException("鏍稿畾澶辫触", e);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void pullAcc(Long eaz035) throws AppException {
/* 191 */     HBSession session = HBUtil.getHBSession();
/* 192 */     Connection conn = HBUtil.getHBSession().connection();
/*     */     try {
/* 194 */       session.flush();
/* 195 */       CallableStatement proc = conn.prepareCall("{ call SBP_FUNDCOLLECT.p_Schzmx(?,?,?) }");
/* 196 */       proc.setLong(1, eaz035.longValue());
/* 197 */       proc.registerOutParameter(2, 4);
/* 198 */       proc.registerOutParameter(3, 12);
/* 199 */       proc.execute();
/* 200 */       Integer retcode = Integer.valueOf(proc.getInt(2));
/* 201 */       String errmsg = proc.getString(3);
/* 202 */       if (retcode.intValue() != 0) {
/* 203 */         throw new AppException(errmsg);
/*     */       }
/* 205 */     } catch (Exception e) {
/* 206 */       if (e instanceof AppException) {
/* 207 */         throw (AppException)e;
/*     */       }
/* 209 */       throw new AppException("鍒掑笎澶辫触", e);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\fundcollect\bs\OldDataProblemBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
