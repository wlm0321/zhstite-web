/*    */ package WEB.com.insigma.siis.local.business.accountmanage.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.accountmanage.entity.Aca1;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.BatchInsureAndTerminateDTO;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.OrgArchiveregEventBS;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ShuXingAlterBS;
/*    */ import com.insigma.siis.local.module.accoutmgmt.medaccountadjust.UnitsMedadjustApplyDTO;
/*    */ import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac20DTO;
/*    */ import com.insigma.siis.local.util.SysCal;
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
/*    */ public class UnitsMedadjustApplyEventBS
/*    */   extends BSSupport
/*    */ {
/*    */   public Object save(UnitsMedadjustApplyDTO savedto) throws AppException {
/* 31 */     HBSession sess = HBUtil.getHBSession();
/* 32 */     ShuXingAlterBS bs = new ShuXingAlterBS();
/* 33 */     SysCal syscal = new SysCal();
/* 34 */     List<BatchInsureAndTerminateDTO> list = savedto.getAc20Lst();
/* 35 */     for (int i = 0; i < list.size(); i++) {
/* 36 */       List<Ac20DTO> ac20Lst = bs.medadjustCheck(((BatchInsureAndTerminateDTO)list.get(i)).getAac001(), "20", ((BatchInsureAndTerminateDTO)list.get(i)).getEzd001());
/* 37 */       if (ac20Lst != null && !ac20Lst.isEmpty()) {
/* 38 */         Aca1 aca1 = new Aca1();
/* 39 */         OrgArchiveregEventBS orgbs = new OrgArchiveregEventBS();
/* 40 */         aca1.setAaz308(orgbs.getAaz308(savedto.getAaz002(), "ACA1"));
/* 41 */         aca1.setAaz002(savedto.getAaz002());
/* 42 */         aca1.setAae002(syscal.getOpym());
/* 43 */         aca1.setAac001(((BatchInsureAndTerminateDTO)list.get(i)).getAac001());
/* 44 */         aca1.setAaz159(((Ac20DTO)ac20Lst.get(0)).getAaz159());
/* 45 */         aca1.setAaz001(((Ac20DTO)ac20Lst.get(0)).getAaz001());
/* 46 */         aca1.setAic020(((Ac20DTO)ac20Lst.get(0)).getAic020());
/* 47 */         aca1.setAae140("20");
/* 48 */         aca1.setEzd001(((BatchInsureAndTerminateDTO)list.get(i)).getEzd001());
/* 49 */         aca1.setAae001(Long.valueOf(syscal.getOpym().toString().substring(0, 4)));
/* 50 */         aca1.setEac003(Long.valueOf(0L));
/* 51 */         aca1.setAae021(Double.valueOf(0.0D));
/* 52 */         aca1.setAae023(Double.valueOf(((BatchInsureAndTerminateDTO)list.get(i)).getAae023()));
/* 53 */         aca1.setAae025(Double.valueOf(0.0D));
/* 54 */         aca1.setAae027(Double.valueOf(0.0D));
/* 55 */         aca1.setAae029(Double.valueOf(0.0D));
/* 56 */         aca1.setAae013("鍖讳繚璐︽埛鎵归噺璋冩暣");
/* 57 */         sess.save(aca1);
/*    */       } 
/*    */     } 
/*    */     
/* 61 */     return null;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\accountmanage\bs\UnitsMedadjustApplyEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
