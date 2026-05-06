/*     */ package WEB.com.insigma.siis.local.business.landtransmgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBTransaction;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.Arith;
/*     */ import com.insigma.siis.local.business.landtransmgmt.bs.BatchLandtransCountDTO;
/*     */ import com.insigma.siis.local.business.landtransmgmt.bs.BatchLandtransToLandlessDTO;
/*     */ import java.sql.CallableStatement;
/*     */ import java.sql.Connection;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Iterator;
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
/*     */ public class BatchLandtransToLandlessBS
/*     */   extends BSSupport
/*     */ {
/*     */   public List<BatchLandtransToLandlessDTO> loadBasicMessage(Long aaz001) throws AppException {
/*  34 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/*  36 */     String hql = "select a.aac001,a.eac001,a.aac003,a.aae135,b.aaz159,c.aaz001,b.eac070 from Ac01 a,Ac02 b,Ac20 c where c.aaz001=:aaz001 and a.aac001=b.aac001 and a.aac001=c.aac001 and b.aae140='15' and c.aae140='15' and b.aaz159=c.aaz159 and b.aac008='1' order by a.aac003";
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  41 */     Query query = sess.createQuery(hql);
/*  42 */     query.setLong("aaz001", aaz001.longValue());
/*  43 */     Iterator<?> iterator = query.iterate();
/*     */     
/*  45 */     List<BatchLandtransToLandlessDTO> list = new ArrayList<BatchLandtransToLandlessDTO>();
/*  46 */     while (iterator.hasNext()) {
/*  47 */       BatchLandtransToLandlessDTO dto = new BatchLandtransToLandlessDTO();
/*  48 */       Object[] tmp = (Object[])iterator.next();
/*  49 */       dto.setAac001((Long)tmp[0]);
/*  50 */       dto.setEac001((String)tmp[1]);
/*  51 */       dto.setAac003((String)tmp[2]);
/*  52 */       dto.setAae135((String)tmp[3]);
/*  53 */       dto.setAaz159((Long)tmp[4]);
/*  54 */       dto.setAaz001((Long)tmp[5]);
/*  55 */       dto.setEac070((String)tmp[6]);
/*  56 */       list.add(dto);
/*     */     } 
/*  58 */     return list;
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
/*     */   public BatchLandtransCountDTO calculateBenefit(List<BatchLandtransToLandlessDTO> items) throws AppException {
/*  72 */     HBSession sess = HBUtil.getHBSession();
/*  73 */     HBTransaction trans = null;
/*     */     
/*  75 */     long num = 0L;
/*  76 */     double sal = 0.0D;
/*     */     
/*  78 */     for (BatchLandtransToLandlessDTO batchLandtransToLandlessDTO : items) {
/*     */ 
/*     */ 
/*     */       
/*  82 */       try { trans = sess.beginTransaction();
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/*     */          }
/*     */       
/* 180 */       catch (Exception e)
/* 181 */       { if (e instanceof AppException) {
/* 182 */           throw (AppException)e;
/*     */         }
/* 184 */         throw new AppException("璁＄畻寰呴亣澶辫触", e); }
/*     */       finally
/*     */       
/* 187 */       { if (trans != null) trans.rollback();  }  if (trans != null) trans.rollback();
/*     */     
/*     */     } 
/*     */ 
/*     */     
/* 192 */     BatchLandtransCountDTO batchLandtransCountDTO = new BatchLandtransCountDTO();
/* 193 */     batchLandtransCountDTO.setList(items);
/* 194 */     batchLandtransCountDTO.setNum(Long.valueOf(num));
/* 195 */     batchLandtransCountDTO.setSal(Double.valueOf(Arith.round(sal, 2)));
/*     */     
/* 197 */     return batchLandtransCountDTO;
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
/*     */   public void calculatePsAccount(Long aac001, Long aaz159, Long eac061) throws AppException {
/* 212 */     Connection conn = HBUtil.getHBSession().connection();
/*     */     
/*     */     try {
/* 215 */       CallableStatement proc = conn.prepareCall("{ call SBP_NTBAccount.P_CalculateRtAccount(?,?,?,?) }");
/* 216 */       proc.setLong(1, aac001.longValue());
/* 217 */       proc.setLong(2, aaz159.longValue());
/* 218 */       proc.setLong(3, eac061.longValue());
/* 219 */       proc.setString(4, "2");
/* 220 */       proc.execute();
/* 221 */     } catch (Exception e) {
/* 222 */       if (e instanceof AppException) {
/* 223 */         throw (AppException)e;
/*     */       }
/* 225 */       throw new AppException("閫€浼戜汉鍛樹釜浜鸿处鎴风粨鎭け璐?, e);
/*     */     } 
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
/*     */   public void calculatePsAccountPri(Long aac001, Long aaz159, Long eac061) throws AppException {
/* 241 */     Connection conn = HBUtil.getHBSession().connection();
/*     */     
/*     */     try {
/* 244 */       CallableStatement proc = conn.prepareCall("{ call SBP_NTBAccount.P_CalculatePsAccountPri(?,?,?,?) }");
/* 245 */       proc.setLong(1, aac001.longValue());
/* 246 */       proc.setLong(2, aaz159.longValue());
/* 247 */       proc.setLong(3, eac061.longValue());
/* 248 */       proc.setString(4, "2");
/* 249 */       proc.execute();
/* 250 */     } catch (Exception e) {
/* 251 */       if (e instanceof AppException) {
/* 252 */         throw (AppException)e;
/*     */       }
/* 254 */       throw new AppException("涓汉璐︽埛缁撴伅澶辫触", e);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\landtransmgmt\bs\BatchLandtransToLandlessBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
