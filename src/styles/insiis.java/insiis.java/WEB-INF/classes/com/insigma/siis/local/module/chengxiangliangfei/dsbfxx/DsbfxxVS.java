/*    */ package WEB.com.insigma.siis.local.module.chengxiangliangfei.dsbfxx;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.QMCBLX.bs.QmcbInfoBackDTO;
/*    */ import java.sql.CallableStatement;
/*    */ import java.sql.Connection;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class DsbfxxVS
/*    */   extends VSSupport
/*    */ {
/*    */   public QmcbInfoBackDTO bfsj(Long aac001, String dsf001, String aae140) throws AppException {
/* 37 */     HBSession session = HBUtil.getHBSession();
/* 38 */     Connection connection = session.connection();
/* 39 */     CallableStatement proc = null;
/* 40 */     QmcbInfoBackDTO qbd = new QmcbInfoBackDTO();
/* 41 */     String msg = "";
/* 42 */     if ("10".equals(dsf001)) {
/*    */       try {
/* 44 */         proc = connection.prepareCall("{ call Sbp_Lfjkbdh_Interface_jx.p_SaveTax6201(?,?,?,?) }");
/* 45 */         proc.setString(1, aac001.toString());
/* 46 */         proc.setString(2, aae140);
/* 47 */         proc.registerOutParameter(3, 4);
/* 48 */         proc.registerOutParameter(4, 12);
/* 49 */         proc.execute();
/* 50 */         Integer ret = Integer.valueOf(proc.getInt(3));
/* 51 */         msg = proc.getString(4);
/* 52 */         qbd.setMsg(msg);
/* 53 */         qbd.setRet((String)ret);
/* 54 */       } catch (Exception e) {
/* 55 */         throw new AppException(msg, e);
/*    */       } 
/* 57 */       return qbd;
/*    */     } 
/* 59 */     if ("20".equals(dsf001)) {
/*    */       try {
/* 61 */         proc = connection.prepareCall("{ call Sbp_Lfjkbdh_Interface_jx.p_SaveTax6220(?,?,?,?) }");
/* 62 */         proc.setString(1, aac001.toString());
/* 63 */         proc.setString(2, aae140);
/* 64 */         proc.registerOutParameter(3, 4);
/* 65 */         proc.registerOutParameter(4, 12);
/* 66 */         proc.execute();
/* 67 */         Integer ret = Integer.valueOf(proc.getInt(3));
/* 68 */         msg = proc.getString(4);
/* 69 */         qbd.setMsg(msg);
/* 70 */         qbd.setRet((String)ret);
/* 71 */       } catch (Exception e) {
/* 72 */         throw new AppException(msg, e);
/*    */       } 
/* 74 */       return qbd;
/*    */     } 
/* 76 */     return qbd;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\chengxiangliangfei\dsbfxx\DsbfxxVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
