/*    */ package WEB.com.insigma.siis.local.business.accountmanage.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.module.accoutmgmt.personalaccount.PersonalAccountDTO;
/*    */ import com.insigma.siis.local.util.SysCal;
/*    */ import java.sql.CallableStatement;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class PersonalAccountBS
/*    */   extends BSSupport
/*    */ {
/*    */   public void save(PersonalAccountDTO dto) throws AppException {
/* 17 */     Long aae002 = Long.valueOf(dto.getAae002());
/* 18 */     SysCal syscal = new SysCal();
/* 19 */     HBSession session = HBUtil.getHBSession();
/*    */     
/*    */     try {
/* 22 */       CallableStatement proc = session.connection().prepareCall(
/* 23 */           "{call Personcalculate.p_Personoldcalculate(?,?,?,?,?)}");
/* 24 */       proc.setLong(1, syscal.getOpym().longValue());
/* 25 */       proc.setLong(2, syscal.getOpym().longValue());
/* 26 */       proc.setString(3, "A10025");
/* 27 */       proc.registerOutParameter(4, 4);
/* 28 */       proc.registerOutParameter(5, 12);
/* 29 */       proc.execute();
/* 30 */       int return_ret = proc.getInt(4);
/* 31 */       String return_msg = proc.getString(5);
/* 32 */       proc.close();
/* 33 */       if (return_ret == -1) {
/* 34 */         throw new AppException(return_msg);
/*    */       }
/* 36 */     } catch (Exception e) {
/* 37 */       throw new AppException("璋冪敤涓綋鏈堢粨绠楀瓨鍌ㄨ繃绋嬪紓甯?, e);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\accountmanage\bs\PersonalAccountBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
