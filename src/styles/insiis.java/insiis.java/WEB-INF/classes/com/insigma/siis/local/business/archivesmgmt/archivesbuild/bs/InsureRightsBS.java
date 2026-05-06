/*    */ package WEB.com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.InsureRightsDTO;
/*    */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*    */ import java.util.HashMap;
/*    */ import java.util.Iterator;
/*    */ import java.util.Vector;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class InsureRightsBS
/*    */   extends BSSupport
/*    */ {
/*    */   public void search(Long aac001, Long aae001) throws AppException {
/* 21 */     String sql = "Select a.Aac003, a.Aab004, a.Aae135, a.Aac03310,' ' Aac03320,' ' Aac03330,' ' Aac03340,' ' Aac03350, b.Aic02010, b.Aic02020, ' ' Aic02030, ' ' Aic02040, ' ' Aic02050, ' ' Aae02010, b.Aae02210, ' ' Aae02020, b.Aae02220, ' ' Aae02050, ' ' Aae02250, ' ' Aae02030, ' ' Aae02040, b.Bjje10, ' ' Bjje20, ' ' Bjje50, b.Bjys10, ' ' Bjys20, ' ' Bjys50, b.Eac00310, ' ' Eac00320, ' ' Eac00350, b.Qfys10, ' ' Qfys20,' ' Qfys50, c.Jzsnmzrzhljcce,c.Dnjzje, c.Dngrzfzcje, c.Dnjzlx, c.Zbnmzhljcce, d.Jzsnmzrzhljcce, d.Dnjzje, d.Dngrzfzcje, d.Dnjzlx, d.Zbnmzhljcce, e.Zycs,e.Ylfze, e.Mzfy, e.Zyfy, e.Mzdbfy, e.Tcjjzf, e.Debzzf, e.Grzhje, e.Grzfje From Grqydzz a, Grqydzzjf b,(Select * From Grqydzzxx Where Aaa119 = '10') c,(Select * From Grqydzzxx Where Aaa119 = '20') d, Grqydybzfxx e Where a.Aac001 = b.Aac001(+) And a.Aac001 = c.Aac001(+) And a.Aac001 = d.Aac001(+) And a.Aac001 = e.Aac001(+)";
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 29 */     HBSession session = HBUtil.getHBSession();
/* 30 */     CommonQueryBS query = new CommonQueryBS();
/* 31 */     query.setConnection(session.connection());
/* 32 */     query.setQuerySQL(sql);
/* 33 */     Vector<?> vector = query.query();
/* 34 */     Iterator<?> iterator = vector.iterator();
/* 35 */     if (iterator.hasNext()) {
/* 36 */       HashMap tmp = (HashMap)iterator.next();
/* 37 */       InsureRightsDTO dto = new InsureRightsDTO();
/* 38 */       if (tmp.get("aac003") != null)
/* 39 */         dto.setAAC003(tmp.get("aac003").toString()); 
/* 40 */       if (tmp.get("aae135") != null)
/* 41 */         dto.setAAE135(tmp.get("aae135").toString()); 
/* 42 */       if (tmp.get("aab004") != null) {
/* 43 */         dto.setAAB004(tmp.get("Aab004").toString());
/*    */       }
/* 45 */       if (tmp.get("aac03310") != null)
/* 46 */         dto.setAAC03310(Double.valueOf(tmp.get("aac03310").toString())); 
/* 47 */       if (tmp.get("aac03320") != null)
/* 48 */         dto.setAAC03320(Double.valueOf(tmp.get("aac03320").toString())); 
/* 49 */       if (tmp.get("aac03330") != null)
/* 50 */         dto.setAAC03330(Double.valueOf(tmp.get("aac03330").toString())); 
/* 51 */       if (tmp.get("aac03340") != null)
/* 52 */         dto.setAAC03340(Double.valueOf(tmp.get("aac03340").toString())); 
/* 53 */       if (tmp.get("aac03350") != null) {
/* 54 */         dto.setAAC03350(Double.valueOf(tmp.get("aac03350").toString()));
/*    */       }
/* 56 */       if (tmp.get("aic02010") != null)
/* 57 */         dto.setAIC02010(Double.valueOf(tmp.get("aic02010").toString())); 
/* 58 */       if (tmp.get("aic02020") != null)
/* 59 */         dto.setAIC02020(Double.valueOf(tmp.get("aic02020").toString())); 
/* 60 */       if (tmp.get("aic02030") != null)
/* 61 */         dto.setAIC02030(Double.valueOf(tmp.get("aic02030").toString())); 
/* 62 */       if (tmp.get("aic02040") != null)
/* 63 */         dto.setAIC02040(Double.valueOf(tmp.get("aic02040").toString())); 
/* 64 */       if (tmp.get("aic02050") != null)
/* 65 */         dto.setAIC02050(Double.valueOf(tmp.get("aic02050").toString())); 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\archivesmgmt\archivesbuild\bs\InsureRightsBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
