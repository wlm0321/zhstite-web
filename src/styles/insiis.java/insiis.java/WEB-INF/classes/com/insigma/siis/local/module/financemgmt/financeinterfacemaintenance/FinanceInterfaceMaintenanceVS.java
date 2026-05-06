/*    */ package WEB.com.insigma.siis.local.module.financemgmt.financeinterfacemaintenance;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.finance.bs.FinanceInterfaceMaintenanceBS;
/*    */ import com.insigma.siis.local.business.finance.bs.FinanceInterfaceMaintenanceDTO;
/*    */ import com.insigma.siis.local.business.finance.bs.FinanceInterfaceMaintenanceDetailBS;
/*    */ import com.insigma.siis.local.business.finance.bs.FinanceInterfaceMaintenanceDetailDTO;
/*    */ import com.insigma.siis.local.business.finance.entity.Ad01;
/*    */ import com.insigma.siis.local.business.finance.entity.Ad05;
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
/*    */ 
/*    */ 
/*    */ public class FinanceInterfaceMaintenanceVS
/*    */   extends VSSupport
/*    */ {
/*    */   public Object saveAndUpdate(FinanceInterfaceMaintenanceDTO dto) throws AppException {
/* 30 */     FinanceInterfaceMaintenanceBS bs = new FinanceInterfaceMaintenanceBS();
/* 31 */     if (dto.getEad002() == null || dto.getEad002().longValue() == 0L) {
/* 32 */       if (bs.gemination(dto.getAaa121(), dto.getEad019(), dto.getAae100()))
/* 33 */         throw new AppException("璐㈠姟涓氬姟鎺ュ彛鍙傛暟淇℃伅宸插瓨鍦?); 
/* 34 */       dto.setEad002(Long.valueOf(HBUtil.getSequence("SQ_EAD002")));
/* 35 */       bs.save(dto, Ad01.class);
/*    */     } else {
/*    */       
/* 38 */       bs.update(dto, Ad01.class);
/*    */     } 
/* 40 */     return null;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public List<FinanceInterfaceMaintenanceDTO> query() throws AppException {
/* 50 */     String sql = "select a from Ad01 a order by a.aaa121";
/* 51 */     return (new FinanceInterfaceMaintenanceBS()).query(sql, FinanceInterfaceMaintenanceDTO.class);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public FinanceInterfaceMaintenanceDTO load(Long ead002) throws AppException {
/* 61 */     return (new FinanceInterfaceMaintenanceBS()).load(ead002);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public List<FinanceInterfaceMaintenanceDetailDTO> queryAd05(Long ead002) throws AppException {
/* 72 */     String sql = "select a from Ad05 a where a.ead002 =" + ead002 + " order by a.ead162,a.eae016";
/* 73 */     return (new FinanceInterfaceMaintenanceDetailBS()).query(sql, FinanceInterfaceMaintenanceDetailDTO.class);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Object saveAndUpdateAd05(FinanceInterfaceMaintenanceDTO dto) throws AppException {
/* 83 */     if (dto.getList() != null && dto.getList().size() > 0) {
/* 84 */       FinanceInterfaceMaintenanceDetailBS bs = new FinanceInterfaceMaintenanceDetailBS();
/* 85 */       for (FinanceInterfaceMaintenanceDetailDTO fdto : dto.getList()) {
/* 86 */         if (fdto.getEad020() != null && fdto.getEad020().longValue() != 0L) {
/* 87 */           bs.update(fdto, Ad05.class); continue;
/*    */         } 
/* 89 */         fdto.setEad020(Long.valueOf(HBUtil.getSequence("SQ_EAD020")));
/* 90 */         bs.save(fdto, Ad05.class);
/*    */       } 
/*    */     } else {
/*    */       
/* 94 */       throw new AppException("涓嶅瓨鍦ㄩ渶瑕佷繚瀛樻垨鏇存柊鐨勮储鍔′笟鍔℃帴鍙ｆ槑缁嗗弬鏁?);
/*    */     } 
/* 96 */     return null;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\financemgmt\financeinterfacemaintenance\FinanceInterfaceMaintenanceVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
