/*    */ package WEB.com.insigma.siis.local.module.transfer.reviewQuery;
/*    */ 
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.transfer.util.JieBaoWen;
/*    */ import com.insigma.siis.local.business.transfer.util.TaskTimeoutDemo;
/*    */ import com.insigma.siis.local.module.transfer.reviewQuery.IC88DTO;
/*    */ import java.util.List;
/*    */ 
/*    */ public class reviewQueryVS extends VSSupport {
/*    */   public List<IC88DTO> selectIC88(String str1) throws Exception {
/* 11 */     String[] str2 = str1.split(";;");
/* 12 */     String str3 = str2[0];
/* 13 */     String baowen = "selectFile2;,110;#" + str3 + "2;#";
/* 14 */     if (str2.length > 1)
/* 15 */     { String str = str2[1];
/* 16 */       if (str != null && !str.equals(""))
/*    */       {
/* 18 */         str = str.substring(0, str.length() - 1); } 
/* 19 */       if (str == null || str.equals(""))
/* 20 */       { baowen = String.valueOf(baowen) + " "; }
/* 21 */       else { baowen = String.valueOf(baowen) + str; }  }
/* 22 */     else { baowen = String.valueOf(baowen) + " "; }
/* 23 */      return jiaoyi(baowen);
/*    */   }
/*    */   public List<IC88DTO> jiaoyi(String baowen) throws Exception {
/* 26 */     TaskTimeoutDemo ttod = new TaskTimeoutDemo();
/* 27 */     String str = ttod.jiaoyi(300, baowen);
/* 28 */     JieBaoWen<IC88DTO, Object> jbw = new JieBaoWen();
/* 29 */     List<IC88DTO> li = jbw.JieTwo(str, IC88DTO.class);
/* 30 */     return li;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\transfer\reviewQuery\reviewQueryVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
