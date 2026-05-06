/*    */ package WEB.com.insigma.siis.local.business.suburbiamgmt.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*    */ import java.util.Vector;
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
/*    */ public class JuBaoSendFinaceBS
/*    */   extends BSSupport
/*    */ {
/*    */   public void save(String selectValue, String begin, String end, int flag) throws AppException {
/* 71 */     String sql = "";
/* 72 */     if (flag == 1) {
/* 73 */       sql = "select a.* from Adf2 a    where a.ezd404 is null and a.ezd003>0           and to_char(a.aae036,'yyyymmdd') between '" + 
/* 74 */         begin + "' and '" + end + "'   " + 
/* 75 */         " and a.EZD005 ='" + selectValue + "' ";
/* 76 */     } else if (flag == 2) {
/* 77 */       sql = "select a.* from Adf2 a  where a.ezd404 is null and a.ezd003>0           and to_char(a.aae036,'yyyymmdd') between '" + 
/* 78 */         begin + "' and '" + end + "'  " + 
/* 79 */         " and  a.AAZ001='" + selectValue + "' ";
/* 80 */     } else if (flag == 3) {
/* 81 */       sql = "select a.* from Adf2 a   where a.ezd404 is  null and a.ezd003>0           and to_char(a.aae036,'yyyymmdd') between '" + 
/* 82 */         begin + "' and '" + end + "'  " + 
/* 83 */         " and  a.aac001='" + selectValue + "'  ";
/*    */     } 
/*    */     
/* 86 */     HBSession sess = HBUtil.getHBSession();
/* 87 */     CommonQueryBS query = new CommonQueryBS();
/* 88 */     query.setConnection(sess.connection());
/* 89 */     query.setQuerySQL(sql.toString());
/*    */     
/* 91 */     Vector<?> vector = query.query();
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\suburbiamgmt\bs\JuBaoSendFinaceBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
