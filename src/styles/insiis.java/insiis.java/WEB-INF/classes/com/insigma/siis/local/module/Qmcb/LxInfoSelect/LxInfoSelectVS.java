/*    */ package WEB.com.insigma.siis.local.module.Qmcb.LxInfoSelect;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.QMCBLX.bs.LxiInfoSelect;
/*    */ import com.insigma.siis.local.business.QMCBLX.bs.QmcbInfoBackDTO;
/*    */ import com.insigma.siis.local.business.QMCBLX.bs.QmcbLXAB11DTO;
/*    */ import com.insigma.siis.local.business.QMCBLX.bs.QmcbLXBB01DTO;
/*    */ import com.insigma.siis.local.business.QMCBLX.bs.QmcbLXBB02DTO;
/*    */ import com.insigma.siis.local.business.QMCBLX.bs.QmcbLXBC21DTO;
/*    */ import com.insigma.siis.local.business.QMCBLX.bs.QmcbLXBC22DTO;
/*    */ import com.insigma.siis.local.business.QMCBLX.bs.QmcbLXBC31LOGDTO;
/*    */ import com.insigma.siis.local.common.qmcb.QmcbService;
/*    */ import java.util.List;
/*    */ 
/*    */ public class LxInfoSelectVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<QmcbLXBC31LOGDTO> selectAll(String aac147, String hskw, String lxlx) throws AppException {
/* 20 */     return (new LxiInfoSelect()).infoBC31(aac147, hskw, lxlx);
/*    */   }
/*    */   public List<QmcbLXBC22DTO> infoBC22a(String aac002, String hskw, String lxlx) throws AppException {
/* 23 */     return (new LxiInfoSelect()).infoBC22a(aac002, hskw, lxlx);
/*    */   }
/*    */   public List<QmcbLXBC21DTO> infoBC21a(String aac002, String hskw, String lxlx) throws AppException {
/* 26 */     return (new LxiInfoSelect()).infoBC21a(aac002, hskw, lxlx);
/*    */   }
/*    */   public List<QmcbLXAB11DTO> infoAB11(String aab001, String aab019, String lxlx) throws AppException {
/* 29 */     return (new LxiInfoSelect()).infoAB11(aab001, aab019, lxlx);
/*    */   }
/*    */   public List<QmcbLXBB01DTO> infoBB01(String bab010, String aae140, String lxlx) throws AppException {
/* 32 */     return (new LxiInfoSelect()).infoBB01(bab010, aae140, lxlx);
/*    */   }
/*    */   public List<QmcbLXBB02DTO> infoBB02(String tyshxydm, String lxlx) throws AppException {
/* 35 */     return (new LxiInfoSelect()).infoBB02(tyshxydm, lxlx);
/*    */   }
/*    */   
/*    */   public QmcbInfoBackDTO hsjo(String hskwlsh, String aac001, String aac001jzbu, String fkjg, String fksm) throws AppException {
/* 39 */     return (new QmcbService()).Qmcb_6220(hskwlsh, aac001, aac001jzbu, fkjg, fksm);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\Qmcb\LxInfoSelect\LxInfoSelectVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
