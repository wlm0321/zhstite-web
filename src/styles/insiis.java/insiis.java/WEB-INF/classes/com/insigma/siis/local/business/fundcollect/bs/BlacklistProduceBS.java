/*    */ package WEB.com.insigma.siis.local.business.fundcollect.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.module.oldagemgmt.oldagemedadjust.OldageMedAdjustDTO;
/*    */ import com.insigma.siis.local.util.DateUtil;
/*    */ import com.insigma.siis.local.util.SysCal;
/*    */ import com.lbs.leaf.cp.util.SysUtil;
/*    */ import java.sql.CallableStatement;
/*    */ import java.sql.Connection;
/*    */ 
/*    */ public class BlacklistProduceBS {
/*    */   private OldageMedAdjustDTO adjustDto;
/*    */   
/*    */   public OldageMedAdjustDTO getAdjustDto() {
/* 17 */     return this.adjustDto;
/*    */   }
/*    */   public void setAdjustDto(OldageMedAdjustDTO adjustDto) {
/* 20 */     this.adjustDto = adjustDto;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Long getYm() throws AppException {
/* 28 */     Long date = new Long(DateUtil.addMonths((new SysCal()).getOpym().intValue(), -2));
/* 29 */     return date;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save() throws AppException {
/* 38 */     HBSession session = HBUtil.getHBSession();
/* 39 */     Connection conn = HBUtil.getHBSession().connection();
/*    */     try {
/* 41 */       session.flush();
/* 42 */       CallableStatement proc = conn.prepareCall("{ call SBP_MONTHLY.P_Bat_OweBlackList(?,?) }");
/* 43 */       proc.setLong(1, this.adjustDto.getAae002().longValue());
/* 44 */       proc.setString(2, SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 45 */       proc.execute();
/* 46 */     } catch (Exception e) {
/* 47 */       if (e instanceof AppException) {
/* 48 */         throw (AppException)e;
/*    */       }
/* 50 */       throw new AppException("璋冪敤瀛樺偍杩囩▼澶辫触", e);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\fundcollect\bs\BlacklistProduceBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
