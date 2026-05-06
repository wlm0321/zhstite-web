/*    */ package WEB.com.insigma.siis.local.business.medicalmgmt.common.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.module.medicalmgmt.supplementarymedcompute.SupplementaryMedComputeDTO;
/*    */ import com.lbs.leaf.cp.util.SysUtil;
/*    */ import java.sql.CallableStatement;
/*    */ import java.sql.Connection;
/*    */ import java.sql.SQLException;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class SupplementaryMedComputeBS
/*    */   extends BSSupport
/*    */ {
/*    */   public void compute(SupplementaryMedComputeDTO dto) throws AppException {
/* 22 */     Connection conn = HBUtil.getHBSession().connection();
/*    */     
/*    */     try {
/* 25 */       CallableStatement proc = conn.prepareCall("{ call SBM_MEDCARE.p_ComputeBcyl(?,?,?,?,?,?,?,?,?,?,?) }");
/*    */       
/* 27 */       proc.setLong(1, dto.getAke010bg().longValue());
/* 28 */       proc.setLong(2, dto.getAke010ed().longValue());
/* 29 */       proc.setLong(3, dto.getAaz107().longValue());
/* 30 */       proc.setString(4, dto.getAka030());
/* 31 */       proc.setString(5, dto.getYwlx());
/* 32 */       proc.setString(6, dto.getEae020());
/* 33 */       proc.setLong(7, dto.getAac001().longValue());
/* 34 */       proc.setString(8, SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 35 */       proc.setString(9, dto.getAka018());
/* 36 */       proc.registerOutParameter(10, 4);
/* 37 */       proc.registerOutParameter(11, 12);
/* 38 */       proc.execute();
/* 39 */       Integer retcode = Integer.valueOf(proc.getInt(10));
/* 40 */       if (retcode.intValue() < 0) {
/* 41 */         throw new AppException(proc.getString(11));
/*    */       }
/* 43 */     } catch (SQLException e) {
/* 44 */       e.printStackTrace();
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void saveAudit(SupplementaryMedComputeDTO dto) throws AppException {
/* 62 */     Connection conn = HBUtil.getHBSession().connection();
/*    */     
/*    */     try {
/* 65 */       CallableStatement proc = conn.prepareCall("{ call SBM_MEDCARE.p_AuditBcyl(?,?,?,?,?,?,?,?,?,?,?,?) }");
/*    */       
/* 67 */       proc.setString(1, dto.getAae036bg());
/* 68 */       proc.setString(2, dto.getAae036ed());
/* 69 */       proc.setLong(3, dto.getAaz107().longValue());
/* 70 */       proc.setString(4, dto.getAka030());
/* 71 */       proc.setString(5, dto.getYwlx());
/* 72 */       proc.setString(6, dto.getEae020());
/* 73 */       proc.setLong(7, dto.getAac001().longValue());
/* 74 */       proc.setString(8, dto.getAka018());
/* 75 */       proc.setString(9, dto.getFlag());
/* 76 */       proc.setString(10, SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 77 */       proc.registerOutParameter(11, 4);
/* 78 */       proc.registerOutParameter(12, 12);
/* 79 */       proc.execute();
/* 80 */       Integer retcode = Integer.valueOf(proc.getInt(11));
/* 81 */       if (retcode.intValue() < 0) {
/* 82 */         throw new AppException(proc.getString(12));
/*    */       }
/* 84 */     } catch (SQLException e) {
/* 85 */       e.printStackTrace();
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\common\bs\SupplementaryMedComputeBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
