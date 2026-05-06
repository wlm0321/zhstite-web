/*    */ package WEB.com.insigma.siis.local.business.fundcollect.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac38;
/*    */ import com.insigma.siis.local.business.finance.entity.Ad10;
/*    */ import com.insigma.siis.local.business.finance.entity.Ad12;
/*    */ import com.insigma.siis.local.business.fundcollect.bs.MarginDeferredApplyDTO;
/*    */ import com.insigma.siis.local.business.zerobalance.FinanceTradeInterface;
/*    */ import com.insigma.siis.local.business.zerobalance.FinanceTradeInterfaceDTO;
/*    */ import com.insigma.siis.local.util.SysCal;
/*    */ import com.lbs.leaf.cp.util.SysUtil;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ import org.hibernate.Query;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class MarginDeferredApplyBS
/*    */   extends BSSupport
/*    */ {
/*    */   public MarginDeferredApplyDTO getMargin(Long aac001) throws AppException {
/* 27 */     MarginDeferredApplyDTO dto = new MarginDeferredApplyDTO();
/* 28 */     HBSession sess = HBUtil.getHBSession();
/* 29 */     Query query = sess.createQuery("from Ac38 a where a.aac001=:aac001 and a.aaa121='A21001'").setLong("aac001", aac001.longValue());
/* 30 */     if (query.list().size() < 0) {
/* 31 */       throw new AppException("璇ヤ汉鍛橀潪93骞村墠鍦熷緛浜哄憳锛?);
/*    */     }
/* 33 */     Ac38 ac38 = query.list().get(0);
/* 34 */     dto.setAac001(aac001);
/* 35 */     dto.setAae020(Double.valueOf(-ac38.getAae022().doubleValue() * 0.56D));
/* 36 */     return dto;
/*    */   }
/*    */   
/*    */   public void save(MarginDeferredApplyDTO dto) throws AppException {
/* 40 */     Ad10 ad10 = new Ad10();
/* 41 */     Long ead001 = Long.valueOf(HBUtil.getSequence("SQ_EAD001"));
/* 42 */     ad10.setEad001(ead001);
/* 43 */     ad10.setAae002((new SysCal()).getPjym());
/* 44 */     ad10.setAaz001(Long.valueOf(0L));
/* 45 */     ad10.setAac001(dto.getAac001());
/* 46 */     ad10.setAae140("10");
/* 47 */     ad10.setAaa121(dto.getAaa121());
/* 48 */     ad10.setAab033("3");
/* 49 */     ad10.setAae020(Double.valueOf(0.0D));
/* 50 */     ad10.setAae022(dto.getAae020());
/* 51 */     ad10.setAae024(Double.valueOf(0.0D));
/* 52 */     ad10.setAae026(Double.valueOf(0.0D));
/* 53 */     ad10.setAae028(Double.valueOf(0.0D));
/* 54 */     ad10.setEad168(dto.getAae020());
/* 55 */     ad10.setEad169(Double.valueOf(0.0D));
/* 56 */     ad10.setEad136("0");
/* 57 */     ad10.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 58 */     ad10.setAae036((new SysCal()).getSysdate());
/* 59 */     ad10.setAae017("0");
/* 60 */     ad10.setAab084(Double.valueOf(0.0D));
/* 61 */     ad10.setEab024(Double.valueOf(0.0D));
/* 62 */     ad10.setEae054(Double.valueOf(0.0D));
/* 63 */     ad10.setEae055(Double.valueOf(0.0D));
/* 64 */     ad10.setEad028(Long.valueOf(0L));
/* 65 */     ad10.setEzd001("00");
/* 66 */     HBSession sess = HBUtil.getHBSession();
/* 67 */     sess.save(ad10);
/* 68 */     Ad12 ad12 = new Ad12();
/* 69 */     Long ead027 = Long.valueOf(HBUtil.getSequence("SQ_EAD027"));
/* 70 */     ad12.setEad027(ead027);
/* 71 */     ad12.setEad001(ad10.getEad001());
/* 72 */     ad12.setAaa157("100002");
/* 73 */     ad12.setEad018(ad10.getAae022());
/* 74 */     ad12.setEad130("0");
/* 75 */     ad12.setEad167("1");
/* 76 */     sess.save(ad12);
/* 77 */     sess.flush();
/* 78 */     FinanceTradeInterface ftce = new FinanceTradeInterface();
/* 79 */     List<FinanceTradeInterfaceDTO> ftdtolist = new ArrayList<FinanceTradeInterfaceDTO>();
/* 80 */     FinanceTradeInterfaceDTO ftdto = new FinanceTradeInterfaceDTO();
/* 81 */     ftdto.setFlag("0");
/* 82 */     ftdto.setEad001(ad10.getEad001());
/* 83 */     ftdtolist.add(ftdto);
/* 84 */     ftce.FinanceCZ615Trade(ad10.getAac001(), Long.valueOf(0L), ftdtolist, null);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\fundcollect\bs\MarginDeferredApplyBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
