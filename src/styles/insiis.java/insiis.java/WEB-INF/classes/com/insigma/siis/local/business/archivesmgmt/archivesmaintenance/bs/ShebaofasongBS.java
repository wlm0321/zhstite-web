/*    */ package WEB.com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.module.chengxiangliangfei.shebaofasong.ShebaofasongForm;
/*    */ import java.sql.CallableStatement;
/*    */ import java.sql.Connection;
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
/*    */ public class ShebaofasongBS
/*    */   extends BSSupport
/*    */ {
/*    */   public Object save(ShebaofasongForm form) throws AppException {
/* 44 */     HBSession sess = HBUtil.getHBSession();
/* 45 */     JSONArray jList = JSONArray.fromObject(form.getSaveData());
/* 46 */     for (int i = 0; i < jList.size(); i++) {
/* 47 */       JSONObject jObj = jList.getJSONObject(i);
/* 48 */       String eaz035 = jObj.getString("eaz035");
/* 49 */       Connection conn = HBUtil.getHBSession().connection();
/* 50 */       CallableStatement proc = null;
/* 51 */       String msg = "";
/*    */       try {
/* 53 */         proc = conn.prepareCall("{ call Sbp_Lfjkbdh_Interface_jx.p_SaveTax6205(?,?,?) }");
/* 54 */         proc.setString(1, eaz035);
/* 55 */         proc.registerOutParameter(2, 12);
/* 56 */         proc.registerOutParameter(3, 12);
/* 57 */         proc.execute();
/* 58 */         Integer ret = Integer.valueOf(proc.getInt(2));
/* 59 */         msg = proc.getString(3);
/* 60 */         if (ret.intValue() < 0) {
/* 61 */           throw new AppException("鎻掑叆鏁版嵁澶辫触锛? + msg);
/*    */         }
/* 63 */         if (proc != null) {
/* 64 */           proc.close();
/*    */         }
/* 66 */       } catch (Exception e) {
/* 67 */         throw new AppException(msg, e);
/*    */       } 
/*    */     } 
/*    */ 
/*    */ 
/*    */     
/* 73 */     return null;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\archivesmgmt\archivesmaintenance\bs\ShebaofasongBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
