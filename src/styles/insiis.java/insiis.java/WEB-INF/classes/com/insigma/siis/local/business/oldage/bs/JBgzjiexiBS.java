/*    */ package WEB.com.insigma.siis.local.business.oldage.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*    */ import com.insigma.siis.local.business.oldage.bs.JBgzjiexiDTO;
/*    */ import com.insigma.siis.local.module.oldagemgmt.jbgzjiexi.Grid1DataDTO;
/*    */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*    */ import com.insigma.siis.local.util.SysCal;
/*    */ import java.sql.CallableStatement;
/*    */ import java.sql.Connection;
/*    */ import java.util.HashMap;
/*    */ import java.util.Iterator;
/*    */ import java.util.LinkedList;
/*    */ import java.util.List;
/*    */ import java.util.Vector;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class JBgzjiexiBS
/*    */   extends BSSupport
/*    */ {
/*    */   public List<JBgzjiexiDTO> getPersonInfo(Long aac001, Long aaz001) throws AppException {
/* 30 */     SysCal syscal = new SysCal();
/* 31 */     StringBuffer sq = new StringBuffer();
/* 32 */     sq.append("select ac01.aac001,ac01.aac003,ac01.eac001,ac01.aae135,ac02.aae140,ac02.aaz159,ac20.aaz001 from ac01 ac01,ac02 ac02,ac20 ac20 ");
/* 33 */     sq.append(" where ac01.aac001 = ac02.aac001 and ac02.aac008='1' and ac02.eac070='0' and ac02.aaz159 = ac20.aaz159 and ac02.aae140 in ('12','17')");
/* 34 */     if (aac001 != null && aac001.longValue() != 0L)
/*    */     {
/* 36 */       sq.append(" and ac01.aac001=" + aac001);
/*    */     }
/*    */     
/* 39 */     if (aaz001 != null && aaz001.longValue() != 0L) {
/* 40 */       sq.append(" and ac20.aaz001=" + aaz001);
/*    */     }
/*    */ 
/*    */     
/* 44 */     HBSession session = HBUtil.getHBSession();
/* 45 */     CommonQueryBS query = new CommonQueryBS();
/* 46 */     query.setConnection(session.connection());
/* 47 */     query.setQuerySQL(sq.toString());
/* 48 */     List<JBgzjiexiDTO> list = null;
/* 49 */     Vector<?> vector = query.query();
/* 50 */     Iterator<?> iterator = vector.iterator();
/* 51 */     if (iterator.hasNext()) {
/* 52 */       list = new LinkedList<JBgzjiexiDTO>();
/* 53 */       while (iterator.hasNext()) {
/* 54 */         JBgzjiexiDTO dto = new JBgzjiexiDTO();
/* 55 */         HashMap tmp = (HashMap)iterator.next();
/* 56 */         CopyIgnoreProperty.copyHashMap(tmp, dto);
/* 57 */         dto.getAac001();
/* 58 */         list.add(dto);
/*    */       } 
/*    */     } 
/*    */     
/* 62 */     return list;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(JBgzjiexiDTO jbdto) throws AppException {
/* 68 */     SysCal syscal = new SysCal();
/* 69 */     HBSession sess = HBUtil.getHBSession();
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 74 */     for (int j = 0; j < jbdto.getGrid1List().size(); j++) {
/*    */       
/*    */       try {
/* 77 */         Connection conn = HBUtil.getHBSession().connection();
/* 78 */         CallableStatement proc = conn
/* 79 */           .prepareCall("{ call SBP_ACCOUNT.p_Calculatepsaccountpri(?,?,?,?,?) }");
/* 80 */         proc.setLong(1, ((Grid1DataDTO)jbdto.getGrid1List().get(j)).getAaz159().longValue());
/* 81 */         proc.setLong(2, ((Grid1DataDTO)jbdto.getGrid1List().get(j)).getEac038().longValue());
/* 82 */         proc.setString(3, ((Grid1DataDTO)jbdto.getGrid1List().get(j)).getEac040());
/* 83 */         proc.registerOutParameter(4, 4);
/* 84 */         proc.registerOutParameter(5, 12);
/* 85 */         proc.execute();
/* 86 */         Integer retcode = Integer.valueOf(proc.getInt(4));
/* 87 */         if (retcode.intValue() < 0) {
/* 88 */           throw new AppException(proc.getString(5));
/*    */         }
/* 90 */       } catch (Exception e) {
/* 91 */         if (e instanceof AppException) {
/* 92 */           throw (AppException)e;
/*    */         }
/* 94 */         throw new AppException("璐︽埛缁撴伅澶辫触", e);
/*    */       } 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\oldage\bs\JBgzjiexiBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
