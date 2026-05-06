/*    */ package WEB.com.insigma.siis.local.module.civilcheckmgmt.querycheckinfo;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.sys.print.PrintManager;
/*    */ import com.insigma.siis.local.business.civilcheckmgmt.queryinputinfo.QueryCheckInfoBS;
/*    */ import com.insigma.siis.local.business.civilmgmt.bs.HK25DTO;
/*    */ import com.insigma.siis.local.business.civilmgmt.entity.Hk20;
/*    */ import com.insigma.siis.local.module.civilcheckmgmt.querycheckinfo.QueryCheckInfoFormDTO;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class QueryCheckInfoVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<HK25DTO> takeHK25(Long aac001) throws AppException {
/* 22 */     return (new QueryCheckInfoBS()).takeInfo(aac001);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(QueryCheckInfoFormDTO dto) throws AppException {
/* 34 */     HBSession sess = HBUtil.getHBSession();
/* 35 */     Hk20 hk20 = (Hk20)sess.createQuery("from Hk20 where hkc001=" + dto.getHkc001()).uniqueResult();
/* 36 */     if (hk20 != null) {
/* 37 */       hk20.setHkc309("1");
/* 38 */       sess.update(hk20);
/*    */     } 
/* 40 */     PrintManager.addBillPrint("JX04010104", " ", "hkc001 " + dto.getHkc001(), true, 1);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\civilcheckmgmt\querycheckinfo\QueryCheckInfoVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
