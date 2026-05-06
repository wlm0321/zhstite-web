/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.bankfailimport;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.module.medicalmgmt.bankfailimport.BankFailImportBS;
/*    */ import com.insigma.siis.local.module.medicalmgmt.bankfailimport.BankFailQueryDTO;
/*    */ import java.util.List;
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
/*    */ public class BankFailImportVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<BankFailQueryDTO> queryFailInfo(Long begin, Long end, Long beginfs, Long endfs, String recaccountname, String recaccount) throws AppException {
/* 24 */     BankFailImportBS bs = new BankFailImportBS();
/* 25 */     return bs.queryFailInfo(begin, end, beginfs, endfs, recaccountname, recaccount);
/*    */   }
/*    */   
/*    */   public void save(BankFailQueryDTO dto) throws AppException {
/* 29 */     BankFailImportBS bs = new BankFailImportBS();
/* 30 */     String jsonstr = dto.getEzd001s();
/* 31 */     String[] vounoArray = jsonstr.split(",");
/* 32 */     for (int i = 0; i < vounoArray.length; i++) {
/* 33 */       String vouno = vounoArray[i];
/* 34 */       if (!"0".equals(vouno)) {
/* 35 */         bs.save(Long.valueOf(vouno), dto.getBegin());
/*    */       }
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void audit(Long aaz002) throws AppException {
/* 47 */     BusinessLogBS.auditBusLog(aaz002, "1", "1");
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\bankfailimport\BankFailImportVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
