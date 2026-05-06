/*    */ package WEB.com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.module.chengxiangliangfei.shebaohexiao.HX6205DTO;
/*    */ import java.sql.CallableStatement;
/*    */ import java.sql.SQLException;
/*    */ import net.sf.json.JSONArray;
/*    */ import net.sf.json.JSONObject;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ShebaohexiaoBS
/*    */   extends BSSupport
/*    */ {
/*    */   public void save(HX6205DTO dto) throws AppException {
/* 48 */     HBSession sess = HBUtil.getHBSession();
/* 49 */     if (dto.getGridData() != null && dto.getGridData() != "") {
/*    */       
/* 51 */       JSONArray jList = JSONArray.fromObject(dto.getGridData());
/* 52 */       for (int i = 0; i < jList.size(); i++) {
/*    */         
/* 54 */         JSONObject jObj = jList.getJSONObject(i);
/* 55 */         boolean checked = jObj.getBoolean("check");
/* 56 */         if (checked) {
/*    */           
/* 58 */           CallableStatement proc = null;
/* 59 */           String msg = "";
/*    */           try {
/* 61 */             proc = sess
/* 62 */               .connection()
/* 63 */               .prepareCall(
/* 64 */                 "{call sbp_lfjkbdh_interface_jx.p_savetax6212(?,?,?)}");
/* 65 */             proc.setString(1, jObj.getString("sblsh"));
/* 66 */             proc.registerOutParameter(2, 4);
/* 67 */             proc.registerOutParameter(3, 12);
/* 68 */             proc.execute();
/* 69 */             int ret = proc.getInt(2);
/* 70 */             msg = proc.getString(3);
/*    */             
/* 72 */             if (ret < 0) {
/* 73 */               throw new AppException(msg);
/*    */             }
/*    */             
/* 76 */             sess.flush();
/* 77 */           } catch (Exception e) {
/* 78 */             throw new AppException(msg, e);
/*    */           } finally {
/*    */             try {
/* 81 */               if (proc != null)
/* 82 */                 proc.close(); 
/* 83 */             } catch (SQLException ex) {
/* 84 */               throw new AppException("", ex);
/*    */             } 
/*    */           } 
/*    */         } 
/*    */       } 
/*    */       
/* 90 */       sess.flush();
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\archivesmgmt\archivesmaintenance\bs\ShebaohexiaoBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
