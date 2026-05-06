/*    */ package WEB.com.insigma.siis.local.business.medicalmgmt.reimburseespecialexpensemgmt.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.module.medicalmgmt.examlistgene.ExamListGeneDTO;
/*    */ import com.lbs.leaf.cp.util.SysUtil;
/*    */ import java.sql.CallableStatement;
/*    */ import java.sql.Connection;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ExamListGeneBS
/*    */   extends BSSupport
/*    */ {
/*    */   public void gene(ExamListGeneDTO dto) throws AppException {
/* 21 */     Connection conn = HBUtil.getHBSession().connection();
/* 22 */     Long aae001 = dto.getAae001();
/* 23 */     String aae011 = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 24 */     String msg = "";
/*    */     try {
/* 26 */       CallableStatement proc = conn
/* 27 */         .prepareCall("{ call Sim_Examaccount.p_Examlistgene(?,?,?,?) }");
/* 28 */       proc.setLong(1, aae001.longValue());
/* 29 */       proc.setString(2, aae011);
/* 30 */       proc.registerOutParameter(3, 4);
/* 31 */       proc.registerOutParameter(4, 12);
/* 32 */       proc.execute();
/* 33 */       Integer ret = Integer.valueOf(proc.getInt(3));
/* 34 */       msg = proc.getString(4);
/* 35 */       if (ret.intValue() < 0) {
/* 36 */         throw new AppException(msg);
/*    */       }
/* 38 */       if (proc != null) {
/* 39 */         proc.close();
/*    */       }
/* 41 */     } catch (Exception e) {
/* 42 */       throw new AppException(msg, e);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\reimburseespecialexpensemgmt\bs\ExamListGeneBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
