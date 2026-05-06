/*    */ package WEB.com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.medicalmgmt.common.bs.MedInfoDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.common.bs.MedInfotBS;
/*    */ import com.insigma.siis.local.module.medicalmgmt.expenseentry.ExpenseEntryDTO;
/*    */ import java.sql.CallableStatement;
/*    */ import java.sql.Connection;
/*    */ import java.sql.SQLException;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ExpenseEntryBS
/*    */   extends BSSupport
/*    */ {
/*    */   public ExpenseEntryDTO getHandlingInfo(ExpenseEntryDTO dto) throws AppException {
/* 26 */     HBSession sess = HBUtil.getHBSession();
/* 27 */     ExpenseEntryDTO eedto = new ExpenseEntryDTO();
/* 28 */     String hql = "from Kc01 a,Ac01 b,Kc54 c,Sysuser s,Ab52 d where b.aac001=a.aac001 and s.username=a.aae011  and c.eke100(+)=a.eke100 and a.aae100='1' and a.aae016='1' and d.aae008(+)=c.aae008  and not exists (select d from Kc25 d, Kc29 e where e.aaz217 = d.aaz217 and d.aka077 = '0' and d.aac001 = a.aac001 and e.ekc001=a.ekc001) and not exists (select f from Kci5 f, Kci2 g where g.aaz217 = f.aaz217 and f.aac001 = a.aac001 and g.ekc001=a.ekc001)";
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 37 */     if (dto.getAac001().longValue() > 0L) {
/* 38 */       hql = String.valueOf(hql) + " and a.aac001=" + dto.getAac001();
/*    */     }
/* 40 */     List<?> list = sess.createQuery(hql).list();
/* 41 */     eedto.setList(list);
/* 42 */     return eedto;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public ExpenseEntryDTO getSelfPay(ExpenseEntryDTO dto) throws AppException {
/* 53 */     MedInfoDTO miDTO = MedInfotBS.getLatestQualification(dto.getAac001(), "0", dto.getAae031().toString());
/* 54 */     ExpenseEntryDTO eedto = new ExpenseEntryDTO();
/* 55 */     eedto.setAkc021(miDTO.getAkc021_key());
/* 56 */     HBSession sess = HBUtil.getHBSession();
/* 57 */     String hql = "from Kz08 a,Kz09 b  where b.aaz107=a.aaz107 and b.akc190=a.akc190 and b.eke009=a.eke009 and a.aae100='1' and b.aae100='1'  and a.aaz107=" + 
/*    */       
/* 59 */       dto.getAaz107() + " and a.akc190='" + dto.getAkc190() + "' " + 
/*    */       
/* 61 */       " and a.aac003='" + dto.getAac003() + "' " + 
/* 62 */       " and b.ake007>=" + dto.getAae030() + " and b.ake007<=" + dto.getAae031();
/* 63 */     List<?> list = sess.createQuery(hql).list();
/* 64 */     if (list.size() <= 0 && dto.getType() != null && dto.getType().equals("2")) {
/* 65 */       throw new AppException("涓嶅瓨鍦ㄥ尰闄笂浼犵殑鑷垂鏁版嵁");
/*    */     }
/*    */ 
/*    */     
/* 69 */     Connection conn = sess.connection();
/*    */     
/*    */     try {
/* 72 */       CallableStatement proc = conn.prepareCall("{ call SIM_MEDBIGCARE.p_ExpenseEntry(?,?,?,?,?,?,?,?,?,?,?) }");
/*    */       
/* 74 */       proc.setLong(1, dto.getAac001().longValue());
/* 75 */       proc.setLong(2, dto.getAaz107().longValue());
/* 76 */       proc.setLong(3, dto.getAae030().longValue());
/* 77 */       proc.setLong(4, dto.getAae031().longValue());
/* 78 */       proc.setString(5, dto.getAkc190());
/* 79 */       proc.setString(6, dto.getAka130());
/* 80 */       proc.setString(7, dto.getAkc193());
/* 81 */       proc.setLong(8, dto.getEkc001().longValue());
/* 82 */       proc.setString(9, dto.getType());
/* 83 */       proc.registerOutParameter(10, 4);
/* 84 */       proc.registerOutParameter(11, 12);
/* 85 */       proc.execute();
/* 86 */       Integer retcode = Integer.valueOf(proc.getInt(10));
/*    */       
/* 88 */       if (retcode.intValue() < 0) {
/* 89 */         throw new AppException(proc.getString(11));
/*    */       }
/* 91 */     } catch (SQLException e) {
/* 92 */       e.printStackTrace();
/*    */     } 
/* 94 */     sess.flush();
/* 95 */     List<?> kzi4list = sess.createQuery(" from Kzi4 where aac001=" + dto.getAac001() + 
/* 96 */         " and aaz107=" + dto.getAaz107() + " and akc190='" + dto.getAkc190() + "' and ekc001=" + dto.getEkc001()).list();
/* 97 */     eedto.setList(kzi4list);
/* 98 */     return eedto;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\reimburseexpensemgmt\bs\ExpenseEntryBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
