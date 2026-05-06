/*    */ package WEB.com.insigma.siis.local.module.feishuijk;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.module.feishuijk.SendDataRegenerateDTO;
/*    */ import java.sql.CallableStatement;
/*    */ import java.sql.SQLException;
/*    */ import java.util.ArrayList;
/*    */ import java.util.Iterator;
/*    */ import java.util.List;
/*    */ import org.hibernate.SQLQuery;
/*    */ 
/*    */ 
/*    */ public class SendDataRegenerateVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List getADF2ListByAAE135(String aae135) {
/* 20 */     List<SendDataRegenerateDTO> dtoList = new ArrayList();
/* 21 */     HBSession session = HBUtil.getHBSession();
/* 22 */     SendDataRegenerateDTO dto = null;
/* 23 */     SQLQuery query = session.createSQLQuery("select ezd001, eac001,aac003,to_char(ezd004,'yyyy-MM-dd HH24:mi:ss'),ezd003 from adf2 where aae135='" + 
/* 24 */         aae135 + "' and ezd007=0");
/* 25 */     Iterator<Object[]> it = query.list().iterator();
/* 26 */     while (it.hasNext()) {
/* 27 */       dto = new SendDataRegenerateDTO();
/* 28 */       Object[] obj = it.next();
/* 29 */       dto.setEzd001(Long.parseLong(obj[0].toString()));
/* 30 */       dto.setEac001((obj[1] == null) ? "" : obj[1].toString());
/* 31 */       dto.setAac003((obj[2] == null) ? "" : obj[2].toString());
/* 32 */       dto.setEzd004((obj[3] == null) ? "" : obj[3].toString());
/* 33 */       dto.setEzd003((obj[4] == null) ? "" : obj[4].toString());
/* 34 */       dtoList.add(dto);
/*    */     } 
/* 36 */     return dtoList;
/*    */   }
/*    */   
/*    */   public void save(String ezd001) throws AppException {
/* 40 */     HBSession session = HBUtil.getHBSession();
/*    */     
/* 42 */     String[] ezd001s = ezd001.split(","); byte b; int i; String[] arrayOfString1;
/* 43 */     for (i = (arrayOfString1 = ezd001s).length, b = 0; b < i; ) { String join = arrayOfString1[b];
/*    */       
/*    */       try {
/* 46 */         CallableStatement proc = session.connection().prepareCall(
/* 47 */             "{call sbp_czjf_interface_sty_jx.p_updateaaa121(?,?,?) }");
/* 48 */         proc.setString(1, join);
/* 49 */         proc.registerOutParameter(2, 4);
/* 50 */         proc.registerOutParameter(3, 12);
/* 51 */         proc.execute();
/* 52 */         int return_ret = proc.getInt(2);
/* 53 */         String return_msg = proc.getString(3);
/* 54 */         if (proc != null) {
/* 55 */           proc.close();
/*    */         }
/* 57 */         if (return_ret < 0) {
/* 58 */           throw new AppException(return_msg);
/*    */         }
/* 60 */       } catch (SQLException e) {
/* 61 */         throw new AppException("璋冪敤鏈堢粨绠楀洖閫€瀛樺偍杩囩▼寮傚父", e);
/*    */       } 
/*    */       b++; }
/*    */   
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\feishuijk\SendDataRegenerateVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
