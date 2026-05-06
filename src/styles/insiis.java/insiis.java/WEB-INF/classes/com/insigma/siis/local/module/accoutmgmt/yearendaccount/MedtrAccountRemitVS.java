/*    */ package WEB.com.insigma.siis.local.module.accoutmgmt.yearendaccount;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.module.accoutmgmt.yearendaccount.YearEndAccountDTO;
/*    */ import com.lbs.leaf.cp.util.SysUtil;
/*    */ import java.sql.CallableStatement;
/*    */ 
/*    */ public class MedtrAccountRemitVS
/*    */   extends VSSupport
/*    */ {
/*    */   public void mederRemitSave(YearEndAccountDTO dto) throws AppException {
/* 15 */     HBSession session = HBUtil.getHBSession();
/* 16 */     String aae011 = SysUtil.getCacheCurrentUser().getUser().getUsername();
/*    */     try {
/* 18 */       CallableStatement proc = session.connection().prepareCall(
/* 19 */           "{call SBP_FUNDCOLLECT.p_Medbalanceenteraccount(?,?,?,?)}");
/* 20 */       proc.setLong(1, dto.getAae002().longValue());
/* 21 */       proc.setString(2, aae011);
/* 22 */       proc.registerOutParameter(3, 4);
/* 23 */       proc.registerOutParameter(4, 12);
/* 24 */       proc.execute();
/* 25 */       int return_ret = proc.getInt(3);
/* 26 */       String return_msg = proc.getString(4);
/* 27 */       proc.close();
/* 28 */       if (return_ret == -1) {
/* 29 */         throw new AppException(return_msg);
/*    */       }
/* 31 */     } catch (Exception e) {
/* 32 */       throw new AppException("璋冪敤鍖讳繚鏈堝垝璐﹀瓨鍌ㄨ繃绋嬪紓甯?, e);
/*    */     } 
/* 34 */     session.flush();
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\accoutmgmt\yearendaccount\MedtrAccountRemitVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
