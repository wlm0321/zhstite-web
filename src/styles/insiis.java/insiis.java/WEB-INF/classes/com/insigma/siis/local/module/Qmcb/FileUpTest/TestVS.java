/*    */ package WEB.com.insigma.siis.local.module.Qmcb.FileUpTest;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.module.suburbiamgmt.financesendforresidentinsur.FinanceSendForResidentInsurBS;
/*    */ import java.math.BigDecimal;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ 
/*    */ public class TestVS
/*    */   extends VSSupport {
/*    */   public void quxi() {
/* 15 */     HBSession sess = HBUtil.getHBSession();
/* 16 */     FinanceSendForResidentInsurBS pb = new FinanceSendForResidentInsurBS();
/* 17 */     String sql = "select adf2.ezd001 from adf2 adf2,adf3 adf3 where adf2.ezd001=adf3.ezd001 and ezd007<>'1' and adf3.ead001 in(select ead001 from zhangj_11_23_ad10 union all select ead001 from zhangj_11_25_ad10 union all select ead001 from zhangj_11_25_ab10f ) ";
/*    */ 
/*    */     
/* 20 */     List<BigDecimal> li = sess.createSQLQuery(sql).list();
/* 21 */     for (int i = 0; i < li.size(); i++) {
/*    */       try {
/* 23 */         pb.deleteSendData(((BigDecimal)li.get(i)).longValue());
/* 24 */       } catch (AppException e) {
/*    */         
/* 26 */         System.out.println(((BigDecimal)li.get(i)).longValue());
/*    */       } 
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public List<String> allfrendlist() {
/* 34 */     List<String> li = new ArrayList<String>();
/* 35 */     li.add("zhang");
/* 36 */     li.add("liu");
/* 37 */     li.add("cheng");
/* 38 */     li.add("ji");
/* 39 */     return li;
/*    */   }
/*    */   public List<String> allqunzu() {
/* 42 */     List<String> li = new ArrayList<String>();
/* 43 */     li.add("zhang");
/* 44 */     li.add("liu");
/* 45 */     li.add("cheng");
/* 46 */     li.add("ji");
/* 47 */     return li;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\Qmcb\FileUpTest\TestVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
